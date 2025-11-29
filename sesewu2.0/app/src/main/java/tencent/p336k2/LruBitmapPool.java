package tencent.p336k2;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import tencent.p118d3.C1479j;
import tencent.p583s1.outline;

/* renamed from: tencent.k2.j */
/* loaded from: classes.dex */
public class LruBitmapPool implements BitmapPool {

    /* renamed from: j */
    public static final Bitmap.Config f12354j = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final LruPoolStrategy f12355a;

    /* renamed from: b */
    public final Set<Bitmap.Config> f12356b;

    /* renamed from: c */
    public final AbstractC2818a f12357c = new C2819b();

    /* renamed from: d */
    public long f12358d;

    /* renamed from: e */
    public long f12359e;

    /* renamed from: f */
    public int f12360f;

    /* renamed from: g */
    public int f12361g;

    /* renamed from: h */
    public int f12362h;

    /* renamed from: i */
    public int f12363i;

    /* compiled from: LruBitmapPool.java */
    /* renamed from: tencent.k2.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC2818a {
    }

    /* compiled from: LruBitmapPool.java */
    /* renamed from: tencent.k2.j$b */
    /* loaded from: classes.dex */
    public static final class C2819b implements AbstractC2818a {
    }

    public LruBitmapPool(long j) {
        SizeConfigStrategy mVar = new SizeConfigStrategy();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f12358d = j;
        this.f12355a = mVar;
        this.f12356b = unmodifiableSet;
    }

    @Override // tencent.p336k2.BitmapPool
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo7530a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "clearMemory");
            }
            m7523i(0L);
        } else if (i >= 20 || i == 15) {
            m7523i(this.f12358d / 2);
        }
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: b */
    public void mo7529b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m7523i(0L);
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: c */
    public Bitmap mo7528c(int i, int i2, Bitmap.Config config) {
        Bitmap h = m7524h(i, i2, config);
        if (h != null) {
            return h;
        }
        if (config == null) {
            config = f12354j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: d */
    public Bitmap mo7527d(int i, int i2, Bitmap.Config config) {
        Bitmap h = m7524h(i, i2, config);
        if (h != null) {
            h.eraseColor(0);
            return h;
        }
        if (config == null) {
            config = f12354j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: e */
    public synchronized void mo4750e(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable()) {
                    Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
                    if (C1479j.m9253d(bitmap) <= this.f12358d && this.f12356b.contains(bitmap.getConfig())) {
                        Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
                        int d = C1479j.m9253d(bitmap);
                        ((SizeConfigStrategy) this.f12355a).m7517f(bitmap);
                        Objects.requireNonNull((C2819b) this.f12357c);
                        this.f12362h++;
                        this.f12359e += d;
                        if (Log.isLoggable("LruBitmapPool", 2)) {
                            Log.v("LruBitmapPool", "Put bitmap in pool=" + ((SizeConfigStrategy) this.f12355a).m7518e(bitmap));
                        }
                        m7526f();
                        m7523i(this.f12358d);
                        return;
                    }
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((SizeConfigStrategy) this.f12355a).m7518e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f12356b.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: f */
    public final void m7526f() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m7525g();
        }
    }

    /* renamed from: g */
    public final void m7525g() {
        StringBuilder T = outline.m3646T("Hits=");
        T.append(this.f12360f);
        T.append(", misses=");
        T.append(this.f12361g);
        T.append(", puts=");
        T.append(this.f12362h);
        T.append(", evictions=");
        T.append(this.f12363i);
        T.append(", currentSize=");
        T.append(this.f12359e);
        T.append(", maxSize=");
        T.append(this.f12358d);
        T.append("\nStrategy=");
        T.append(this.f12355a);
        Log.v("LruBitmapPool", T.toString());
    }

    /* renamed from: h */
    public final synchronized Bitmap m7524h(int i, int i2, Bitmap.Config config) {
        Bitmap b;
        if (config != Bitmap.Config.HARDWARE) {
            b = ((SizeConfigStrategy) this.f12355a).m7521b(i, i2, config != null ? config : f12354j);
            if (b == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Missing bitmap=");
                    Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
                    sb.append(SizeConfigStrategy.m7520c(C1479j.m9254c(i, i2, config), config));
                    Log.d("LruBitmapPool", sb.toString());
                }
                this.f12361g++;
            } else {
                this.f12360f++;
                long j = this.f12359e;
                Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
                this.f12359e = j - C1479j.m9253d(b);
                Objects.requireNonNull((C2819b) this.f12357c);
                b.setHasAlpha(true);
                b.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Get bitmap=");
                Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
                sb2.append(SizeConfigStrategy.m7520c(C1479j.m9254c(i, i2, config), config));
                Log.v("LruBitmapPool", sb2.toString());
            }
            m7526f();
        } else {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        return b;
    }

    /* renamed from: i */
    public final synchronized void m7523i(long j) {
        while (this.f12359e > j) {
            SizeConfigStrategy mVar = (SizeConfigStrategy) this.f12355a;
            Bitmap c = mVar.f12370b.m7546c();
            if (c != null) {
                mVar.m7522a(Integer.valueOf(C1479j.m9253d(c)), c);
            }
            if (c == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m7525g();
                }
                this.f12359e = 0L;
                return;
            }
            Objects.requireNonNull((C2819b) this.f12357c);
            long j2 = this.f12359e;
            Objects.requireNonNull((SizeConfigStrategy) this.f12355a);
            this.f12359e = j2 - C1479j.m9253d(c);
            this.f12363i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((SizeConfigStrategy) this.f12355a).m7518e(c));
            }
            m7526f();
            c.recycle();
        }
    }
}
