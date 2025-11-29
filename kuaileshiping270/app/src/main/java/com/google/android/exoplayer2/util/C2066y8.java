package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;

/* renamed from: com.google.android.exoplayer2.util.y8 */
/* loaded from: classes6.dex */
public final class C2066y8 {
    public KeyStore OooO00o;

    @TargetApi(23)
    public C2066y8() {
        Exception e;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.OooO00o = keyStore;
                keyStore.load(null);
                if (this.OooO00o != null && !this.OooO00o.containsAlias("fl.install.id.sec.key")) {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(new KeyGenParameterSpec.Builder("fl.install.id.sec.key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setDigests("SHA-256", "SHA-512").build());
                    keyGenerator.generateKey();
                }
            } catch (IOException e2) {
                e = e2;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NullPointerException e3) {
                e = e3;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (InvalidAlgorithmParameterException e4) {
                e = e4;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (KeyStoreException e5) {
                e = e5;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NoSuchProviderException e7) {
                e = e7;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (CertificateException e8) {
                e = e8;
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (Exception e9) {
                C1779qa.OooO0Oo(5, "KeystoreProvider", "Unknown Error while generating Key" + e9.getMessage(), e9);
            }
        }
    }

    public final Key OooO00o() {
        KeyStore keyStore;
        if (Build.VERSION.SDK_INT < 23 || (keyStore = this.OooO00o) == null) {
            return null;
        }
        try {
            return keyStore.getKey("fl.install.id.sec.key", null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException unused) {
            C1779qa.OooO0OO(6, "KeystoreProvider", "Error in getting key.");
            return null;
        }
    }
}
