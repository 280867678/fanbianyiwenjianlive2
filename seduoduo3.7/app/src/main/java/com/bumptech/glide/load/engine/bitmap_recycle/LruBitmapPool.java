package com.bumptech.glide.load.engine.bitmap_recycle;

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

/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: a */
    public static final Bitmap.Config f11705a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    public final LruPoolStrategy f11706b;

    /* renamed from: c */
    public final Set<Bitmap.Config> f11707c;

    /* renamed from: d */
    public final long f11708d;

    /* renamed from: e */
    public final BitmapTracker f11709e;

    /* renamed from: f */
    public long f11710f;

    /* renamed from: g */
    public long f11711g;

    /* renamed from: h */
    public int f11712h;

    /* renamed from: i */
    public int f11713i;

    /* renamed from: j */
    public int f11714j;

    /* renamed from: k */
    public int f11715k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface BitmapTracker {
        /* renamed from: a */
        void mo32766a(Bitmap bitmap);

        /* renamed from: b */
        void mo32765b(Bitmap bitmap);
    }

    /* loaded from: classes.dex */
    private static final class NullBitmapTracker implements BitmapTracker {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        /* renamed from: a */
        public void mo32766a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        /* renamed from: b */
        public void mo32765b(Bitmap bitmap) {
        }
    }

    /* loaded from: classes.dex */
    private static class ThrowingBitmapTracker implements BitmapTracker {

        /* renamed from: a */
        public final Set<Bitmap> f11716a = Collections.synchronizedSet(new HashSet());

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        /* renamed from: a */
        public void mo32766a(Bitmap bitmap) {
            if (this.f11716a.contains(bitmap)) {
                this.f11716a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        /* renamed from: b */
        public void mo32765b(Bitmap bitmap) {
            if (!this.f11716a.contains(bitmap)) {
                this.f11716a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }
    }

    public LruBitmapPool(long j, LruPoolStrategy lruPoolStrategy, Set<Bitmap.Config> set) {
        this.f11708d = j;
        this.f11710f = j;
        this.f11706b = lruPoolStrategy;
        this.f11707c = set;
        this.f11709e = new NullBitmapTracker();
    }

    @NonNull
    /* renamed from: c */
    public static Bitmap m32773c(int i, int i2, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f11705a;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @TargetApi(26)
    /* renamed from: e */
    public static Set<Bitmap.Config> m32769e() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        if (Build.VERSION.SDK_INT >= 19) {
            hashSet.add(null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: f */
    public static LruPoolStrategy m32768f() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SizeConfigStrategy();
        }
        return new AttributeStrategy();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    /* renamed from: a */
    public synchronized void mo32526a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f11706b.mo32751c(bitmap) <= this.f11710f && this.f11707c.contains(bitmap.getConfig())) {
                    int c = this.f11706b.mo32751c(bitmap);
                    this.f11706b.mo32755a(bitmap);
                    this.f11709e.mo32765b(bitmap);
                    this.f11714j++;
                    this.f11711g += c;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f11706b.mo32752b(bitmap));
                    }
                    m32777b();
                    m32771d();
                    return;
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f11706b.mo32752b(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f11707c.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    @NonNull
    /* renamed from: b */
    public Bitmap mo32776b(int i, int i2, Bitmap.Config config) {
        Bitmap d = m32770d(i, i2, config);
        return d == null ? m32773c(i, i2, config) : d;
    }

    /* renamed from: d */
    public final void m32771d() {
        m32779a(this.f11710f);
    }

    /* renamed from: g */
    public long m32767g() {
        return this.f11710f;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo32781a();
        } else if (i >= 20 || i == 15) {
            m32779a(m32767g() / 2);
        }
    }

    /* renamed from: c */
    public static void m32772c(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m32775b(bitmap);
    }

    @Nullable
    /* renamed from: d */
    public final synchronized Bitmap m32770d(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap a;
        m32778a(config);
        a = this.f11706b.mo32756a(i, i2, config != null ? config : f11705a);
        if (a == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f11706b.mo32753b(i, i2, config));
            }
            this.f11713i++;
        } else {
            this.f11712h++;
            this.f11711g -= this.f11706b.mo32751c(a);
            this.f11709e.mo32766a(a);
            m32772c(a);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f11706b.mo32753b(i, i2, config));
        }
        m32777b();
        return a;
    }

    @TargetApi(19)
    /* renamed from: b */
    public static void m32775b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    /* renamed from: c */
    public final void m32774c() {
        Log.v("LruBitmapPool", "Hits=" + this.f11712h + ", misses=" + this.f11713i + ", puts=" + this.f11714j + ", evictions=" + this.f11715k + ", currentSize=" + this.f11711g + ", maxSize=" + this.f11710f + "\nStrategy=" + this.f11706b);
    }

    /* renamed from: b */
    public final void m32777b() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m32774c();
        }
    }

    public LruBitmapPool(long j) {
        this(j, m32768f(), m32769e());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    @NonNull
    /* renamed from: a */
    public Bitmap mo32780a(int i, int i2, Bitmap.Config config) {
        Bitmap d = m32770d(i, i2, config);
        if (d == null) {
            return m32773c(i, i2, config);
        }
        d.eraseColor(0);
        return d;
    }

    @TargetApi(26)
    /* renamed from: a */
    public static void m32778a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    /* renamed from: a */
    public void mo32781a() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m32779a(0L);
    }

    /* renamed from: a */
    public final synchronized void m32779a(long j) {
        while (this.f11711g > j) {
            Bitmap removeLast = this.f11706b.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m32774c();
                }
                this.f11711g = 0L;
                return;
            }
            this.f11709e.mo32766a(removeLast);
            this.f11711g -= this.f11706b.mo32751c(removeLast);
            this.f11715k++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f11706b.mo32752b(removeLast));
            }
            m32777b();
            removeLast.recycle();
        }
    }
}
