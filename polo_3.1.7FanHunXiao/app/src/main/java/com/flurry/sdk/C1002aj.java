package com.flurry.sdk;

import android.annotation.TargetApi;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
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

/* renamed from: com.flurry.sdk.aj */
/* loaded from: classes.dex */
public final class C1002aj {

    /* renamed from: a */
    public KeyStore f2230a;

    @TargetApi(23)
    public C1002aj() {
        Exception e;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                this.f2230a = KeyStore.getInstance("AndroidKeyStore");
                this.f2230a.load(null);
                if (this.f2230a != null && !this.f2230a.containsAlias("fl.install.id.sec.key")) {
                    KeyGenerator instance = KeyGenerator.getInstance(LitePalSupport.AES, "AndroidKeyStore");
                    instance.init(new KeyGenParameterSpec.Builder("fl.install.id.sec.key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setDigests(AESCrypt.HASH_ALGORITHM, "SHA-512").build());
                    instance.generateKey();
                }
            } catch (IOException e2) {
                e = e2;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NullPointerException e3) {
                e = e3;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (InvalidAlgorithmParameterException e4) {
                e = e4;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (KeyStoreException e5) {
                e = e5;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (NoSuchProviderException e7) {
                e = e7;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (CertificateException e8) {
                e = e8;
                C1150cy.m19608a(5, "KeystoreProvider", "Error while generating Key" + e.getMessage(), e);
            } catch (Exception e9) {
                C1150cy.m19608a(5, "KeystoreProvider", "Unknown Error while generating Key" + e9.getMessage(), e9);
            }
        }
    }

    /* renamed from: a */
    public final Key m19868a() {
        KeyStore keyStore;
        if (Build.VERSION.SDK_INT < 23 || (keyStore = this.f2230a) == null) {
            return null;
        }
        try {
            return keyStore.getKey("fl.install.id.sec.key", null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException unused) {
            C1150cy.m19609a(6, "KeystoreProvider", "Error in getting key.");
            return null;
        }
    }
}
