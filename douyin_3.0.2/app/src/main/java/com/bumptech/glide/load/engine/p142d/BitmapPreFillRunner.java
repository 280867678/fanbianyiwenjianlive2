package com.bumptech.glide.load.engine.p142d;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.C1996l;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.d.a */
/* loaded from: classes.dex */
public final class BitmapPreFillRunner implements Runnable {
    @VisibleForTesting

    /* renamed from: a */
    static final String f11841a = "PreFillRunner";

    /* renamed from: b */
    static final long f11842b = 32;

    /* renamed from: c */
    static final long f11843c = 40;

    /* renamed from: d */
    static final int f11844d = 4;

    /* renamed from: g */
    private final BitmapPool f11847g;

    /* renamed from: h */
    private final MemoryCache f11848h;

    /* renamed from: i */
    private final PreFillQueue f11849i;

    /* renamed from: j */
    private final C1883a f11850j;

    /* renamed from: k */
    private final Set<PreFillType> f11851k;

    /* renamed from: l */
    private final Handler f11852l;

    /* renamed from: m */
    private long f11853m;

    /* renamed from: n */
    private boolean f11854n;

    /* renamed from: f */
    private static final C1883a f11846f = new C1883a();

    /* renamed from: e */
    static final long f11845e = TimeUnit.SECONDS.toMillis(1);

    public BitmapPreFillRunner(BitmapPool eVar, MemoryCache jVar, PreFillQueue cVar) {
        this(eVar, jVar, cVar, f11846f, new Handler(Looper.getMainLooper()));
    }

    @VisibleForTesting
    BitmapPreFillRunner(BitmapPool eVar, MemoryCache jVar, PreFillQueue cVar, C1883a aVar, Handler handler) {
        this.f11851k = new HashSet();
        this.f11853m = f11843c;
        this.f11847g = eVar;
        this.f11848h = jVar;
        this.f11849i = cVar;
        this.f11850j = aVar;
        this.f11852l = handler;
    }

    /* renamed from: a */
    public void m24962a() {
        this.f11854n = true;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m24960b() {
        Bitmap bitmap;
        long a = this.f11850j.m24957a();
        while (!this.f11849i.m24951c() && !m24961a(a)) {
            PreFillType a2 = this.f11849i.m24953a();
            if (!this.f11851k.contains(a2)) {
                this.f11851k.add(a2);
                bitmap = this.f11847g.mo25067b(a2.m24950a(), a2.m24949b(), a2.m24948c());
            } else {
                bitmap = Bitmap.createBitmap(a2.m24950a(), a2.m24949b(), a2.m24948c());
            }
            int b = C1996l.m24166b(bitmap);
            if (m24959c() >= b) {
                this.f11848h.mo25006b(new C1884b(), BitmapResource.m24687a(bitmap, this.f11847g));
            } else {
                this.f11847g.mo24640a(bitmap);
            }
            if (Log.isLoggable(f11841a, 3)) {
                Log.d(f11841a, "allocated [" + a2.m24950a() + "x" + a2.m24949b() + "] " + a2.m24948c() + " size: " + b);
            }
        }
        return !this.f11854n && !this.f11849i.m24951c();
    }

    /* renamed from: a */
    private boolean m24961a(long j) {
        return this.f11850j.m24957a() - j >= 32;
    }

    /* renamed from: c */
    private long m24959c() {
        return this.f11848h.mo25007b() - this.f11848h.mo25012a();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m24960b()) {
            this.f11852l.postDelayed(this, m24958d());
        }
    }

    /* renamed from: d */
    private long m24958d() {
        long j = this.f11853m;
        this.f11853m = Math.min(4 * j, f11845e);
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapPreFillRunner.java */
    /* renamed from: com.bumptech.glide.load.engine.d.a$b */
    /* loaded from: classes.dex */
    public static final class C1884b implements Key {
        C1884b() {
        }

        @Override // com.bumptech.glide.load.Key
        public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BitmapPreFillRunner.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.d.a$a */
    /* loaded from: classes.dex */
    public static class C1883a {
        C1883a() {
        }

        /* renamed from: a */
        long m24957a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }
}
