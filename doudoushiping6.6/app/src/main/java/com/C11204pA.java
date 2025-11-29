package com;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۢۢۖۖۢۢۖۖۢۖۖۖۢۖۢۖۢۖۖۢۢۢۖۢۢۖۖۖۢۖ */
/* renamed from: com.pA */
/* loaded from: classes6.dex */
public class C11204pA implements AbstractC3942cI {

    /* renamed from: j */
    public static final Bitmap.Config f38338j = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final AbstractC11368qA f38339a;

    /* renamed from: b */
    public final Set<Bitmap.Config> f38340b;

    /* renamed from: c */
    public final AbstractC11365py f38341c;

    /* renamed from: d */
    public long f38342d;

    /* renamed from: e */
    public long f38343e;

    /* renamed from: f */
    public int f38344f;

    /* renamed from: g */
    public int f38345g;

    /* renamed from: h */
    public int f38346h;

    /* renamed from: i */
    public int f38347i;

    public C11204pA(long j) {
        C11435rO rOVar = new C11435rO();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f38342d = j;
        this.f38339a = rOVar;
        this.f38340b = unmodifiableSet;
        this.f38341c = new C11366pz();
    }

    @Override // com.AbstractC3942cI
    /* renamed from: a */
    public Bitmap mo34251a(int i, int i2, Bitmap.Config config) {
        Bitmap c = m34245c(i, i2, config);
        if (c != null) {
            c.eraseColor(0);
            return c;
        }
        if (config == null) {
            config = f38338j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.AbstractC3942cI
    /* renamed from: a */
    public void mo34253a() {
        Log.isLoggable("LruBitmapPool", 3);
        m34250a(0L);
    }

    @Override // com.AbstractC3942cI
    /* renamed from: b */
    public Bitmap mo34247b(int i, int i2, Bitmap.Config config) {
        Bitmap c = m34245c(i, i2, config);
        if (c != null) {
            return c;
        }
        if (config == null) {
            config = f38338j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: b */
    public final void m34248b() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m34246c();
        }
    }

    /* renamed from: c */
    public final synchronized Bitmap m34245c(int i, int i2, Bitmap.Config config) {
        Bitmap a;
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        a = this.f38339a.mo33568a(i, i2, config != null ? config : f38338j);
        if (a == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f38339a.mo33563b(i, i2, config);
            }
            this.f38345g++;
        } else {
            this.f38344f++;
            this.f38343e -= this.f38339a.mo33561c(a);
            if (((C11366pz) this.f38341c) != null) {
                a.setHasAlpha(true);
                a.setPremultiplied(true);
            } else {
                throw null;
            }
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            this.f38339a.mo33563b(i, i2, config);
        }
        m34248b();
        return a;
    }

    /* renamed from: c */
    public final void m34246c() {
        StringBuilder a = C7565hQ.m44562a("Hits=");
        a.append(this.f38344f);
        a.append(", misses=");
        a.append(this.f38345g);
        a.append(", puts=");
        a.append(this.f38346h);
        a.append(", evictions=");
        a.append(this.f38347i);
        a.append(", currentSize=");
        a.append(this.f38343e);
        a.append(", maxSize=");
        a.append(this.f38342d);
        a.append("\nStrategy=");
        a.append(this.f38339a);
        a.toString();
    }

    @Override // com.AbstractC3942cI
    /* renamed from: a */
    public synchronized void mo34249a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f38339a.mo33561c(bitmap) <= this.f38342d && this.f38340b.contains(bitmap.getConfig())) {
                    int c = this.f38339a.mo33561c(bitmap);
                    this.f38339a.mo33565a(bitmap);
                    if (((C11366pz) this.f38341c) != null) {
                        this.f38346h++;
                        this.f38343e += c;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            this.f38339a.mo33562b(bitmap);
                        }
                        m34248b();
                        m34250a(this.f38342d);
                        return;
                    }
                    throw null;
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f38339a.mo33562b(bitmap);
                    bitmap.isMutable();
                    this.f38340b.contains(bitmap.getConfig());
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.AbstractC3942cI
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo34252a(int i) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            Log.isLoggable("LruBitmapPool", 3);
            m34250a(0L);
        } else if (i >= 20 || i == 15) {
            m34250a(this.f38342d / 2);
        }
    }

    /* renamed from: a */
    public final synchronized void m34250a(long j) {
        while (this.f38343e > j) {
            Bitmap a = this.f38339a.mo33569a();
            if (a == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    m34246c();
                }
                this.f38343e = 0L;
                return;
            } else if (((C11366pz) this.f38341c) != null) {
                this.f38343e -= this.f38339a.mo33561c(a);
                this.f38347i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f38339a.mo33562b(a);
                }
                m34248b();
                a.recycle();
            } else {
                throw null;
            }
        }
    }
}
