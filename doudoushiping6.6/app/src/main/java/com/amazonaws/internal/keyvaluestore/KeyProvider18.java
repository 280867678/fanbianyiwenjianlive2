package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.KeyPairGeneratorSpec;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes2.dex */
public class KeyProvider18 implements KeyProvider {

    /* renamed from: a */
    static final String f6399a = "AES";

    /* renamed from: b */
    static final int f6400b = 256;

    /* renamed from: c */
    static final String f6401c = "AndroidKeyStore";

    /* renamed from: d */
    static final String f6402d = "RSA";

    /* renamed from: e */
    static final String f6403e = "RSA/ECB/PKCS1Padding";

    /* renamed from: f */
    static final String f6404f = "AndroidOpenSSL";

    /* renamed from: g */
    static final String f6405g = "AesGcmNoPadding18-encrypted-encryption-key";

    /* renamed from: h */
    static final String f6406h = ".rsaKeyStoreAlias";

    /* renamed from: i */
    private static final Log f6407i = LogFactory.m65837a(KeyProvider18.class);

    /* renamed from: j */
    private SecureRandom f6408j;

    /* renamed from: k */
    private Context f6409k;

    /* renamed from: l */
    private SharedPreferences f6410l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyProvider18(Context context, SharedPreferences sharedPreferences) {
        this.f6409k = context;
        this.f6410l = sharedPreferences;
    }

    /* renamed from: a */
    private byte[] m65862a(String str, byte[] bArr) {
        try {
            KeyStore keyStore = KeyStore.getInstance(f6401c);
            keyStore.load(null);
            Cipher cipher = Cipher.getInstance(f6403e, f6404f);
            cipher.init(1, ((KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null)).getCertificate().getPublicKey());
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Log log = f6407i;
            log.mo65841e("Exception occurred while encrypting data. " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private byte[] m65861b(String str, byte[] bArr) {
        try {
            KeyStore keyStore = KeyStore.getInstance(f6401c);
            keyStore.load(null);
            Cipher cipher = Cipher.getInstance(f6403e, f6404f);
            cipher.init(2, ((KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null)).getPrivateKey());
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            f6407i.mo65840e("Exception occurred while decrypting the encrypted AES key. ", e);
            return null;
        }
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: a */
    public synchronized Key mo65860a(String str) throws KeyNotGeneratedException {
        SecretKey generateKey;
        try {
            try {
                KeyStore.getInstance(f6401c).load(null);
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 30);
                KeyPairGeneratorSpec.Builder alias = new KeyPairGeneratorSpec.Builder(this.f6409k).setAlias(str);
                KeyPairGeneratorSpec build = alias.setSubject(new X500Principal("CN=" + str)).setSerialNumber(BigInteger.TEN).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f6402d, f6401c);
                keyPairGenerator.initialize(build);
                keyPairGenerator.generateKeyPair();
                try {
                    this.f6408j = new SecureRandom();
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(256, this.f6408j);
                    generateKey = keyGenerator.generateKey();
                    if (generateKey != null) {
                        byte[] encoded = generateKey.getEncoded();
                        if (encoded == null || encoded.length == 0) {
                            throw new KeyNotGeneratedException("Error in generating the AES encryption key for the alias: AesGcmNoPadding18-encrypted-encryption-key");
                        }
                        byte[] a = m65862a(str, encoded);
                        if (a == null || a.length == 0) {
                            throw new KeyNotGeneratedException("Error in RSA encrypting the AES encryption key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key using the rsaKeyAlias: " + str);
                        }
                        String encodeAsString = Base64.encodeAsString(a);
                        if (encodeAsString != null) {
                            this.f6410l.edit().putString(f6405g, encodeAsString).apply();
                            f6407i.mo65847c("Generated and saved the Encrypted AES encryption key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key to SharedPreferences.");
                        } else {
                            throw new KeyNotGeneratedException("Error in Base64 encoding of the Encrypted AES key for the AES keyAlias: AesGcmNoPadding18-encrypted-encryption-key using the rsaKeyAlias: " + str);
                        }
                    } else {
                        throw new KeyNotGeneratedException("Error in generating the AES encryption key for the alias: AesGcmNoPadding18-encrypted-encryption-key");
                    }
                } catch (Exception e) {
                    throw new KeyNotGeneratedException("Error in generating the AES key and RSA encrypting the AES key using the rsaKeyAlias: " + str + " in " + f6401c, e);
                }
            } catch (Exception e2) {
                throw new KeyNotGeneratedException("Error in generating the RSA Encryption key for the rsaKeyAlias: " + str + " in " + f6401c, e2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return generateKey;
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: b */
    public synchronized Key mo65859b(String str) throws KeyNotFoundException {
        byte[] b;
        try {
            KeyStore keyStore = KeyStore.getInstance(f6401c);
            keyStore.load(null);
            if (!keyStore.containsAlias(str)) {
                throw new KeyNotFoundException("The RSA Key identified by the alias: " + str + " cannot be found in " + f6401c);
            } else if (this.f6410l.contains(f6405g)) {
                f6407i.mo65850b("Loading the encryption key from SharedPreferences");
                String string = this.f6410l.getString(f6405g, null);
                if (string != null) {
                    byte[] decode = Base64.decode(string);
                    if (decode == null || decode.length == 0) {
                        throw new KeyNotFoundException("Unable to Base64 decode the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key");
                    }
                    b = m65861b(str, decode);
                    if (b == null || b.length == 0) {
                        throw new KeyNotFoundException("Unable to RSA decrypt the encrypted AES key identified by: AesGcmNoPadding18-encrypted-encryption-key using the RSA key identified by keyAlias: " + str);
                    }
                } else {
                    throw new KeyNotFoundException("Unable to retrieve the encrypted AES Key identified by AesGcmNoPadding18-encrypted-encryption-key from the SharedPreferences.");
                }
            } else {
                throw new KeyNotFoundException("SharedPreferences does not have the key for keyAlias: AesGcmNoPadding18-encrypted-encryption-key");
            }
        } catch (Exception e) {
            throw new KeyNotFoundException("Error occurred while accessing AndroidKeyStore to retrieve the key for keyAlias: " + str, e);
        }
        return new SecretKeySpec(b, "AES");
    }

    @Override // com.amazonaws.internal.keyvaluestore.KeyProvider
    /* renamed from: c */
    public synchronized void mo65858c(String str) {
        try {
            this.f6410l.edit().remove(f6405g).apply();
        } catch (Exception e) {
            f6407i.mo65840e("Error in deleting the encrypted AES key identified by AesGcmNoPadding18-encrypted-encryption-key from SharedPreferences.", e);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(f6401c);
            keyStore.load(null);
            keyStore.deleteEntry(str);
        } catch (Exception e2) {
            Log log = f6407i;
            log.mo65840e("Error in deleting the RSA Key identified by the keyAlias: " + str + " from " + f6401c, e2);
        }
    }
}
