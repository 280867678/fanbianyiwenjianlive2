package com.amazonaws.internal.keyvaluestore;

import android.security.keystore.KeyGenParameterSpec;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.security.Key;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* loaded from: classes2.dex */
class KeyProvider23 implements KeyProvider {

    /* renamed from: a */
    static final String f6411a = ".aesKeyStoreAlias";

    /* renamed from: b */
    private static final Log f6412b = LogFactory.m65837a(KeyProvider23.class);

    /* renamed from: c */
    private static final String f6413c = "AES";

    /* renamed from: d */
    private static final int f6414d = 256;

    /* renamed from: e */
    private static final String f6415e = "AndroidKeyStore";

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: b */
    public synchronized Key mo65859b(String str) throws KeyNotFoundException {
        Key key;
        try {
            KeyStore keyStore = KeyStore.getInstance(f6415e);
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                Log log = f6412b;
                log.mo65850b("AndroidKeyStore contains keyAlias " + str);
                f6412b.mo65850b("Loading the encryption key from Android KeyStore.");
                key = keyStore.getKey(str, null);
                if (key == null) {
                    throw new KeyNotFoundException("Key is null even though the keyAlias: " + str + " is present in " + f6415e);
                }
            } else {
                throw new KeyNotFoundException("AndroidKeyStore does not contain the keyAlias: " + str);
            }
        } catch (Exception e) {
            throw new KeyNotFoundException("Error occurred while accessing AndroidKeyStore to retrieve the key for keyAlias: " + str, e);
        }
        return key;
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: a */
    public synchronized Key mo65860a(String str) throws KeyNotGeneratedException {
        SecretKey generateKey;
        try {
            KeyStore keyStore = KeyStore.getInstance(f6415e);
            keyStore.load(null);
            if (!keyStore.containsAlias(str)) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", f6415e);
                keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(false).build());
                generateKey = keyGenerator.generateKey();
                Log log = f6412b;
                log.mo65847c("Generated the encryption key identified by the keyAlias: " + str + " using " + f6415e);
            } else {
                throw new KeyNotGeneratedException("Key already exists for the keyAlias: " + str + " in " + f6415e);
            }
        } catch (Exception e) {
            throw new KeyNotGeneratedException("Cannot generate a key for alias: " + str + " in " + f6415e, e);
        }
        return generateKey;
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: c */
    public synchronized void mo65858c(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance(f6415e);
            keyStore.load(null);
            keyStore.deleteEntry(str);
        } catch (Exception e) {
            Log log = f6412b;
            log.mo65840e("Error in deleting the key for keyAlias: " + str + " from Android KeyStore.", e);
        }
    }
}
