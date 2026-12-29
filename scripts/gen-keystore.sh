#!/usr/bin/env bash
# Generate the release keystore at secrets/release.jks and print it as a
# single-line base64 string (last line of output) for use as a CI secret,
# e.g. KEYSTORE_BASE64.
#
# Usage:
#   ./scripts/gen-keystore.sh
#
# Passwords come from the environment if set (KEYSTORE_PASS, KEY_PASS,
# KEY_ALIAS); otherwise they are prompted for interactively.
# The script refuses to overwrite an existing keystore.
#
# Requirements: keytool (part of the JDK, JDK 17 recommended), base64.

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "${SCRIPT_DIR}/.." && pwd)"
SECRETS_DIR="${PROJECT_ROOT}/secrets"
KEYSTORE_FILE="${SECRETS_DIR}/release.jks"
ALIAS="${KEY_ALIAS:-laucherizer}"

cd "${PROJECT_ROOT}"

if ! command -v keytool >/dev/null 2>&1; then
    echo "error: keytool not found. Install JDK 17+ first." >&2
    exit 1
fi

if [ -e "${KEYSTORE_FILE}" ]; then
    echo "error: ${KEYSTORE_FILE} already exists — refusing to overwrite it." >&2
    echo "Move or delete it first if you really want a new keystore." >&2
    exit 1
fi

# --- passwords ---------------------------------------------------------------
STORE_PASS="${KEYSTORE_PASS:-}"
KEY_PASS="${KEY_PASS:-}"

prompt_password() {
    # $1 = variable name, $2 = prompt text
    local var_name="$1" prompt_text="$2" value=""
    if [ ! -t 0 ]; then
        echo "error: set ${var_name} in the environment (non-interactive session)." >&2
        exit 1
    fi
    read -r -s -p "${prompt_text}: " value
    echo >&2
    printf '%s' "${value}"
}

if [ -z "${STORE_PASS}" ]; then
    STORE_PASS="$(prompt_password KEYSTORE_PASS 'Store password')"
fi
if [ -z "${KEYSTORE_PASS:-}" ] && [ -z "${KEY_PASS}" ]; then
    read -r -s -p "Key password [Enter = same as store]: " KEY_PASS_INPUT </dev/tty || KEY_PASS_INPUT=""
    echo >&2
    KEY_PASS="${KEY_PASS_INPUT:-${STORE_PASS}}"
fi
if [ -z "${KEY_PASS}" ]; then
    KEY_PASS="${STORE_PASS}"
fi
if [ -z "${STORE_PASS}" ] || [ -z "${KEY_PASS}" ]; then
    echo "error: store and key passwords must not be empty." >&2
    exit 1
fi

# --- generate ----------------------------------------------------------------
mkdir -p "${SECRETS_DIR}"

keytool -genkeypair \
    -v \
    -storetype JKS \
    -keystore "${KEYSTORE_FILE}" \
    -alias "${ALIAS}" \
    -keyalg RSA \
    -keysize 2048 \
    -validity 10000 \
    -dname "CN=Laucherizer Dev, O=Laucherizer, C=ID" \
    -storepass "${STORE_PASS}" \
    -keypass "${KEY_PASS}"

echo "Keystore created: ${KEYSTORE_FILE}" >&2
echo "Alias: ${ALIAS}" >&2
echo "Base64 (single line, for CI secret KEYSTORE_BASE64):" >&2

# Single-line base64. GNU base64: -w 0; BSD/macOS base64 has no -w, -b 0 differs,
# so fall back to openssl which always supports -A.
if base64 -w 0 "${KEYSTORE_FILE}" 2>/dev/null; then
    echo
elif command -v openssl >/dev/null 2>&1; then
    openssl base64 -A -in "${KEYSTORE_FILE}"
    echo
else
    base64 "${KEYSTORE_FILE}" | tr -d '\n'
    echo
fi
