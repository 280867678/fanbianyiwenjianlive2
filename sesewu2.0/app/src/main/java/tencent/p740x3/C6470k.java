package tencent.p740x3;

import android.annotation.TargetApi;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;

/* renamed from: tencent.x3.k */
/* loaded from: classes.dex */
public final class C6470k {

    /* renamed from: a */
    public KeyStore f24369a;

    @TargetApi(23)
    public C6470k() {
        Exception e;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f24369a = keyStore;
            keyStore.load(null);
            KeyStore keyStore2 = this.f24369a;
            if (keyStore2 != null && !keyStore2.containsAlias("fl.install.id.sec.key")) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(new KeyGenParameterSpec.Builder("fl.install.id.sec.key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setDigests("SHA-256", "SHA-512").build());
                keyGenerator.generateKey();
            }
        } catch (IOException e2) {
            e = e2;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (NullPointerException e3) {
            e = e3;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (InvalidAlgorithmParameterException e4) {
            e = e4;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (KeyStoreException e5) {
            e = e5;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (NoSuchAlgorithmException e6) {
            e = e6;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (NoSuchProviderException e7) {
            e = e7;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (CertificateException e8) {
            e = e8;
            e.getMessage();
            Log.getStackTraceString(e);
        } catch (Exception e9) {
            e9.getMessage();
            Log.getStackTraceString(e9);
        }
    }
}
