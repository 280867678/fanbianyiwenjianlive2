package com.amazonaws.internal.keyvaluestore;

import android.security.keystore.KeyGenParameterSpec.Builder;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.security.Key;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;

class KeyProvider23 implements KeyProvider {
    private static final String AES_KEY_ALGORITHM = "AES";
    private static final String ANDROID_KEY_STORE_NAME = "AndroidKeyStore";
    static final String AWS_KEY_VALUE_STORE_VERSION_1_KEY_STORE_ALIAS_FOR_AES_SUFFIX = ".aesKeyStoreAlias";
    private static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS = 256;
    private static final Log logger = LogFactory.getLog(KeyProvider23.class);

    KeyProvider23() {
    }

    public synchronized Key retrieveKey(String str) throws KeyNotFoundException {
        Key key;
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            StringBuilder stringBuilder;
            if (instance.containsAlias(str)) {
                Log log = logger;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("AndroidKeyStore contains keyAlias ");
                stringBuilder2.append(str);
                log.debug(stringBuilder2.toString());
                logger.debug("Loading the encryption key from Android KeyStore.");
                key = instance.getKey(str, null);
                if (key == null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Key is null even though the keyAlias: ");
                    stringBuilder.append(str);
                    stringBuilder.append(" is present in ");
                    stringBuilder.append(ANDROID_KEY_STORE_NAME);
                    throw new KeyNotFoundException(stringBuilder.toString());
                }
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("AndroidKeyStore does not contain the keyAlias: ");
                stringBuilder.append(str);
                throw new KeyNotFoundException(stringBuilder.toString());
            }
        } catch (Throwable e) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Error occurred while accessing AndroidKeyStore to retrieve the key for keyAlias: ");
            stringBuilder3.append(str);
            throw new KeyNotFoundException(stringBuilder3.toString(), e);
        }
        return key;
    }

    public synchronized Key generateKey(String str) throws KeyNotGeneratedException {
        Key generateKey;
        StringBuilder stringBuilder;
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            if (instance.containsAlias(str)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Key already exists for the keyAlias: ");
                stringBuilder2.append(str);
                stringBuilder2.append(" in ");
                stringBuilder2.append(ANDROID_KEY_STORE_NAME);
                throw new KeyNotGeneratedException(stringBuilder2.toString());
            }
            KeyGenerator instance2 = KeyGenerator.getInstance("AES", ANDROID_KEY_STORE_NAME);
            instance2.init(new Builder(str, 3).setBlockModes(new String[]{"GCM"}).setEncryptionPaddings(new String[]{"NoPadding"}).setKeySize(256).setRandomizedEncryptionRequired(false).build());
            generateKey = instance2.generateKey();
            Log log = logger;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Generated the encryption key identified by the keyAlias: ");
            stringBuilder.append(str);
            stringBuilder.append(" using ");
            stringBuilder.append(ANDROID_KEY_STORE_NAME);
            log.info(stringBuilder.toString());
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot generate a key for alias: ");
            stringBuilder.append(str);
            stringBuilder.append(" in ");
            stringBuilder.append(ANDROID_KEY_STORE_NAME);
            throw new KeyNotGeneratedException(stringBuilder.toString(), e);
        }
        return generateKey;
    }

    public synchronized void deleteKey(String str) {
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            instance.deleteEntry(str);
        } catch (Throwable e) {
            Log log = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error in deleting the key for keyAlias: ");
            stringBuilder.append(str);
            stringBuilder.append(" from Android KeyStore.");
            log.error(stringBuilder.toString(), e);
        }
        return;
    }
}
