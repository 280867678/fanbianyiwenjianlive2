package com.bumptech.glide.load.engine.z;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes.dex */
public class k implements e {
    private static final String k = "LruBitmapPool";
    private static final Bitmap.Config l = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    private final l f3887a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Bitmap.Config> f3888b;

    /* renamed from: c  reason: collision with root package name */
    private final long f3889c;

    /* renamed from: d  reason: collision with root package name */
    private final a f3890d;
    private long e;
    private long f;
    private int g;
    private int h;
    private int i;
    private int j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    private static final class b implements a {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.z.k.a
        public void a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.z.k.a
        public void b(Bitmap bitmap) {
        }
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    private static class c implements a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Bitmap> f3891a = Collections.synchronizedSet(new HashSet());

        private c() {
        }

        @Override // com.bumptech.glide.load.engine.z.k.a
        public void a(Bitmap bitmap) {
            if (this.f3891a.contains(bitmap)) {
                this.f3891a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }

        @Override // com.bumptech.glide.load.engine.z.k.a
        public void b(Bitmap bitmap) {
            if (!this.f3891a.contains(bitmap)) {
                this.f3891a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }
    }

    k(long j, l lVar, Set<Bitmap.Config> set) {
        this.f3889c = j;
        this.e = j;
        this.f3887a = lVar;
        this.f3888b = set;
        this.f3890d = new b();
    }

    private void g() {
        if (Log.isLoggable(k, 2)) {
            h();
        }
    }

    private void h() {
        Log.v(k, "Hits=" + this.g + ", misses=" + this.h + ", puts=" + this.i + ", evictions=" + this.j + ", currentSize=" + this.f + ", maxSize=" + this.e + "\nStrategy=" + this.f3887a);
    }

    private void i() {
        a(this.e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> j() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        if (Build.VERSION.SDK_INT >= 19) {
            hashSet.add(null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static l k() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new o();
        }
        return new com.bumptech.glide.load.engine.z.c();
    }

    @Override // com.bumptech.glide.load.engine.z.e
    public synchronized void a(float f) {
        this.e = Math.round(((float) this.f3889c) * f);
        i();
    }

    public long b() {
        return this.j;
    }

    @Override // com.bumptech.glide.load.engine.z.e
    public long c() {
        return this.e;
    }

    public long d() {
        return this.f;
    }

    public long e() {
        return this.g;
    }

    public long f() {
        return this.h;
    }

    @NonNull
    private static Bitmap c(int i, int i2, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = l;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Nullable
    private synchronized Bitmap d(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap a2;
        a(config);
        a2 = this.f3887a.a(i, i2, config != null ? config : l);
        if (a2 == null) {
            if (Log.isLoggable(k, 3)) {
                Log.d(k, "Missing bitmap=" + this.f3887a.b(i, i2, config));
            }
            this.h++;
        } else {
            this.g++;
            this.f -= this.f3887a.b(a2);
            this.f3890d.a(a2);
            c(a2);
        }
        if (Log.isLoggable(k, 2)) {
            Log.v(k, "Get bitmap=" + this.f3887a.b(i, i2, config));
        }
        g();
        return a2;
    }

    @Override // com.bumptech.glide.load.engine.z.e
    @NonNull
    public Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap d2 = d(i, i2, config);
        return d2 == null ? c(i, i2, config) : d2;
    }

    private static void c(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        b(bitmap);
    }

    @TargetApi(19)
    private static void b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    @Override // com.bumptech.glide.load.engine.z.e
    public synchronized void a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f3887a.b(bitmap) <= this.e && this.f3888b.contains(bitmap.getConfig())) {
                    int b2 = this.f3887a.b(bitmap);
                    this.f3887a.a(bitmap);
                    this.f3890d.b(bitmap);
                    this.i++;
                    this.f += b2;
                    if (Log.isLoggable(k, 2)) {
                        Log.v(k, "Put bitmap in pool=" + this.f3887a.c(bitmap));
                    }
                    g();
                    i();
                    return;
                }
                if (Log.isLoggable(k, 2)) {
                    Log.v(k, "Reject bitmap from pool, bitmap: " + this.f3887a.c(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f3888b.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public k(long j) {
        this(j, k(), j());
    }

    public k(long j, Set<Bitmap.Config> set) {
        this(j, k(), set);
    }

    @Override // com.bumptech.glide.load.engine.z.e
    @NonNull
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        Bitmap d2 = d(i, i2, config);
        if (d2 == null) {
            return c(i, i2, config);
        }
        d2.eraseColor(0);
        return d2;
    }

    @TargetApi(26)
    private static void a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @Override // com.bumptech.glide.load.engine.z.e
    public void a() {
        if (Log.isLoggable(k, 3)) {
            Log.d(k, "clearMemory");
        }
        a(0L);
    }

    @Override // com.bumptech.glide.load.engine.z.e
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (Log.isLoggable(k, 3)) {
            Log.d(k, "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            a();
        } else if (i >= 20 || i == 15) {
            a(c() / 2);
        }
    }

    private synchronized void a(long j) {
        while (this.f > j) {
            Bitmap a2 = this.f3887a.a();
            if (a2 == null) {
                if (Log.isLoggable(k, 5)) {
                    Log.w(k, "Size mismatch, resetting");
                    h();
                }
                this.f = 0L;
                return;
            }
            this.f3890d.a(a2);
            this.f -= this.f3887a.b(a2);
            this.j++;
            if (Log.isLoggable(k, 3)) {
                Log.d(k, "Evicting bitmap=" + this.f3887a.c(a2));
            }
            g();
            a2.recycle();
        }
    }
}
