package com.bumptech.glide.load.engine.c0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.resource.bitmap.g;
import com.bumptech.glide.util.l;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BitmapPreFillRunner.java */
/* loaded from: classes.dex */
public final class a implements Runnable {
    static final int A0 = 4;
    @VisibleForTesting
    static final String w0 = "PreFillRunner";
    static final long y0 = 32;
    static final long z0 = 40;
    private final e o0;
    private final j p0;
    private final c q0;
    private final C0146a r0;
    private final Set<d> s0;
    private final Handler t0;
    private long u0;
    private boolean v0;
    private static final C0146a x0 = new C0146a();
    static final long B0 = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BitmapPreFillRunner.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.c0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0146a {
        C0146a() {
        }

        long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapPreFillRunner.java */
    /* loaded from: classes.dex */
    public static final class b implements c {
        b() {
        }

        @Override // com.bumptech.glide.load.c
        public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(e eVar, j jVar, c cVar) {
        this(eVar, jVar, cVar, x0, new Handler(Looper.getMainLooper()));
    }

    private long c() {
        return this.p0.c() - this.p0.b();
    }

    private long d() {
        long j = this.u0;
        this.u0 = Math.min(4 * j, B0);
        return j;
    }

    @VisibleForTesting
    boolean a() {
        Bitmap bitmap;
        long a2 = this.r0.a();
        while (!this.q0.b() && !a(a2)) {
            d c2 = this.q0.c();
            if (!this.s0.contains(c2)) {
                this.s0.add(c2);
                bitmap = this.o0.b(c2.d(), c2.b(), c2.a());
            } else {
                bitmap = Bitmap.createBitmap(c2.d(), c2.b(), c2.a());
            }
            int a3 = l.a(bitmap);
            if (c() >= a3) {
                this.p0.a(new b(), g.a(bitmap, this.o0));
            } else {
                this.o0.a(bitmap);
            }
            if (Log.isLoggable(w0, 3)) {
                Log.d(w0, "allocated [" + c2.d() + "x" + c2.b() + "] " + c2.a() + " size: " + a3);
            }
        }
        return !this.v0 && !this.q0.b();
    }

    public void b() {
        this.v0 = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.t0.postDelayed(this, d());
        }
    }

    @VisibleForTesting
    a(e eVar, j jVar, c cVar, C0146a aVar, Handler handler) {
        this.s0 = new HashSet();
        this.u0 = z0;
        this.o0 = eVar;
        this.p0 = jVar;
        this.q0 = cVar;
        this.r0 = aVar;
        this.t0 = handler;
    }

    private boolean a(long j) {
        return this.r0.a() - j >= 32;
    }
}
