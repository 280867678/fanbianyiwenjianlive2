package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.KeyPairGeneratorSpec.Builder;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

public class KeyProvider18 implements KeyProvider {
    static final String ANDROID_KEY_STORE_NAME = "AndroidKeyStore";
    static final String AWS_KEY_VALUE_STORE_VERSION_1_KEY_STORE_ALIAS_FOR_RSA_SUFFIX = ".rsaKeyStoreAlias";
    static final int CIPHER_AES_GCM_NOPADDING_KEY_LENGTH_IN_BITS = 256;
    static final String CIPHER_PROVIDER_NAME_FOR_RSA = "AndroidOpenSSL";
    static final String CIPHER_RSA_MODE = "RSA/ECB/PKCS1Padding";
    static final String ENCRYPTED_AES_KEY = "AesGcmNoPadding18-encrypted-encryption-key";
    static final String KEY_ALGORITHM_AES = "AES";
    static final String KEY_ALGORITHM_RSA = "RSA";
    private static final Log logger = LogFactory.getLog(KeyProvider18.class);
    private Context context;
    private SecureRandom secureRandom;
    private SharedPreferences sharedPreferences;

    KeyProvider18(Context context, SharedPreferences sharedPreferences) {
        this.context = context;
        this.sharedPreferences = sharedPreferences;
    }

