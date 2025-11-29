package a.b.v.e.b;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.n0;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: FingerprintManagerCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f380a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: a.b.v.e.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0022a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f381a;

        C0022a(b bVar) {
            this.f381a = bVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i2, CharSequence charSequence) {
            this.f381a.a(i2, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f381a.a();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i2, CharSequence charSequence) {
            this.f381a.b(i2, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f381a.a(new c(a.a(authenticationResult.getCryptoObject())));
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a() {
        }

        public void a(int i2, CharSequence charSequence) {
        }

        public void a(c cVar) {
        }

        public void b(int i2, CharSequence charSequence) {
        }
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f382a;

        public c(d dVar) {
            this.f382a = dVar;
        }

        public d a() {
            return this.f382a;
        }
    }

    private a(Context context) {
        this.f380a = context;
    }

    @g0
    public static a a(@g0 Context context) {
        return new a(context);
    }

    @n0("android.permission.USE_FINGERPRINT")
    public boolean b() {
        FingerprintManager b2;
        return Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f380a)) != null && b2.isHardwareDetected();
    }

    @n0("android.permission.USE_FINGERPRINT")
    public boolean a() {
        FingerprintManager b2;
        return Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f380a)) != null && b2.hasEnrolledFingerprints();
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f383a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f384b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f385c;

        public d(@g0 Signature signature) {
            this.f383a = signature;
            this.f384b = null;
            this.f385c = null;
        }

        @h0
        public Cipher a() {
            return this.f384b;
        }

        @h0
        public Mac b() {
            return this.f385c;
        }

        @h0
        public Signature c() {
            return this.f383a;
        }

        public d(@g0 Cipher cipher) {
            this.f384b = cipher;
            this.f383a = null;
            this.f385c = null;
        }

        public d(@g0 Mac mac) {
            this.f385c = mac;
            this.f384b = null;
            this.f383a = null;
        }
    }

    @h0
    @l0(23)
    private static FingerprintManager b(@g0 Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    @n0("android.permission.USE_FINGERPRINT")
    public void a(@h0 d dVar, int i2, @h0 android.support.v4.os.b bVar, @g0 b bVar2, @h0 Handler handler) {
        FingerprintManager b2;
        if (Build.VERSION.SDK_INT >= 23 && (b2 = b(this.f380a)) != null) {
            b2.authenticate(a(dVar), bVar != null ? (CancellationSignal) bVar.b() : null, i2, a(bVar2), handler);
        }
    }

    @l0(23)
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

    @l0(23)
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

    @l0(23)
    private static FingerprintManager.AuthenticationCallback a(b bVar) {
        return new C0022a(bVar);
    }
}
