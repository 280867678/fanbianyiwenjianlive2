package d.b.a.q.p.c0;

import a.b.a.g0;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import d.b.a.q.h;
import d.b.a.q.p.a0.j;
import d.b.a.q.p.z.e;
import d.b.a.q.r.c.f;
import d.b.a.w.l;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BitmapPreFillRunner.java */
/* loaded from: classes.dex */
public final class a implements Runnable {
    @w0

    /* renamed from: i  reason: collision with root package name */
    static final String f6575i = "PreFillRunner";

    /* renamed from: k  reason: collision with root package name */
    static final long f6577k = 32;
    static final long l = 40;
    static final int m = 4;

    /* renamed from: a  reason: collision with root package name */
    private final e f6578a;

    /* renamed from: b  reason: collision with root package name */
    private final j f6579b;

    /* renamed from: c  reason: collision with root package name */
    private final c f6580c;

    /* renamed from: d  reason: collision with root package name */
    private final C0171a f6581d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<d> f6582e;

    /* renamed from: f  reason: collision with root package name */
    private final Handler f6583f;

    /* renamed from: g  reason: collision with root package name */
    private long f6584g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6585h;

    /* renamed from: j  reason: collision with root package name */
    private static final C0171a f6576j = new C0171a();
    static final long n = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BitmapPreFillRunner.java */
    @w0
    /* renamed from: d.b.a.q.p.c0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0171a {
        C0171a() {
        }

        long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapPreFillRunner.java */
    /* loaded from: classes.dex */
    public static final class b implements h {
        b() {
        }

        @Override // d.b.a.q.h
        public void a(@g0 MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(e eVar, j jVar, c cVar) {
        this(eVar, jVar, cVar, f6576j, new Handler(Looper.getMainLooper()));
    }

    private long c() {
        return this.f6579b.b() - this.f6579b.c();
    }

    private long d() {
        long j2 = this.f6584g;
        this.f6584g = Math.min(4 * j2, n);
        return j2;
    }

    @w0
    boolean a() {
        Bitmap bitmap;
        long a2 = this.f6581d.a();
        while (!this.f6580c.b() && !a(a2)) {
            d c2 = this.f6580c.c();
            if (!this.f6582e.contains(c2)) {
                this.f6582e.add(c2);
                bitmap = this.f6578a.b(c2.d(), c2.b(), c2.a());
            } else {
                bitmap = Bitmap.createBitmap(c2.d(), c2.b(), c2.a());
            }
            int a3 = l.a(bitmap);
            if (c() >= a3) {
                this.f6579b.a(new b(), f.a(bitmap, this.f6578a));
            } else {
                this.f6578a.a(bitmap);
            }
            if (Log.isLoggable(f6575i, 3)) {
                Log.d(f6575i, "allocated [" + c2.d() + "x" + c2.b() + "] " + c2.a() + " size: " + a3);
            }
        }
        return !this.f6585h && !this.f6580c.b();
    }

    public void b() {
        this.f6585h = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f6583f.postDelayed(this, d());
        }
    }

    @w0
    a(e eVar, j jVar, c cVar, C0171a aVar, Handler handler) {
        this.f6582e = new HashSet();
        this.f6584g = l;
        this.f6578a = eVar;
        this.f6579b = jVar;
        this.f6580c = cVar;
        this.f6581d = aVar;
        this.f6583f = handler;
    }

    private boolean a(long j2) {
        return this.f6581d.a() - j2 >= f6577k;
    }
}
