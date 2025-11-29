package com.amazonaws.internal.keyvaluestore;

import android.content.SharedPreferences;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

class KeyProvider10 implements KeyProvider {
    private static final String AES_KEY_ALGORITHM = "AES";
    private static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS = 256;
    static final String KEY_ALIAS = "AesGcmNoPaddingEncryption10-encryption-key";
    private static final Log logger = LogFactory.getLog(KeyProvider10.class.getSimpleName());
    private SharedPreferences sharedPreferences;

    KeyProvider10(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    public synchronized Key generateKey(String str) throws KeyNotGeneratedException {
        Key generateKey;
        try {
            SecureRandom secureRandom = new SecureRandom();
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256, secureRandom);
            generateKey = instance.generateKey();
            SecretKey generateKey2 = instance.generateKey();
            StringBuilder stringBuilder;
            if (generateKey2 != null) {
                byte[] encoded = generateKey2.getEncoded();
                if (encoded == null || encoded.length == 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Error in getting the encoded bytes for the AES encryption key identified by the aesEncryptionKeyAlias: ");
                    stringBuilder.append(str);
                    throw new KeyNotGeneratedException(stringBuilder.toString());
                }
                String encodeAsString = Base64.encodeAsString(encoded);
                if (encodeAsString != null) {
                    this.sharedPreferences.edit().putString(str, encodeAsString).apply();
                    Log log = logger;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Generated and saved the AES encryption key identified by the aesEncryptionKeyAlias: ");
                    stringBuilder2.append(str);
                    stringBuilder2.append(" to SharedPreferences.");
                    log.info(stringBuilder2.toString());
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Error in Base64 encoding of the AES encryption key for the aesEncryptionKeyAlias: ");
                    stringBuilder.append(str);
                    throw new KeyNotGeneratedException(stringBuilder.toString());
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error in generating the AES encryption key identified by the aesEncryptionKeyAlias: ");
            stringBuilder.append(str);
            throw new KeyNotGeneratedException(stringBuilder.toString());
        } catch (String str2) {
            throw new KeyNotGeneratedException("Error in generating the AES Encryption key for the aesEncryptionKeyAlias", str2);
        }
        return generateKey;
    }

    public synchronized Key retrieveKey(String str) throws KeyNotFoundException {
        byte[] decode;
        try {
            StringBuilder stringBuilder;
            if (this.sharedPreferences.contains(str)) {
                logger.debug("Loading the encryption key from SharedPreferences");
                String string = this.sharedPreferences.getString(str, null);
                if (string != null) {
                    decode = Base64.decode(string);
                    if (decode == null || decode.length == 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Error in Base64 decoding the AES encryption key identified by the keyAlias: ");
                        stringBuilder.append(str);
                        throw new KeyNotFoundException(stringBuilder.toString());
                    }
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("SharedPreferences does not have the key for keyAlias: ");
                    stringBuilder.append(str);
                    throw new KeyNotFoundException(stringBuilder.toString());
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("SharedPreferences does not have the key for keyAlias: ");
            stringBuilder.append(str);
            throw new KeyNotFoundException(stringBuilder.toString());
        } catch (Throwable e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error occurred while retrieving key for keyAlias: ");
            stringBuilder2.append(str);
            throw new KeyNotFoundException(stringBuilder2.toString(), e);
        }
        return new SecretKeySpec(decode, "AES");
    }

    public synchronized void deleteKey(String str) {
        try {
            this.sharedPreferences.edit().remove(str).apply();
        } catch (Throwable e) {
            Log log = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error in deleting the AES key identified by ");
            stringBuilder.append(str);
            stringBuilder.append(" from SharedPreferences.");
            log.error(stringBuilder.toString(), e);
        }
        return;
    }
}
