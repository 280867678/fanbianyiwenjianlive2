package com.bumptech.glide.load.engine.p146a;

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
    private static final String f13455a = "LruBitmapPool";

    /* renamed from: b */
    private static final Bitmap.Config f13456b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private final LruPoolStrategy f13457c;

    /* renamed from: d */
    private final Set<Bitmap.Config> f13458d;

    /* renamed from: e */
    private final long f13459e;

    /* renamed from: f */
    private final AbstractC2133a f13460f;

    /* renamed from: g */
    private long f13461g;

    /* renamed from: h */
    private long f13462h;

    /* renamed from: i */
    private int f13463i;

    /* renamed from: j */
    private int f13464j;

    /* renamed from: k */
    private int f13465k;

    /* renamed from: l */
    private int f13466l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2133a {
        /* renamed from: a */
        void mo28186a(Bitmap bitmap);

        /* renamed from: b */
        void mo28185b(Bitmap bitmap);
    }

    LruBitmapPool(long j, LruPoolStrategy lVar, Set<Bitmap.Config> set) {
        this.f13459e = j;
        this.f13461g = j;
        this.f13457c = lVar;
        this.f13458d = set;
        this.f13460f = new C2134b();
    }

    public LruBitmapPool(long j) {
        this(j, m28188j(), m28187k());
    }

    public LruBitmapPool(long j, Set<Bitmap.Config> set) {
        this(j, m28188j(), set);
    }

    /* renamed from: c */
    public long m28198c() {
        return this.f13463i;
    }

    /* renamed from: d */
    public long m28195d() {
        return this.f13464j;
    }

    /* renamed from: e */
    public long m28193e() {
        return this.f13466l;
    }

    /* renamed from: f */
    public long m28192f() {
        return this.f13462h;
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public long mo28207a() {
        return this.f13461g;
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public synchronized void mo28206a(float f) {
        this.f13461g = Math.round(((float) this.f13459e) * f);
        m28191g();
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public synchronized void mo27773a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f13457c.mo28169c(bitmap) <= this.f13461g && this.f13458d.contains(bitmap.getConfig())) {
                    int c = this.f13457c.mo28169c(bitmap);
                    this.f13457c.mo28173a(bitmap);
                    this.f13460f.mo28186a(bitmap);
                    this.f13465k++;
                    this.f13462h += c;
                    if (Log.isLoggable(f13455a, 2)) {
                        Log.v(f13455a, "Put bitmap in pool=" + this.f13457c.mo28170b(bitmap));
                    }
                    m28190h();
                    m28191g();
                    return;
                }
                if (Log.isLoggable(f13455a, 2)) {
                    Log.v(f13455a, "Reject bitmap from pool, bitmap: " + this.f13457c.mo28170b(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f13458d.contains(bitmap.getConfig()));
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
    private void m28191g() {
        m28203a(this.f13461g);
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    @NonNull
    /* renamed from: a */
    public Bitmap mo28204a(int i, int i2, Bitmap.Config config) {
        Bitmap d = m28194d(i, i2, config);
        if (d == null) {
            return m28197c(i, i2, config);
        }
        d.eraseColor(0);
        return d;
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    @NonNull
    /* renamed from: b */
    public Bitmap mo28200b(int i, int i2, Bitmap.Config config) {
        Bitmap d = m28194d(i, i2, config);
        return d == null ? m28197c(i, i2, config) : d;
    }

    @NonNull
    /* renamed from: c */
    private static Bitmap m28197c(int i, int i2, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f13456b;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m28202a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @Nullable
    /* renamed from: d */
    private synchronized Bitmap m28194d(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap a;
        m28202a(config);
        a = this.f13457c.mo28174a(i, i2, config != null ? config : f13456b);
        if (a == null) {
            if (Log.isLoggable(f13455a, 3)) {
                Log.d(f13455a, "Missing bitmap=" + this.f13457c.mo28171b(i, i2, config));
            }
            this.f13464j++;
        } else {
            this.f13463i++;
            this.f13462h -= this.f13457c.mo28169c(a);
            this.f13460f.mo28185b(a);
            m28199b(a);
        }
        if (Log.isLoggable(f13455a, 2)) {
            Log.v(f13455a, "Get bitmap=" + this.f13457c.mo28171b(i, i2, config));
        }
        m28190h();
        return a;
    }

    /* renamed from: b */
    private static void m28199b(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m28196c(bitmap);
    }

    @TargetApi(19)
    /* renamed from: c */
    private static void m28196c(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: b */
    public void mo28201b() {
        if (Log.isLoggable(f13455a, 3)) {
            Log.d(f13455a, "clearMemory");
        }
        m28203a(0L);
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo28205a(int i) {
        if (Log.isLoggable(f13455a, 3)) {
            Log.d(f13455a, "trimMemory, level=" + i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            mo28201b();
        } else if (i >= 20 || i == 15) {
            m28203a(mo28207a() / 2);
        }
    }

    /* renamed from: a */
    private synchronized void m28203a(long j) {
        while (this.f13462h > j) {
            Bitmap a = this.f13457c.mo28176a();
            if (a == null) {
                if (Log.isLoggable(f13455a, 5)) {
                    Log.w(f13455a, "Size mismatch, resetting");
                    m28189i();
                }
                this.f13462h = 0L;
                return;
            }
            this.f13460f.mo28185b(a);
            this.f13462h -= this.f13457c.mo28169c(a);
            this.f13466l++;
            if (Log.isLoggable(f13455a, 3)) {
                Log.d(f13455a, "Evicting bitmap=" + this.f13457c.mo28170b(a));
            }
            m28190h();
            a.recycle();
        }
    }

    /* renamed from: h */
    private void m28190h() {
        if (Log.isLoggable(f13455a, 2)) {
            m28189i();
        }
    }

    /* renamed from: i */
    private void m28189i() {
        Log.v(f13455a, "Hits=" + this.f13463i + ", misses=" + this.f13464j + ", puts=" + this.f13465k + ", evictions=" + this.f13466l + ", currentSize=" + this.f13462h + ", maxSize=" + this.f13461g + "\nStrategy=" + this.f13457c);
    }

    /* renamed from: j */
    private static LruPoolStrategy m28188j() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SizeConfigStrategy();
        }
        return new AttributeStrategy();
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m28187k() {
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
    private static class C2135c implements AbstractC2133a {

        /* renamed from: a */
        private final Set<Bitmap> f13467a = Collections.synchronizedSet(new HashSet());

        private C2135c() {
        }

        @Override // com.bumptech.glide.load.engine.p146a.LruBitmapPool.AbstractC2133a
        /* renamed from: a */
        public void mo28186a(Bitmap bitmap) {
            if (!this.f13467a.contains(bitmap)) {
                this.f13467a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.p146a.LruBitmapPool.AbstractC2133a
        /* renamed from: b */
        public void mo28185b(Bitmap bitmap) {
            if (this.f13467a.contains(bitmap)) {
                this.f13467a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }
    }

    /* compiled from: LruBitmapPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.k$b */
    /* loaded from: classes.dex */
    private static final class C2134b implements AbstractC2133a {
        @Override // com.bumptech.glide.load.engine.p146a.LruBitmapPool.AbstractC2133a
        /* renamed from: a */
        public void mo28186a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.p146a.LruBitmapPool.AbstractC2133a
        /* renamed from: b */
        public void mo28185b(Bitmap bitmap) {
        }

        C2134b() {
        }
    }
}
