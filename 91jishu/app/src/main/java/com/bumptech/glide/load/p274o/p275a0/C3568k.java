package com.bumptech.glide.load.p274o.p275a0;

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
public class C3568k implements AbstractC3559e {

    /* renamed from: a */
    private static final Bitmap.Config f14130a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    private final AbstractC3571l f14131b;

    /* renamed from: c */
    private final Set<Bitmap.Config> f14132c;

    /* renamed from: d */
    private final long f14133d;

    /* renamed from: e */
    private final AbstractC3569a f14134e;

    /* renamed from: f */
    private long f14135f;

    /* renamed from: g */
    private long f14136g;

    /* renamed from: h */
    private int f14137h;

    /* renamed from: i */
    private int f14138i;

    /* renamed from: j */
    private int f14139j;

    /* renamed from: k */
    private int f14140k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3569a {
        /* renamed from: a */
        void mo13855a(Bitmap bitmap);

        /* renamed from: b */
        void mo13854b(Bitmap bitmap);
    }

    /* renamed from: com.bumptech.glide.load.o.a0.k$b */
    /* loaded from: classes.dex */
    private static final class C3570b implements AbstractC3569a {
        C3570b() {
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.C3568k.AbstractC3569a
        /* renamed from: a */
        public void mo13855a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.C3568k.AbstractC3569a
        /* renamed from: b */
        public void mo13854b(Bitmap bitmap) {
        }
    }

    public C3568k(long j) {
        this(j, m13861l(), m13862k());
    }

    C3568k(long j, AbstractC3571l abstractC3571l, Set<Bitmap.Config> set) {
        this.f14133d = j;
        this.f14135f = j;
        this.f14131b = abstractC3571l;
        this.f14132c = set;
        this.f14134e = new C3570b();
    }

    @TargetApi(26)
    /* renamed from: f */
    private static void m13867f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: g */
    private static Bitmap m13866g(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f14130a;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: h */
    private void m13865h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m13864i();
        }
    }

    /* renamed from: i */
    private void m13864i() {
        Log.v("LruBitmapPool", "Hits=" + this.f14137h + ", misses=" + this.f14138i + ", puts=" + this.f14139j + ", evictions=" + this.f14140k + ", currentSize=" + this.f14136g + ", maxSize=" + this.f14135f + "\nStrategy=" + this.f14131b);
    }

    /* renamed from: j */
    private void m13863j() {
        m13856q(this.f14135f);
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m13862k() {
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
    private static AbstractC3571l m13861l() {
        return Build.VERSION.SDK_INT >= 19 ? new C3573n() : new C3555c();
    }

    /* renamed from: m */
    private synchronized Bitmap m13860m(int i, int i2, Bitmap.Config config) {
        Bitmap mo13850d;
        m13867f(config);
        mo13850d = this.f14131b.mo13850d(i, i2, config != null ? config : f14130a);
        if (mo13850d == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f14131b.mo13852b(i, i2, config));
            }
            this.f14138i++;
        } else {
            this.f14137h++;
            this.f14136g -= this.f14131b.mo13849e(mo13850d);
            this.f14134e.mo13855a(mo13850d);
            m13857p(mo13850d);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f14131b.mo13852b(i, i2, config));
        }
        m13865h();
        return mo13850d;
    }

    @TargetApi(19)
    /* renamed from: o */
    private static void m13858o(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    /* renamed from: p */
    private static void m13857p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m13858o(bitmap);
    }

    /* renamed from: q */
    private synchronized void m13856q(long j) {
        while (this.f14136g > j) {
            Bitmap mo13853a = this.f14131b.mo13853a();
            if (mo13853a == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m13864i();
                }
                this.f14136g = 0L;
                return;
            }
            this.f14134e.mo13855a(mo13853a);
            this.f14136g -= this.f14131b.mo13849e(mo13853a);
            this.f14140k++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f14131b.mo13848f(mo13853a));
            }
            m13865h();
            mo13853a.recycle();
        }
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13871a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo13870b();
        } else if (i < 20 && i != 15) {
        } else {
            m13856q(m13859n() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: b */
    public void mo13870b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m13856q(0L);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: c */
    public synchronized void mo13458c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f14131b.mo13849e(bitmap) <= this.f14135f && this.f14132c.contains(bitmap.getConfig())) {
                int mo13849e = this.f14131b.mo13849e(bitmap);
                this.f14131b.mo13851c(bitmap);
                this.f14134e.mo13854b(bitmap);
                this.f14139j++;
                this.f14136g += mo13849e;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f14131b.mo13848f(bitmap));
                }
                m13865h();
                m13863j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f14131b.mo13848f(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f14132c.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: d */
    public Bitmap mo13869d(int i, int i2, Bitmap.Config config) {
        Bitmap m13860m = m13860m(i, i2, config);
        if (m13860m != null) {
            m13860m.eraseColor(0);
            return m13860m;
        }
        return m13866g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: e */
    public Bitmap mo13868e(int i, int i2, Bitmap.Config config) {
        Bitmap m13860m = m13860m(i, i2, config);
        return m13860m == null ? m13866g(i, i2, config) : m13860m;
    }

    /* renamed from: n */
    public long m13859n() {
        return this.f14135f;
    }
}
