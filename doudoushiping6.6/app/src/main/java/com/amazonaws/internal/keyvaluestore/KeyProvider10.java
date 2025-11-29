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

/* loaded from: classes2.dex */
class KeyProvider10 implements KeyProvider {

    /* renamed from: a */
    static final String f6394a = "AesGcmNoPaddingEncryption10-encryption-key";

    /* renamed from: b */
    private static final Log f6395b = LogFactory.m65836a(KeyProvider10.class.getSimpleName());

    /* renamed from: c */
    private static final String f6396c = "AES";

    /* renamed from: d */
    private static final int f6397d = 256;

    /* renamed from: e */
    private SharedPreferences f6398e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyProvider10(SharedPreferences sharedPreferences) {
        this.f6398e = sharedPreferences;
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: a */
    public synchronized Key mo65860a(String str) throws KeyNotGeneratedException {
        SecretKey generateKey;
        try {
            SecureRandom secureRandom = new SecureRandom();
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256, secureRandom);
            generateKey = keyGenerator.generateKey();
            SecretKey generateKey2 = keyGenerator.generateKey();
            if (generateKey2 != null) {
                byte[] encoded = generateKey2.getEncoded();
                if (encoded == null || encoded.length == 0) {
                    throw new KeyNotGeneratedException("Error in getting the encoded bytes for the AES encryption key identified by the aesEncryptionKeyAlias: " + str);
                }
                String encodeAsString = Base64.encodeAsString(encoded);
                if (encodeAsString != null) {
                    this.f6398e.edit().putString(str, encodeAsString).apply();
                    Log log = f6395b;
                    log.mo65847c("Generated and saved the AES encryption key identified by the aesEncryptionKeyAlias: " + str + " to SharedPreferences.");
                } else {
                    throw new KeyNotGeneratedException("Error in Base64 encoding of the AES encryption key for the aesEncryptionKeyAlias: " + str);
                }
            } else {
                throw new KeyNotGeneratedException("Error in generating the AES encryption key identified by the aesEncryptionKeyAlias: " + str);
            }
        } catch (Exception e) {
            throw new KeyNotGeneratedException("Error in generating the AES Encryption key for the aesEncryptionKeyAlias", e);
        }
        return generateKey;
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: b */
    public synchronized Key mo65859b(String str) throws KeyNotFoundException {
        byte[] decode;
        try {
            if (this.f6398e.contains(str)) {
                f6395b.mo65850b("Loading the encryption key from SharedPreferences");
                String string = this.f6398e.getString(str, null);
                if (string != null) {
                    decode = Base64.decode(string);
                    if (decode == null || decode.length == 0) {
                        throw new KeyNotFoundException("Error in Base64 decoding the AES encryption key identified by the keyAlias: " + str);
                    }
                } else {
                    throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: " + str);
                }
            } else {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: " + str);
            }
        } catch (Exception e) {
            throw new KeyNotFoundException("Error occurred while retrieving key for keyAlias: " + str, e);
        }
        return new SecretKeySpec(decode, "AES");
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: c */
    public synchronized void mo65858c(String str) {
        try {
            this.f6398e.edit().remove(str).apply();
        } catch (Exception e) {
            Log log = f6395b;
            log.mo65840e("Error in deleting the AES key identified by " + str + " from SharedPreferences.", e);
        }
    }
}
