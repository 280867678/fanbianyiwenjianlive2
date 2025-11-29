package com.bumptech.glide.load.p279o.p280a0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.o.a0.k */
/* loaded from: classes.dex */
public class C3641k implements AbstractC3632e {

    /* renamed from: a */
    private static final Bitmap.Config f14303a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    private final AbstractC3644l f14304b;

    /* renamed from: c */
    private final Set<Bitmap.Config> f14305c;

    /* renamed from: d */
    private final long f14306d;

    /* renamed from: e */
    private final AbstractC3642a f14307e;

    /* renamed from: f */
    private long f14308f;

    /* renamed from: g */
    private long f14309g;

    /* renamed from: h */
    private int f14310h;

    /* renamed from: i */
    private int f14311i;

    /* renamed from: j */
    private int f14312j;

    /* renamed from: k */
    private int f14313k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3642a {
        /* renamed from: a */
        void mo14766a(Bitmap bitmap);

        /* renamed from: b */
        void mo14765b(Bitmap bitmap);
    }

    /* renamed from: com.bumptech.glide.load.o.a0.k$b */
    /* loaded from: classes.dex */
    private static final class C3643b implements AbstractC3642a {
        C3643b() {
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.C3641k.AbstractC3642a
        /* renamed from: a */
        public void mo14766a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.C3641k.AbstractC3642a
        /* renamed from: b */
        public void mo14765b(Bitmap bitmap) {
        }
    }

    public C3641k(long j) {
        this(j, m14772l(), m14773k());
    }

    C3641k(long j, AbstractC3644l abstractC3644l, Set<Bitmap.Config> set) {
        this.f14306d = j;
        this.f14308f = j;
        this.f14304b = abstractC3644l;
        this.f14305c = set;
        this.f14307e = new C3643b();
    }

    @TargetApi(26)
    /* renamed from: f */
    private static void m14778f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: g */
    private static Bitmap m14777g(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f14303a;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: h */
    private void m14776h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m14775i();
        }
    }

    /* renamed from: i */
    private void m14775i() {
        Log.v("LruBitmapPool", "Hits=" + this.f14310h + ", misses=" + this.f14311i + ", puts=" + this.f14312j + ", evictions=" + this.f14313k + ", currentSize=" + this.f14309g + ", maxSize=" + this.f14308f + "\nStrategy=" + this.f14304b);
    }

    /* renamed from: j */
    private void m14774j() {
        m14767q(this.f14308f);
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m14773k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            hashSet.add(null);
        }
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: l */
    private static AbstractC3644l m14772l() {
        return Build.VERSION.SDK_INT >= 19 ? new C3646n() : new C3628c();
    }

    /* renamed from: m */
    private synchronized Bitmap m14771m(int i, int i2, Bitmap.Config config) {
        Bitmap mo14761d;
        m14778f(config);
        mo14761d = this.f14304b.mo14761d(i, i2, config != null ? config : f14303a);
        if (mo14761d == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f14304b.mo14763b(i, i2, config));
            }
            this.f14311i++;
        } else {
            this.f14310h++;
            this.f14309g -= this.f14304b.mo14760e(mo14761d);
            this.f14307e.mo14766a(mo14761d);
            m14768p(mo14761d);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f14304b.mo14763b(i, i2, config));
        }
        m14776h();
        return mo14761d;
    }

    @TargetApi(19)
    /* renamed from: o */
    private static void m14769o(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    /* renamed from: p */
    private static void m14768p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m14769o(bitmap);
    }

    /* renamed from: q */
    private synchronized void m14767q(long j) {
        while (this.f14309g > j) {
            Bitmap mo14764a = this.f14304b.mo14764a();
            if (mo14764a == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m14775i();
                }
                this.f14309g = 0L;
                return;
            }
            this.f14307e.mo14766a(mo14764a);
            this.f14309g -= this.f14304b.mo14760e(mo14764a);
            this.f14313k++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f14304b.mo14759f(mo14764a));
            }
            m14776h();
            mo14764a.recycle();
        }
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo14782a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo14781b();
        } else if (i < 20 && i != 15) {
        } else {
            m14767q(m14770n() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
    /* renamed from: b */
    public void mo14781b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m14767q(0L);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
    /* renamed from: c */
    public synchronized void mo14369c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f14304b.mo14760e(bitmap) <= this.f14308f && this.f14305c.contains(bitmap.getConfig())) {
                int mo14760e = this.f14304b.mo14760e(bitmap);
                this.f14304b.mo14762c(bitmap);
                this.f14307e.mo14765b(bitmap);
                this.f14312j++;
                this.f14309g += mo14760e;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f14304b.mo14759f(bitmap));
                }
                m14776h();
                m14774j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f14304b.mo14759f(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f14305c.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
    /* renamed from: d */
    public Bitmap mo14780d(int i, int i2, Bitmap.Config config) {
        Bitmap m14771m = m14771m(i, i2, config);
        if (m14771m != null) {
            m14771m.eraseColor(0);
            return m14771m;
        }
        return m14777g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
    /* renamed from: e */
    public Bitmap mo14779e(int i, int i2, Bitmap.Config config) {
        Bitmap m14771m = m14771m(i, i2, config);
        return m14771m == null ? m14777g(i, i2, config) : m14771m;
    }

    /* renamed from: n */
    public long m14770n() {
        return this.f14308f;
    }
}
