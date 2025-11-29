package com.bumptech.glide.load.p275o.p276a0;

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
public class C3550k implements AbstractC3541e {

    /* renamed from: a */
    private static final Bitmap.Config f14124a = Bitmap.Config.ARGB_8888;

    /* renamed from: b */
    private final AbstractC3553l f14125b;

    /* renamed from: c */
    private final Set<Bitmap.Config> f14126c;

    /* renamed from: d */
    private final long f14127d;

    /* renamed from: e */
    private final AbstractC3551a f14128e;

    /* renamed from: f */
    private long f14129f;

    /* renamed from: g */
    private long f14130g;

    /* renamed from: h */
    private int f14131h;

    /* renamed from: i */
    private int f14132i;

    /* renamed from: j */
    private int f14133j;

    /* renamed from: k */
    private int f14134k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3551a {
        /* renamed from: a */
        void mo13067a(Bitmap bitmap);

        /* renamed from: b */
        void mo13068b(Bitmap bitmap);
    }

    /* renamed from: com.bumptech.glide.load.o.a0.k$b */
    /* loaded from: classes.dex */
    private static final class C3552b implements AbstractC3551a {
        C3552b() {
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.C3550k.AbstractC3551a
        /* renamed from: a */
        public void mo13067a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.C3550k.AbstractC3551a
        /* renamed from: b */
        public void mo13068b(Bitmap bitmap) {
        }
    }

    public C3550k(long j) {
        this(j, m16126l(), m16125k());
    }

    C3550k(long j, AbstractC3553l abstractC3553l, Set<Bitmap.Config> set) {
        this.f14127d = j;
        this.f14129f = j;
        this.f14125b = abstractC3553l;
        this.f14126c = set;
        this.f14128e = new C3552b();
    }

    @TargetApi(26)
    /* renamed from: f */
    private static void m16120f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: g */
    private static Bitmap m16121g(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f14124a;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: h */
    private void m16122h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m16123i();
        }
    }

    /* renamed from: i */
    private void m16123i() {
        Log.v("LruBitmapPool", "Hits=" + this.f14131h + ", misses=" + this.f14132i + ", puts=" + this.f14133j + ", evictions=" + this.f14134k + ", currentSize=" + this.f14130g + ", maxSize=" + this.f14129f + "\nStrategy=" + this.f14125b);
    }

    /* renamed from: j */
    private void m16124j() {
        m16130q(this.f14129f);
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m16125k() {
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
    private static AbstractC3553l m16126l() {
        return Build.VERSION.SDK_INT >= 19 ? new C3555n() : new C3537c();
    }

    /* renamed from: m */
    private synchronized Bitmap m16127m(int i, int i2, Bitmap.Config config) {
        Bitmap mo13030d;
        m16120f(config);
        mo13030d = this.f14125b.mo13030d(i, i2, config != null ? config : f14124a);
        if (mo13030d == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f14125b.mo13028b(i, i2, config));
            }
            this.f14132i++;
        } else {
            this.f14131h++;
            this.f14130g -= this.f14125b.mo13031e(mo13030d);
            this.f14128e.mo13067a(mo13030d);
            m16129p(mo13030d);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f14125b.mo13028b(i, i2, config));
        }
        m16122h();
        return mo13030d;
    }

    @TargetApi(19)
    /* renamed from: o */
    private static void m16128o(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    /* renamed from: p */
    private static void m16129p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m16128o(bitmap);
    }

    /* renamed from: q */
    private synchronized void m16130q(long j) {
        while (this.f14130g > j) {
            Bitmap mo13027a = this.f14125b.mo13027a();
            if (mo13027a == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m16123i();
                }
                this.f14130g = 0L;
                return;
            }
            this.f14128e.mo13067a(mo13027a);
            this.f14130g -= this.f14125b.mo13031e(mo13027a);
            this.f14134k++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f14125b.mo13032f(mo13027a));
            }
            m16122h();
            mo13027a.recycle();
        }
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13044a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo13045b();
        } else if (i < 20 && i != 15) {
        } else {
            m16130q(mo13066n() / 2);
        }
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: b */
    public void mo13045b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m16130q(0L);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: c */
    public synchronized void mo13046c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f14125b.mo13031e(bitmap) <= this.f14129f && this.f14126c.contains(bitmap.getConfig())) {
                int mo13031e = this.f14125b.mo13031e(bitmap);
                this.f14125b.mo13029c(bitmap);
                this.f14128e.mo13068b(bitmap);
                this.f14133j++;
                this.f14130g += mo13031e;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f14125b.mo13032f(bitmap));
                }
                m16122h();
                m16124j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f14125b.mo13032f(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f14126c.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: d */
    public Bitmap mo13047d(int i, int i2, Bitmap.Config config) {
        Bitmap m16127m = m16127m(i, i2, config);
        if (m16127m != null) {
            m16127m.eraseColor(0);
            return m16127m;
        }
        return m16121g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: e */
    public Bitmap mo13048e(int i, int i2, Bitmap.Config config) {
        Bitmap m16127m = m16127m(i, i2, config);
        return m16127m == null ? m16121g(i, i2, config) : m16127m;
    }

    /* renamed from: n */
    public long mo13066n() {
        return this.f14129f;
    }
}
