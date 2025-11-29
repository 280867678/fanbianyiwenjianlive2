package androidx.core.p019c.p021b;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.core.p030os.CancellationSignal;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

@Deprecated
/* renamed from: androidx.core.c.b.a */
/* loaded from: classes.dex */
public final class FingerprintManagerCompat {

    /* renamed from: a */
    private final Context f3271a;

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0387a {
        /* renamed from: a */
        public void m35965a() {
        }

        /* renamed from: a */
        public void m35964a(int i, CharSequence charSequence) {
        }

        /* renamed from: a */
        public void m35963a(C0388b bVar) {
        }

        /* renamed from: b */
        public void m35962b(int i, CharSequence charSequence) {
        }
    }

    @NonNull
    /* renamed from: a */
    public static FingerprintManagerCompat m35972a(@NonNull Context context) {
        return new FingerprintManagerCompat(context);
    }

    private FingerprintManagerCompat(Context context) {
        this.f3271a = context;
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: a */
    public boolean m35973a() {
        FingerprintManager b;
        return Build.VERSION.SDK_INT >= 23 && (b = m35966b(this.f3271a)) != null && b.hasEnrolledFingerprints();
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: b */
    public boolean m35967b() {
        FingerprintManager b;
        return Build.VERSION.SDK_INT >= 23 && (b = m35966b(this.f3271a)) != null && b.isHardwareDetected();
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: a */
    public void m35968a(@Nullable C0389c cVar, int i, @Nullable CancellationSignal bVar, @NonNull AbstractC0387a aVar, @Nullable Handler handler) {
        FingerprintManager b;
        if (Build.VERSION.SDK_INT >= 23 && (b = m35966b(this.f3271a)) != null) {
            b.authenticate(m35969a(cVar), bVar != null ? (android.os.CancellationSignal) bVar.m35528d() : null, i, m35970a(aVar), handler);
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: b */
    private static FingerprintManager m35966b(@NonNull Context context) {
        if (Build.VERSION.SDK_INT == 23) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        if (Build.VERSION.SDK_INT <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return null;
        }
        return (FingerprintManager) context.getSystemService(FingerprintManager.class);
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static FingerprintManager.CryptoObject m35969a(C0389c cVar) {
        if (cVar == null) {
            return null;
        }
        if (cVar.m35959b() != null) {
            return new FingerprintManager.CryptoObject(cVar.m35959b());
        }
        if (cVar.m35960a() != null) {
            return new FingerprintManager.CryptoObject(cVar.m35960a());
        }
        if (cVar.m35958c() != null) {
            return new FingerprintManager.CryptoObject(cVar.m35958c());
        }
        return null;
    }

    @RequiresApi(23)
    /* renamed from: a */
    static C0389c m35971a(FingerprintManager.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        if (cryptoObject.getCipher() != null) {
            return new C0389c(cryptoObject.getCipher());
        }
        if (cryptoObject.getSignature() != null) {
            return new C0389c(cryptoObject.getSignature());
        }
        if (cryptoObject.getMac() != null) {
            return new C0389c(cryptoObject.getMac());
        }
        return null;
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static FingerprintManager.AuthenticationCallback m35970a(final AbstractC0387a aVar) {
        return new FingerprintManager.AuthenticationCallback() { // from class: androidx.core.c.b.a.1
            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                AbstractC0387a.this.m35964a(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationHelp(int i, CharSequence charSequence) {
                AbstractC0387a.this.m35962b(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                AbstractC0387a.this.m35963a(new C0388b(FingerprintManagerCompat.m35971a(authenticationResult.getCryptoObject())));
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationFailed() {
                AbstractC0387a.this.m35965a();
            }
        };
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$c */
    /* loaded from: classes.dex */
    public static class C0389c {

        /* renamed from: a */
        private final Signature f3274a;

        /* renamed from: b */
        private final Cipher f3275b;

        /* renamed from: c */
        private final Mac f3276c;

        public C0389c(@NonNull Signature signature) {
            this.f3274a = signature;
            this.f3275b = null;
            this.f3276c = null;
        }

        public C0389c(@NonNull Cipher cipher) {
            this.f3275b = cipher;
            this.f3274a = null;
            this.f3276c = null;
        }

        public C0389c(@NonNull Mac mac) {
            this.f3276c = mac;
            this.f3275b = null;
            this.f3274a = null;
        }

        @Nullable
        /* renamed from: a */
        public Signature m35960a() {
            return this.f3274a;
        }

        @Nullable
        /* renamed from: b */
        public Cipher m35959b() {
            return this.f3275b;
        }

        @Nullable
        /* renamed from: c */
        public Mac m35958c() {
            return this.f3276c;
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$b */
    /* loaded from: classes.dex */
    public static final class C0388b {

        /* renamed from: a */
        private final C0389c f3273a;

        public C0388b(C0389c cVar) {
            this.f3273a = cVar;
        }

        /* renamed from: a */
        public C0389c m35961a() {
            return this.f3273a;
        }
    }
}
