package androidx.core.c.b;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: FingerprintManagerCompat.java */
@Deprecated
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: androidx.core.c.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0018a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f819a;

        C0018a(b bVar) {
            this.f819a = bVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.f819a.a(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f819a.a();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.f819a.b(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f819a.a(new c(a.a(authenticationResult.getCryptoObject())));
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a() {
        }

        public void a(int i, CharSequence charSequence) {
        }

        public void a(c cVar) {
        }

        public void b(int i, CharSequence charSequence) {
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f820a;

        public c(d dVar) {
            this.f820a = dVar;
        }

        public d a() {
            return this.f820a;
        }
    }

    private a(Context context) {
        this.f818a = context;
    }

    @NonNull
    public static a a(@NonNull Context context) {
        return new a(context);
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean b() {
        FingerprintManager b2;
        return Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f818a)) != null && b2.isHardwareDetected();
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean a() {
        FingerprintManager b2;
        return Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f818a)) != null && b2.hasEnrolledFingerprints();
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f821a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f822b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f823c;

        public d(@NonNull Signature signature) {
            this.f821a = signature;
            this.f822b = null;
            this.f823c = null;
        }

        @Nullable
        public Cipher a() {
            return this.f822b;
        }

        @Nullable
        public Mac b() {
            return this.f823c;
        }

        @Nullable
        public Signature c() {
            return this.f821a;
        }

        public d(@NonNull Cipher cipher) {
            this.f822b = cipher;
            this.f821a = null;
            this.f823c = null;
        }

        public d(@NonNull Mac mac) {
            this.f823c = mac;
            this.f822b = null;
            this.f821a = null;
        }
    }

    @Nullable
    @RequiresApi(23)
    private static FingerprintManager b(@NonNull Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i == 23) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        if (i <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return null;
        }
        return (FingerprintManager) context.getSystemService(FingerprintManager.class);
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public void a(@Nullable d dVar, int i, @Nullable androidx.core.os.b bVar, @NonNull b bVar2, @Nullable Handler handler) {
        FingerprintManager b2;
        if (Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f818a)) != null) {
            b2.authenticate(a(dVar), bVar != null ? (CancellationSignal) bVar.b() : null, i, a(bVar2), handler);
        }
    }

    @RequiresApi(23)
    private static FingerprintManager.CryptoObject a(d dVar) {
        if (dVar == null) {
            return null;
        }
        if (dVar.a() != null) {
            return new FingerprintManager.CryptoObject(dVar.a());
        }
        if (dVar.c() != null) {
            return new FingerprintManager.CryptoObject(dVar.c());
        }
        if (dVar.b() != null) {
            return new FingerprintManager.CryptoObject(dVar.b());
        }
        return null;
    }

    @RequiresApi(23)
    static d a(FingerprintManager.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        if (cryptoObject.getCipher() != null) {
            return new d(cryptoObject.getCipher());
        }
        if (cryptoObject.getSignature() != null) {
            return new d(cryptoObject.getSignature());
        }
        if (cryptoObject.getMac() != null) {
            return new d(cryptoObject.getMac());
        }
        return null;
    }

    @RequiresApi(23)
    private static FingerprintManager.AuthenticationCallback a(b bVar) {
        return new C0018a(bVar);
    }
}
