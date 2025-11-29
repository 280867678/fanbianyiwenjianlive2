package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class BitmapPreFillRunner implements Runnable {

    /* renamed from: a */
    public static final Clock f11793a = new Clock();

    /* renamed from: b */
    public static final long f11794b = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: c */
    public final BitmapPool f11795c;

    /* renamed from: d */
    public final MemoryCache f11796d;

    /* renamed from: e */
    public final PreFillQueue f11797e;

    /* renamed from: f */
    public final Clock f11798f;

    /* renamed from: g */
    public final Set<PreFillType> f11799g;

    /* renamed from: h */
    public final Handler f11800h;

    /* renamed from: i */
    public long f11801i;

    /* renamed from: j */
    public boolean f11802j;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class Clock {
        /* renamed from: a */
        public long m32696a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class UniqueKey implements Key {
        @Override // com.bumptech.glide.load.Key
        /* renamed from: a */
        public void mo32114a(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m32700a() {
        Bitmap bitmap;
        long a = this.f11798f.m32696a();
        while (!this.f11797e.m32695a() && !m32699a(a)) {
            PreFillType b = this.f11797e.m32694b();
            if (!this.f11799g.contains(b)) {
                this.f11799g.add(b);
                bitmap = this.f11795c.mo32776b(b.m32691c(), b.m32692b(), b.m32693a());
            } else {
                bitmap = Bitmap.createBitmap(b.m32691c(), b.m32692b(), b.m32693a());
            }
            int a2 = Util.m32069a(bitmap);
            if (m32698b() >= a2) {
                this.f11796d.mo32729a(new UniqueKey(), BitmapResource.m32576a(bitmap, this.f11795c));
            } else {
                this.f11795c.mo32526a(bitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                Log.d("PreFillRunner", "allocated [" + b.m32691c() + "x" + b.m32692b() + "] " + b.m32693a() + " size: " + a2);
            }
        }
        return !this.f11802j && !this.f11797e.m32695a();
    }

    /* renamed from: b */
    public final long m32698b() {
        return this.f11796d.mo32726c() - this.f11796d.mo32727b();
    }

    /* renamed from: c */
    public final long m32697c() {
        long j = this.f11801i;
        this.f11801i = Math.min(4 * j, f11794b);
        return j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m32700a()) {
            this.f11800h.postDelayed(this, m32697c());
        }
    }

    /* renamed from: a */
    public final boolean m32699a(long j) {
        return this.f11798f.m32696a() - j >= 32;
    }
}
