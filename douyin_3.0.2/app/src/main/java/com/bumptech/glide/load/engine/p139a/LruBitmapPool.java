package com.bumptech.glide.load.engine.p139a;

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

/* renamed from: com.bumptech.glide.load.engine.a.k */
/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: a */
    private static final String f11711a = "LruBitmapPool";

    /* renamed from: b */
    private static final Bitmap.Config f11712b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private final LruPoolStrategy f11713c;

    /* renamed from: d */
    private final Set<Bitmap.Config> f11714d;

    /* renamed from: e */
    private final long f11715e;

    /* renamed from: f */
    private final AbstractC1848a f11716f;

    /* renamed from: g */
    private long f11717g;

    /* renamed from: h */
    private long f11718h;

    /* renamed from: i */
    private int f11719i;

    /* renamed from: j */
    private int f11720j;

    /* renamed from: k */
    private int f11721k;

    /* renamed from: l */
    private int f11722l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC1848a {
        /* renamed from: a */
        void mo25053a(Bitmap bitmap);

        /* renamed from: b */
        void mo25052b(Bitmap bitmap);
    }

    LruBitmapPool(long j, LruPoolStrategy lVar, Set<Bitmap.Config> set) {
        this.f11715e = j;
        this.f11717g = j;
        this.f11713c = lVar;
        this.f11714d = set;
        this.f11716f = new C1849b();
    }

    public LruBitmapPool(long j) {
        this(j, m25055j(), m25054k());
    }

    public LruBitmapPool(long j, Set<Bitmap.Config> set) {
        this(j, m25055j(), set);
    }

    /* renamed from: c */
    public long m25065c() {
        return this.f11719i;
    }

    /* renamed from: d */
    public long m25062d() {
        return this.f11720j;
    }

    /* renamed from: e */
    public long m25060e() {
        return this.f11722l;
    }

    /* renamed from: f */
    public long m25059f() {
        return this.f11718h;
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public long mo25074a() {
        return this.f11717g;
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public synchronized void mo25073a(float f) {
        this.f11717g = Math.round(((float) this.f11715e) * f);
        m25058g();
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public synchronized void mo24640a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f11713c.mo25036c(bitmap) <= this.f11717g && this.f11714d.contains(bitmap.getConfig())) {
                    int c = this.f11713c.mo25036c(bitmap);
                    this.f11713c.mo25040a(bitmap);
                    this.f11716f.mo25053a(bitmap);
                    this.f11721k++;
                    this.f11718h += c;
                    if (Log.isLoggable(f11711a, 2)) {
                        Log.v(f11711a, "Put bitmap in pool=" + this.f11713c.mo25037b(bitmap));
                    }
                    m25057h();
                    m25058g();
                    return;
                }
                if (Log.isLoggable(f11711a, 2)) {
                    Log.v(f11711a, "Reject bitmap from pool, bitmap: " + this.f11713c.mo25037b(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f11714d.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: g */
    private void m25058g() {
        m25070a(this.f11717g);
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    @NonNull
    /* renamed from: a */
    public Bitmap mo25071a(int i, int i2, Bitmap.Config config) {
        Bitmap d = m25061d(i, i2, config);
        if (d == null) {
            return m25064c(i, i2, config);
        }
        d.eraseColor(0);
        return d;
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    @NonNull
    /* renamed from: b */
    public Bitmap mo25067b(int i, int i2, Bitmap.Config config) {
        Bitmap d = m25061d(i, i2, config);
        return d == null ? m25064c(i, i2, config) : d;
    }

    @NonNull
    /* renamed from: c */
    private static Bitmap m25064c(int i, int i2, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f11712b;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m25069a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @Nullable
    /* renamed from: d */
    private synchronized Bitmap m25061d(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap a;
        m25069a(config);
        a = this.f11713c.mo25041a(i, i2, config != null ? config : f11712b);
        if (a == null) {
            if (Log.isLoggable(f11711a, 3)) {
                Log.d(f11711a, "Missing bitmap=" + this.f11713c.mo25038b(i, i2, config));
            }
            this.f11720j++;
        } else {
            this.f11719i++;
            this.f11718h -= this.f11713c.mo25036c(a);
            this.f11716f.mo25052b(a);
            m25066b(a);
        }
        if (Log.isLoggable(f11711a, 2)) {
            Log.v(f11711a, "Get bitmap=" + this.f11713c.mo25038b(i, i2, config));
        }
        m25057h();
        return a;
    }

    /* renamed from: b */
    private static void m25066b(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m25063c(bitmap);
    }

    @TargetApi(19)
    /* renamed from: c */
    private static void m25063c(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: b */
    public void mo25068b() {
        if (Log.isLoggable(f11711a, 3)) {
            Log.d(f11711a, "clearMemory");
        }
        m25070a(0L);
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo25072a(int i) {
        if (Log.isLoggable(f11711a, 3)) {
            Log.d(f11711a, "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo25068b();
        } else if (i >= 20 || i == 15) {
            m25070a(mo25074a() / 2);
        }
    }

    /* renamed from: a */
    private synchronized void m25070a(long j) {
        while (this.f11718h > j) {
            Bitmap a = this.f11713c.mo25043a();
            if (a == null) {
                if (Log.isLoggable(f11711a, 5)) {
                    Log.w(f11711a, "Size mismatch, resetting");
                    m25056i();
                }
                this.f11718h = 0L;
                return;
            }
            this.f11716f.mo25052b(a);
            this.f11718h -= this.f11713c.mo25036c(a);
            this.f11722l++;
            if (Log.isLoggable(f11711a, 3)) {
                Log.d(f11711a, "Evicting bitmap=" + this.f11713c.mo25037b(a));
            }
            m25057h();
            a.recycle();
        }
    }

    /* renamed from: h */
    private void m25057h() {
        if (Log.isLoggable(f11711a, 2)) {
            m25056i();
        }
    }

    /* renamed from: i */
    private void m25056i() {
        Log.v(f11711a, "Hits=" + this.f11719i + ", misses=" + this.f11720j + ", puts=" + this.f11721k + ", evictions=" + this.f11722l + ", currentSize=" + this.f11718h + ", maxSize=" + this.f11717g + "\nStrategy=" + this.f11713c);
    }

    /* renamed from: j */
    private static LruPoolStrategy m25055j() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SizeConfigStrategy();
        }
        return new AttributeStrategy();
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m25054k() {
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
    /* renamed from: com.bumptech.glide.load.engine.a.k$c */
    /* loaded from: classes.dex */
    private static class C1850c implements AbstractC1848a {

        /* renamed from: a */
        private final Set<Bitmap> f11723a = Collections.synchronizedSet(new HashSet());

        private C1850c() {
        }

        @Override // com.bumptech.glide.load.engine.p139a.LruBitmapPool.AbstractC1848a
        /* renamed from: a */
        public void mo25053a(Bitmap bitmap) {
            if (!this.f11723a.contains(bitmap)) {
                this.f11723a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.p139a.LruBitmapPool.AbstractC1848a
        /* renamed from: b */
        public void mo25052b(Bitmap bitmap) {
            if (this.f11723a.contains(bitmap)) {
                this.f11723a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }
    }

    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.k$b */
    /* loaded from: classes.dex */
    private static final class C1849b implements AbstractC1848a {
        @Override // com.bumptech.glide.load.engine.p139a.LruBitmapPool.AbstractC1848a
        /* renamed from: a */
        public void mo25053a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.p139a.LruBitmapPool.AbstractC1848a
        /* renamed from: b */
        public void mo25052b(Bitmap bitmap) {
        }

        C1849b() {
        }
    }
}
