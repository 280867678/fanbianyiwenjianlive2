package com.bumptech.glide.load.p245b.p246a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.a.k */
/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: a */
    private static final Bitmap.Config f13796a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    private final LruPoolStrategy f13797b;

    /* renamed from: c */
    private final Set<Bitmap.Config> f13798c;

    /* renamed from: d */
    private final long f13799d;

    /* renamed from: e */
    private final AbstractC2756a f13800e;

    /* renamed from: f */
    private long f13801f;

    /* renamed from: g */
    private long f13802g;

    /* renamed from: h */
    private int f13803h;

    /* renamed from: i */
    private int f13804i;

    /* renamed from: j */
    private int f13805j;

    /* renamed from: k */
    private int f13806k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.b.a.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2756a {
        /* renamed from: a */
        void mo11005a(Bitmap bitmap);

        /* renamed from: b */
        void mo11004b(Bitmap bitmap);
    }

    LruBitmapPool(long j, LruPoolStrategy lVar, Set<Bitmap.Config> set) {
        this.f13799d = j;
        this.f13801f = j;
        this.f13797b = lVar;
        this.f13798c = set;
        this.f13800e = new C2757b();
    }

    public LruBitmapPool(long j) {
        this(j, m11007f(), m11006g());
    }

    /* renamed from: b */
    public long m11016b() {
        return this.f13801f;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public synchronized void mo10640a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f13797b.mo10993c(bitmap) <= this.f13801f && this.f13798c.contains(bitmap.getConfig())) {
                    int c = this.f13797b.mo10993c(bitmap);
                    this.f13797b.mo10999a(bitmap);
                    this.f13800e.mo11005a(bitmap);
                    this.f13805j++;
                    this.f13802g += c;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f13797b.mo10994b(bitmap));
                    }
                    m11010d();
                    m11013c();
                    return;
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f13797b.mo10994b(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f13798c.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    private void m11013c() {
        m11018a(this.f13801f);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public Bitmap mo11019a(int i, int i2, Bitmap.Config config) {
        Bitmap d = m11009d(i, i2, config);
        if (d == null) {
            return m11012c(i, i2, config);
        }
        d.eraseColor(0);
        return d;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: b */
    public Bitmap mo11015b(int i, int i2, Bitmap.Config config) {
        Bitmap d = m11009d(i, i2, config);
        return d == null ? m11012c(i, i2, config) : d;
    }

    /* renamed from: c */
    private static Bitmap m11012c(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f13796a;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m11017a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: d */
    private synchronized Bitmap m11009d(int i, int i2, Bitmap.Config config) {
        Bitmap a;
        m11017a(config);
        a = this.f13797b.mo11002a(i, i2, config != null ? config : f13796a);
        if (a == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f13797b.mo10997b(i, i2, config));
            }
            this.f13804i++;
        } else {
            this.f13803h++;
            this.f13802g -= this.f13797b.mo10993c(a);
            this.f13800e.mo11004b(a);
            m11014b(a);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f13797b.mo10997b(i, i2, config));
        }
        m11010d();
        return a;
    }

    /* renamed from: b */
    private static void m11014b(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m11011c(bitmap);
    }

    @TargetApi(19)
    /* renamed from: c */
    private static void m11011c(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public void mo11021a() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m11018a(0L);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo11020a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40) {
            mo11021a();
        } else if (i >= 20 || i == 15) {
            m11018a(m11016b() / 2);
        }
    }

    /* renamed from: a */
    private synchronized void m11018a(long j) {
        while (this.f13802g > j) {
            Bitmap a = this.f13797b.mo11003a();
            if (a == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m11008e();
                }
                this.f13802g = 0L;
                return;
            }
            this.f13800e.mo11004b(a);
            this.f13802g -= this.f13797b.mo10993c(a);
            this.f13806k++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f13797b.mo10994b(a));
            }
            m11010d();
            a.recycle();
        }
    }

    /* renamed from: d */
    private void m11010d() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m11008e();
        }
    }

    /* renamed from: e */
    private void m11008e() {
        Log.v("LruBitmapPool", "Hits=" + this.f13803h + ", misses=" + this.f13804i + ", puts=" + this.f13805j + ", evictions=" + this.f13806k + ", currentSize=" + this.f13802g + ", maxSize=" + this.f13801f + "\nStrategy=" + this.f13797b);
    }

    /* renamed from: f */
    private static LruPoolStrategy m11007f() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SizeConfigStrategy();
        }
        return new AttributeStrategy();
    }

    @TargetApi(26)
    /* renamed from: g */
    private static Set<Bitmap.Config> m11006g() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        if (Build.VERSION.SDK_INT >= 19) {
            hashSet.add(null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.b.a.k$b */
    /* loaded from: classes.dex */
    private static final class C2757b implements AbstractC2756a {
        @Override // com.bumptech.glide.load.p245b.p246a.LruBitmapPool.AbstractC2756a
        /* renamed from: a */
        public void mo11005a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p245b.p246a.LruBitmapPool.AbstractC2756a
        /* renamed from: b */
        public void mo11004b(Bitmap bitmap) {
        }

        C2757b() {
        }
    }
}
