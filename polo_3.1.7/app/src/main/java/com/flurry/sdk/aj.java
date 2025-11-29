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

/* loaded from: classes.dex */
public final class aj {

    /* renamed from: a  reason: collision with root package name */
    public KeyStore f1471a;

    @TargetApi(23)
    public aj() {
        Exception e2;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                this.f1471a = KeyStore.getInstance("AndroidKeyStore");
                this.f1471a.load(null);
                if (this.f1471a != null && !this.f1471a.containsAlias("fl.install.id.sec.key")) {
                    KeyGenerator instance = KeyGenerator.getInstance(LitePalSupport.AES, "AndroidKeyStore");
                    instance.init(new KeyGenParameterSpec.Builder("fl.install.id.sec.key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setDigests(AESCrypt.HASH_ALGORITHM, "SHA-512").build());
                    instance.generateKey();
                }
            } catch (IOException e3) {
                e2 = e3;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (NullPointerException e4) {
                e2 = e4;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (InvalidAlgorithmParameterException e5) {
                e2 = e5;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (KeyStoreException e6) {
                e2 = e6;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (NoSuchAlgorithmException e7) {
                e2 = e7;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (NoSuchProviderException e8) {
                e2 = e8;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (CertificateException e9) {
                e2 = e9;
                cy.a(5, "KeystoreProvider", "Error while generating Key" + e2.getMessage(), e2);
            } catch (Exception e10) {
                cy.a(5, "KeystoreProvider", "Unknown Error while generating Key" + e10.getMessage(), e10);
            }
        }
    }

    public final Key a() {
        KeyStore keyStore;
        if (Build.VERSION.SDK_INT < 23 || (keyStore = this.f1471a) == null) {
            return null;
        }
        try {
            return keyStore.getKey("fl.install.id.sec.key", null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException unused) {
            cy.a(6, "KeystoreProvider", "Error in getting key.");
            return null;
        }
    }
}
