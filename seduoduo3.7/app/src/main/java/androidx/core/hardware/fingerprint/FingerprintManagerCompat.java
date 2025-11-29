package androidx.core.hardware.fingerprint;

import android.hardware.fingerprint.FingerprintManager;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

@Deprecated
/* loaded from: classes.dex */
public class FingerprintManagerCompat {

    /* renamed from: androidx.core.hardware.fingerprint.FingerprintManagerCompat$1 */
    /* loaded from: classes.dex */
    public class C02561 extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a */
        public final /* synthetic */ AuthenticationCallback f3336a;

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.f3336a.m39914a(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f3336a.m39915a();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.f3336a.m39912b(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f3336a.m39913a(new AuthenticationResult(FingerprintManagerCompat.m39916a(authenticationResult.getCryptoObject())));
        }
    }

    /* loaded from: classes.dex */
    public static abstract class AuthenticationCallback {
        /* renamed from: a */
        public void m39915a() {
        }

        /* renamed from: a */
        public void m39914a(int i, CharSequence charSequence) {
        }

        /* renamed from: a */
        public void m39913a(AuthenticationResult authenticationResult) {
        }

        /* renamed from: b */
        public void m39912b(int i, CharSequence charSequence) {
        }
    }

    /* loaded from: classes.dex */
    public static final class AuthenticationResult {

        /* renamed from: a */
        public final CryptoObject f3337a;

        public AuthenticationResult(CryptoObject cryptoObject) {
            this.f3337a = cryptoObject;
        }
    }

    /* renamed from: a */
    public static CryptoObject m39916a(FingerprintManager.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        if (cryptoObject.getCipher() != null) {
            return new CryptoObject(cryptoObject.getCipher());
        }
        if (cryptoObject.getSignature() != null) {
            return new CryptoObject(cryptoObject.getSignature());
        }
        if (cryptoObject.getMac() != null) {
            return new CryptoObject(cryptoObject.getMac());
        }
        return null;
    }

    /* loaded from: classes.dex */
    public static class CryptoObject {

        /* renamed from: a */
        public final Signature f3338a;

        /* renamed from: b */
        public final Cipher f3339b;

        /* renamed from: c */
        public final Mac f3340c;

        public CryptoObject(@NonNull Signature signature) {
            this.f3338a = signature;
            this.f3339b = null;
            this.f3340c = null;
        }

        public CryptoObject(@NonNull Cipher cipher) {
            this.f3339b = cipher;
            this.f3338a = null;
            this.f3340c = null;
        }

        public CryptoObject(@NonNull Mac mac) {
            this.f3340c = mac;
            this.f3339b = null;
            this.f3338a = null;
        }
    }
}
