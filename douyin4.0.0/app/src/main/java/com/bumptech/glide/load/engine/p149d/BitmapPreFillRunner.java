package com.bumptech.glide.load.engine.p149d;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.C2281l;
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
    static final String f13585a = "PreFillRunner";

    /* renamed from: b */
    static final long f13586b = 32;

    /* renamed from: c */
    static final long f13587c = 40;

    /* renamed from: d */
    static final int f13588d = 4;

    /* renamed from: g */
    private final BitmapPool f13591g;

    /* renamed from: h */
    private final MemoryCache f13592h;

    /* renamed from: i */
    private final PreFillQueue f13593i;

    /* renamed from: j */
    private final C2168a f13594j;

    /* renamed from: k */
    private final Set<PreFillType> f13595k;

    /* renamed from: l */
    private final Handler f13596l;

    /* renamed from: m */
    private long f13597m;

    /* renamed from: n */
    private boolean f13598n;

    /* renamed from: f */
    private static final C2168a f13590f = new C2168a();

    /* renamed from: e */
    static final long f13589e = TimeUnit.SECONDS.toMillis(1);

    public BitmapPreFillRunner(BitmapPool eVar, MemoryCache jVar, PreFillQueue cVar) {
        this(eVar, jVar, cVar, f13590f, new Handler(Looper.getMainLooper()));
    }

    @VisibleForTesting
    BitmapPreFillRunner(BitmapPool eVar, MemoryCache jVar, PreFillQueue cVar, C2168a aVar, Handler handler) {
        this.f13595k = new HashSet();
        this.f13597m = f13587c;
        this.f13591g = eVar;
        this.f13592h = jVar;
        this.f13593i = cVar;
        this.f13594j = aVar;
        this.f13596l = handler;
    }

    /* renamed from: a */
    public void m28095a() {
        this.f13598n = true;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m28093b() {
        Bitmap bitmap;
        long a = this.f13594j.m28090a();
        while (!this.f13593i.m28084c() && !m28094a(a)) {
            PreFillType a2 = this.f13593i.m28086a();
            if (!this.f13595k.contains(a2)) {
                this.f13595k.add(a2);
                bitmap = this.f13591g.mo28200b(a2.m28083a(), a2.m28082b(), a2.m28081c());
            } else {
                bitmap = Bitmap.createBitmap(a2.m28083a(), a2.m28082b(), a2.m28081c());
            }
            int b = C2281l.m27299b(bitmap);
            if (m28092c() >= b) {
                this.f13592h.mo28139b(new C2169b(), BitmapResource.m27820a(bitmap, this.f13591g));
            } else {
                this.f13591g.mo27773a(bitmap);
            }
            if (Log.isLoggable(f13585a, 3)) {
                Log.d(f13585a, "allocated [" + a2.m28083a() + "x" + a2.m28082b() + "] " + a2.m28081c() + " size: " + b);
            }
        }
        return !this.f13598n && !this.f13593i.m28084c();
    }

    /* renamed from: a */
    private boolean m28094a(long j) {
        return this.f13594j.m28090a() - j >= 32;
    }

    /* renamed from: c */
    private long m28092c() {
        return this.f13592h.mo28140b() - this.f13592h.mo28145a();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m28093b()) {
            this.f13596l.postDelayed(this, m28091d());
        }
    }

    /* renamed from: d */
    private long m28091d() {
        long j = this.f13597m;
        this.f13597m = Math.min(4 * j, f13589e);
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapPreFillRunner.java */
    /* renamed from: com.bumptech.glide.load.engine.d.a$b */
    /* loaded from: classes.dex */
    public static final class C2169b implements AbstractC2119c {
        C2169b() {
        }

        @Override // com.bumptech.glide.load.AbstractC2119c
        public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BitmapPreFillRunner.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.d.a$a */
    /* loaded from: classes.dex */
    public static class C2168a {
        C2168a() {
        }

        /* renamed from: a */
        long m28090a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }
}
