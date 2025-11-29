package androidx.core.p022c.p024b;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.core.p033os.CancellationSignal;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

@Deprecated
/* renamed from: androidx.core.c.b.a */
/* loaded from: classes.dex */
public class FingerprintManagerCompat {

    /* renamed from: a */
    private final Context f4628a;

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0503a {
        /* renamed from: a */
        public void m39762a() {
        }

        /* renamed from: a */
        public void m39761a(int i, CharSequence charSequence) {
        }

        /* renamed from: a */
        public void m39760a(C0504b bVar) {
        }

        /* renamed from: b */
        public void m39759b(int i, CharSequence charSequence) {
        }
    }

    @NonNull
    /* renamed from: a */
    public static FingerprintManagerCompat m39769a(@NonNull Context context) {
        return new FingerprintManagerCompat(context);
    }

    private FingerprintManagerCompat(Context context) {
        this.f4628a = context;
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: a */
    public boolean m39770a() {
        FingerprintManager b;
        return Build.VERSION.SDK_INT >= 23 && (b = m39763b(this.f4628a)) != null && b.hasEnrolledFingerprints();
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: b */
    public boolean m39764b() {
        FingerprintManager b;
        return Build.VERSION.SDK_INT >= 23 && (b = m39763b(this.f4628a)) != null && b.isHardwareDetected();
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    /* renamed from: a */
    public void m39765a(@Nullable C0505c cVar, int i, @Nullable CancellationSignal bVar, @NonNull AbstractC0503a aVar, @Nullable Handler handler) {
        FingerprintManager b;
        if (Build.VERSION.SDK_INT >= 23 && (b = m39763b(this.f4628a)) != null) {
            b.authenticate(m39766a(cVar), bVar != null ? (android.os.CancellationSignal) bVar.m39300d() : null, i, m39767a(aVar), handler);
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: b */
    private static FingerprintManager m39763b(@NonNull Context context) {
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
    private static FingerprintManager.CryptoObject m39766a(C0505c cVar) {
        if (cVar == null) {
            return null;
        }
        if (cVar.m39756b() != null) {
            return new FingerprintManager.CryptoObject(cVar.m39756b());
        }
        if (cVar.m39757a() != null) {
            return new FingerprintManager.CryptoObject(cVar.m39757a());
        }
        if (cVar.m39755c() != null) {
            return new FingerprintManager.CryptoObject(cVar.m39755c());
        }
        return null;
    }

    @RequiresApi(23)
    /* renamed from: a */
    static C0505c m39768a(FingerprintManager.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        if (cryptoObject.getCipher() != null) {
            return new C0505c(cryptoObject.getCipher());
        }
        if (cryptoObject.getSignature() != null) {
            return new C0505c(cryptoObject.getSignature());
        }
        if (cryptoObject.getMac() != null) {
            return new C0505c(cryptoObject.getMac());
        }
        return null;
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static FingerprintManager.AuthenticationCallback m39767a(final AbstractC0503a aVar) {
        return new FingerprintManager.AuthenticationCallback() { // from class: androidx.core.c.b.a.1
            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                AbstractC0503a.this.m39761a(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationHelp(int i, CharSequence charSequence) {
                AbstractC0503a.this.m39759b(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                AbstractC0503a.this.m39760a(new C0504b(FingerprintManagerCompat.m39768a(authenticationResult.getCryptoObject())));
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationFailed() {
                AbstractC0503a.this.m39762a();
            }
        };
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$c */
    /* loaded from: classes.dex */
    public static class C0505c {

        /* renamed from: a */
        private final Signature f4631a;

        /* renamed from: b */
        private final Cipher f4632b;

        /* renamed from: c */
        private final Mac f4633c;

        public C0505c(@NonNull Signature signature) {
            this.f4631a = signature;
            this.f4632b = null;
            this.f4633c = null;
        }

        public C0505c(@NonNull Cipher cipher) {
            this.f4632b = cipher;
            this.f4631a = null;
            this.f4633c = null;
        }

        public C0505c(@NonNull Mac mac) {
            this.f4633c = mac;
            this.f4632b = null;
            this.f4631a = null;
        }

        @Nullable
        /* renamed from: a */
        public Signature m39757a() {
            return this.f4631a;
        }

        @Nullable
        /* renamed from: b */
        public Cipher m39756b() {
            return this.f4632b;
        }

        @Nullable
        /* renamed from: c */
        public Mac m39755c() {
            return this.f4633c;
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$b */
    /* loaded from: classes.dex */
    public static final class C0504b {

        /* renamed from: a */
        private final C0505c f4630a;

        public C0504b(C0505c cVar) {
            this.f4630a = cVar;
        }

        /* renamed from: a */
        public C0505c m39758a() {
            return this.f4630a;
        }
    }
}