    private byte[] rsaEncrypt(String str, byte[] bArr) {
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            PrivateKeyEntry privateKeyEntry = (PrivateKeyEntry) instance.getEntry(str, null);
            Cipher instance2 = Cipher.getInstance(CIPHER_RSA_MODE, CIPHER_PROVIDER_NAME_FOR_RSA);
            instance2.init(1, privateKeyEntry.getCertificate().getPublicKey());
            return instance2.doFinal(bArr);
        } catch (String str2) {
            bArr = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception occurred while encrypting data. ");
            stringBuilder.append(str2.getMessage());
            bArr.error(stringBuilder.toString());
            return null;
        }
    }

    private byte[] rsaDecrypt(String str, byte[] bArr) {
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            PrivateKeyEntry privateKeyEntry = (PrivateKeyEntry) instance.getEntry(str, null);
            Cipher instance2 = Cipher.getInstance(CIPHER_RSA_MODE, CIPHER_PROVIDER_NAME_FOR_RSA);
            instance2.init(2, privateKeyEntry.getPrivateKey());
            return instance2.doFinal(bArr);
        } catch (String str2) {
            logger.error("Exception occurred while decrypting the encrypted AES key. ", str2);
            return null;
        }
    }

    public synchronized Key generateKey(String str) throws KeyNotGeneratedException {
        Key generateKey;
        StringBuilder stringBuilder;
        try {
            KeyStore.getInstance(ANDROID_KEY_STORE_NAME).load(null);
            Calendar instance = Calendar.getInstance();
            Calendar instance2 = Calendar.getInstance();
            instance2.add(1, 30);
            Builder alias = new Builder(this.context).setAlias(str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CN=");
            stringBuilder2.append(str);
            AlgorithmParameterSpec build = alias.setSubject(new X500Principal(stringBuilder2.toString())).setSerialNumber(BigInteger.TEN).setStartDate(instance.getTime()).setEndDate(instance2.getTime()).build();
            KeyPairGenerator instance3 = KeyPairGenerator.getInstance(KEY_ALGORITHM_RSA, ANDROID_KEY_STORE_NAME);
            instance3.initialize(build);
            instance3.generateKeyPair();
            this.secureRandom = new SecureRandom();
            KeyGenerator instance4 = KeyGenerator.getInstance("AES");
            instance4.init(256, this.secureRandom);
            generateKey = instance4.generateKey();
            if (generateKey != null) {
                byte[] encoded = generateKey.getEncoded();
                if (encoded == null || encoded.length == 0) {
                    throw new KeyNotGeneratedException("Error in generating the AES encryption key for the alias: AesGcmNoPadding18-encrypted-encryption-key");
                }
                encoded = rsaEncrypt(str, encoded);
                StringBuilder stringBuilder3;
                if (encoded == null || encoded.length == 0) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Error in RSA encrypting the AES encryption key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key using the rsaKeyAlias: ");
                    stringBuilder3.append(str);
                    throw new KeyNotGeneratedException(stringBuilder3.toString());
                }
                String encodeAsString = Base64.encodeAsString(encoded);
                if (encodeAsString != null) {
                    this.sharedPreferences.edit().putString(ENCRYPTED_AES_KEY, encodeAsString).apply();
                    logger.info("Generated and saved the Encrypted AES encryption key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key to SharedPreferences.");
                } else {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Error in Base64 encoding of the Encrypted AES key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key using the rsaKeyAlias: ");
                    stringBuilder3.append(str);
                    throw new KeyNotGeneratedException(stringBuilder3.toString());
                }
            }
            throw new KeyNotGeneratedException("Error in generating the AES encryption key for the alias: AesGcmNoPadding18-encrypted-encryption-key");
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error in generating the RSA Encryption key for the rsaKeyAlias: ");
            stringBuilder.append(str);
            stringBuilder.append(" in ");
            stringBuilder.append(ANDROID_KEY_STORE_NAME);
            throw new KeyNotGeneratedException(stringBuilder.toString(), e);
        } catch (Throwable e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error in generating the AES key and RSA encrypting the AES key using the rsaKeyAlias: ");
            stringBuilder.append(str);
            stringBuilder.append(" in ");
            stringBuilder.append(ANDROID_KEY_STORE_NAME);
            throw new KeyNotGeneratedException(stringBuilder.toString(), e2);
        }
        return generateKey;
    }

    public synchronized Key retrieveKey(String str) throws KeyNotFoundException {
        byte[] decode;
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            StringBuilder stringBuilder;
            if (!instance.containsAlias(str)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("The RSA Key identified by the alias: ");
                stringBuilder.append(str);
                stringBuilder.append(" cannot be found in ");
                stringBuilder.append(ANDROID_KEY_STORE_NAME);
                throw new KeyNotFoundException(stringBuilder.toString());
            } else if (this.sharedPreferences.contains(ENCRYPTED_AES_KEY)) {
                logger.debug("Loading the encryption key from SharedPreferences");
                String string = this.sharedPreferences.getString(ENCRYPTED_AES_KEY, null);
                if (string != null) {
                    decode = Base64.decode(string);
                    if (decode == null || decode.length == 0) {
                        throw new KeyNotFoundException("Unable to Base64 decode the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key");
                    }
                    decode = rsaDecrypt(str, decode);
                    if (decode == null || decode.length == 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to RSA decrypt the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key using the RSA key identified by keyAlias: ");
                        stringBuilder.append(str);
                        throw new KeyNotFoundException(stringBuilder.toString());
                    }
                } else {
                    throw new KeyNotFoundException("Unable to retrieve the encrypted AES Key identified by AesGcmNoPadding18-encrypted-encryption-key from the SharedPreferences.");
                }
            } else {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: AesGcmNoPadding18-encrypted-encryption-key");
            }
        } catch (Throwable e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error occurred while accessing AndroidKeyStore to retrieve the key for keyAlias: ");
            stringBuilder2.append(str);
            throw new KeyNotFoundException(stringBuilder2.toString(), e);
        }
        return new SecretKeySpec(decode, "AES");
    }

    public synchronized void deleteKey(String str) {
        try {
            this.sharedPreferences.edit().remove(ENCRYPTED_AES_KEY).apply();
        } catch (Throwable e) {
            logger.error("Error in deleting the encrypted AES key identified by AesGcmNoPadding18-encrypted-encryption-key from SharedPreferences.", e);
        }
        try {
            KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE_NAME);
            instance.load(null);
            instance.deleteEntry(str);
        } catch (Throwable e2) {
            Log log = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error in deleting the RSA Key identified by the keyAlias: ");
            stringBuilder.append(str);
            stringBuilder.append(" from ");
            stringBuilder.append(ANDROID_KEY_STORE_NAME);
            log.error(stringBuilder.toString(), e2);
        }
        return;
    }
}
