package d.b.a.q.p.z;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes.dex */
public class k implements e {

    /* renamed from: k  reason: collision with root package name */
    private static final String f6781k = "LruBitmapPool";
    private static final Bitmap.Config l = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    private final l f6782a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Bitmap.Config> f6783b;

    /* renamed from: c  reason: collision with root package name */
    private final long f6784c;

    /* renamed from: d  reason: collision with root package name */
    private final a f6785d;

    /* renamed from: e  reason: collision with root package name */
    private long f6786e;

    /* renamed from: f  reason: collision with root package name */
    private long f6787f;

    /* renamed from: g  reason: collision with root package name */
    private int f6788g;

    /* renamed from: h  reason: collision with root package name */
    private int f6789h;

    /* renamed from: i  reason: collision with root package name */
    private int f6790i;

    /* renamed from: j  reason: collision with root package name */
    private int f6791j;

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

        @Override // d.b.a.q.p.z.k.a
        public void a(Bitmap bitmap) {
        }

        @Override // d.b.a.q.p.z.k.a
        public void b(Bitmap bitmap) {
        }
    }

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    private static class c implements a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Bitmap> f6792a = Collections.synchronizedSet(new HashSet());

        private c() {
        }

        @Override // d.b.a.q.p.z.k.a
        public void a(Bitmap bitmap) {
            if (this.f6792a.contains(bitmap)) {
                this.f6792a.remove(bitmap);
                return;
            }
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }

        @Override // d.b.a.q.p.z.k.a
        public void b(Bitmap bitmap) {
            if (!this.f6792a.contains(bitmap)) {
                this.f6792a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }
    }

    k(long j2, l lVar, Set<Bitmap.Config> set) {
        this.f6784c = j2;
        this.f6786e = j2;
        this.f6782a = lVar;
        this.f6783b = set;
        this.f6785d = new b();
    }

    @g0
    private static Bitmap c(int i2, int i3, @h0 Bitmap.Config config) {
        if (config == null) {
            config = l;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }

    @h0
    private synchronized Bitmap d(int i2, int i3, @h0 Bitmap.Config config) {
        Bitmap a2;
        a(config);
        a2 = this.f6782a.a(i2, i3, config != null ? config : l);
        if (a2 == null) {
            if (Log.isLoggable(f6781k, 3)) {
                Log.d(f6781k, "Missing bitmap=" + this.f6782a.b(i2, i3, config));
            }
            this.f6789h++;
        } else {
            this.f6788g++;
            this.f6787f -= this.f6782a.b(a2);
            this.f6785d.a(a2);
            c(a2);
        }
        if (Log.isLoggable(f6781k, 2)) {
            Log.v(f6781k, "Get bitmap=" + this.f6782a.b(i2, i3, config));
        }
        c();
        return a2;
    }

    private void e() {
        a(this.f6786e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> f() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        if (Build.VERSION.SDK_INT >= 19) {
            hashSet.add(null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static l g() {
        if (Build.VERSION.SDK_INT >= 19) {
            return new o();
        }
        return new d.b.a.q.p.z.c();
    }

    @Override // d.b.a.q.p.z.e
    public synchronized void a(float f2) {
        this.f6786e = Math.round(((float) this.f6784c) * f2);
        e();
    }

    @Override // d.b.a.q.p.z.e
    public long b() {
        return this.f6786e;
    }

    private static void c(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        b(bitmap);
    }

    @Override // d.b.a.q.p.z.e
    @g0
    public Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap d2 = d(i2, i3, config);
        return d2 == null ? c(i2, i3, config) : d2;
    }

    @TargetApi(19)
    private static void b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap.setPremultiplied(true);
        }
    }

    private void c() {
        if (Log.isLoggable(f6781k, 2)) {
            d();
        }
    }

    @Override // d.b.a.q.p.z.e
    public synchronized void a(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() && this.f6782a.b(bitmap) <= this.f6786e && this.f6783b.contains(bitmap.getConfig())) {
                    int b2 = this.f6782a.b(bitmap);
                    this.f6782a.a(bitmap);
                    this.f6785d.b(bitmap);
                    this.f6790i++;
                    this.f6787f += b2;
                    if (Log.isLoggable(f6781k, 2)) {
                        Log.v(f6781k, "Put bitmap in pool=" + this.f6782a.c(bitmap));
                    }
                    c();
                    e();
                    return;
                }
                if (Log.isLoggable(f6781k, 2)) {
                    Log.v(f6781k, "Reject bitmap from pool, bitmap: " + this.f6782a.c(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f6783b.contains(bitmap.getConfig()));
                }
                bitmap.recycle();
            } else {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public k(long j2) {
        this(j2, g(), f());
    }

    public k(long j2, Set<Bitmap.Config> set) {
        this(j2, g(), set);
    }

    private void d() {
        Log.v(f6781k, "Hits=" + this.f6788g + ", misses=" + this.f6789h + ", puts=" + this.f6790i + ", evictions=" + this.f6791j + ", currentSize=" + this.f6787f + ", maxSize=" + this.f6786e + "\nStrategy=" + this.f6782a);
    }

    @Override // d.b.a.q.p.z.e
    @g0
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        Bitmap d2 = d(i2, i3, config);
        if (d2 == null) {
            return c(i2, i3, config);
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

    @Override // d.b.a.q.p.z.e
    public void a() {
        if (Log.isLoggable(f6781k, 3)) {
            Log.d(f6781k, "clearMemory");
        }
        a(0L);
    }

    @Override // d.b.a.q.p.z.e
    @SuppressLint({"InlinedApi"})
    public void a(int i2) {
        if (Log.isLoggable(f6781k, 3)) {
            Log.d(f6781k, "trimMemory, level=" + i2);
        }
        if (i2 >= 40) {
            a();
        } else if (i2 >= 20 || i2 == 15) {
            a(b() / 2);
        }
    }

    private synchronized void a(long j2) {
        while (this.f6787f > j2) {
            Bitmap removeLast = this.f6782a.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable(f6781k, 5)) {
                    Log.w(f6781k, "Size mismatch, resetting");
                    d();
                }
                this.f6787f = 0L;
                return;
            }
            this.f6785d.a(removeLast);
            this.f6787f -= this.f6782a.b(removeLast);
            this.f6791j++;
            if (Log.isLoggable(f6781k, 3)) {
                Log.d(f6781k, "Evicting bitmap=" + this.f6782a.c(removeLast));
            }
            c();
            removeLast.recycle();
        }
    }
}
