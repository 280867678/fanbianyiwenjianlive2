package com.bumptech.glide.p237e;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p253a.CenterInside;
import com.bumptech.glide.load.p252d.p253a.DownsampleStrategy;
import com.bumptech.glide.load.p252d.p253a.DrawableTransformation;
import com.bumptech.glide.load.p252d.p253a.FitCenter;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;
import com.bumptech.glide.load.p252d.p257e.GifDrawableTransformation;
import com.bumptech.glide.load.p252d.p257e.GifOptions;
import com.bumptech.glide.p237e.BaseRequestOptions;
import com.bumptech.glide.p240f.EmptySignature;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.CachedHashCodeArrayMap;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.bumptech.glide.e.a */
/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* renamed from: a */
    private int f13510a;

    /* renamed from: e */
    private Drawable f13514e;

    /* renamed from: f */
    private int f13515f;

    /* renamed from: g */
    private Drawable f13516g;

    /* renamed from: h */
    private int f13517h;

    /* renamed from: m */
    private boolean f13522m;

    /* renamed from: o */
    private Drawable f13524o;

    /* renamed from: p */
    private int f13525p;

    /* renamed from: t */
    private boolean f13529t;

    /* renamed from: u */
    private Resources.Theme f13530u;

    /* renamed from: v */
    private boolean f13531v;

    /* renamed from: w */
    private boolean f13532w;

    /* renamed from: x */
    private boolean f13533x;

    /* renamed from: z */
    private boolean f13535z;

    /* renamed from: b */
    private float f13511b = 1.0f;

    /* renamed from: c */
    private DiskCacheStrategy f13512c = DiskCacheStrategy.f13964e;

    /* renamed from: d */
    private Priority f13513d = Priority.NORMAL;

    /* renamed from: i */
    private boolean f13518i = true;

    /* renamed from: j */
    private int f13519j = -1;

    /* renamed from: k */
    private int f13520k = -1;

    /* renamed from: l */
    private Key f13521l = EmptySignature.m11261a();

    /* renamed from: n */
    private boolean f13523n = true;

    /* renamed from: q */
    private Options f13526q = new Options();

    /* renamed from: r */
    private Map<Class<?>, Transformation<?>> f13527r = new CachedHashCodeArrayMap();

    /* renamed from: s */
    private Class<?> f13528s = Object.class;

    /* renamed from: y */
    private boolean f13534y = true;

    /* renamed from: a */
    private static boolean m11405a(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: b */
    private T m11390b() {
        return this;
    }

    /* renamed from: a */
    public T m11407a(float f) {
        if (this.f13531v) {
            return (T) clone().m11407a(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f13511b = f;
        this.f13510a |= 2;
        return m11408a();
    }

    /* renamed from: a */
    public T m11392a(boolean z) {
        if (this.f13531v) {
            return (T) clone().m11392a(z);
        }
        this.f13535z = z;
        this.f13510a |= NTLMConstants.FLAG_UNIDENTIFIED_4;
        return m11408a();
    }

    /* renamed from: a */
    public T m11402a(DiskCacheStrategy jVar) {
        if (this.f13531v) {
            return (T) clone().m11402a(jVar);
        }
        this.f13512c = (DiskCacheStrategy) C2725j.m11214a(jVar);
        this.f13510a |= 4;
        return m11408a();
    }

    /* renamed from: a */
    public T m11403a(Priority gVar) {
        if (this.f13531v) {
            return (T) clone().m11403a(gVar);
        }
        this.f13513d = (Priority) C2725j.m11214a(gVar);
        this.f13510a |= 8;
        return m11408a();
    }

    /* renamed from: a */
    public T m11404a(Drawable drawable) {
        if (this.f13531v) {
            return (T) clone().m11404a(drawable);
        }
        this.f13516g = drawable;
        this.f13510a |= 64;
        this.f13517h = 0;
        this.f13510a &= -129;
        return m11408a();
    }

    /* renamed from: a */
    public T m11406a(int i) {
        if (this.f13531v) {
            return (T) clone().m11406a(i);
        }
        this.f13515f = i;
        this.f13510a |= 32;
        this.f13514e = null;
        this.f13510a &= -17;
        return m11408a();
    }

    /* renamed from: b */
    public T m11387b(boolean z) {
        if (this.f13531v) {
            return (T) clone().m11387b(true);
        }
        this.f13518i = !z;
        this.f13510a |= 256;
        return m11408a();
    }

    /* renamed from: c */
    public T m11385c(int i, int i2) {
        if (this.f13531v) {
            return (T) clone().m11385c(i, i2);
        }
        this.f13520k = i;
        this.f13519j = i2;
        this.f13510a |= 512;
        return m11408a();
    }

    /* renamed from: b */
    public T m11389b(int i) {
        return m11385c(i, i);
    }

    /* renamed from: a */
    public T m11398a(Key gVar) {
        if (this.f13531v) {
            return (T) clone().m11398a(gVar);
        }
        this.f13521l = (Key) C2725j.m11214a(gVar);
        this.f13510a |= 1024;
        return m11408a();
    }

    /* renamed from: c */
    public T clone() {
        try {
            T t = (T) ((BaseRequestOptions) super.clone());
            t.f13526q = new Options();
            t.f13526q.m10476a(this.f13526q);
            t.f13527r = new CachedHashCodeArrayMap();
            t.f13527r.putAll(this.f13527r);
            t.f13529t = false;
            t.f13531v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public <Y> T m11397a(Option<Y> iVar, Y y) {
        if (this.f13531v) {
            return (T) clone().m11397a(iVar, y);
        }
        C2725j.m11214a(iVar);
        C2725j.m11214a(y);
        this.f13526q.m10478a(iVar, y);
        return m11408a();
    }

    /* renamed from: a */
    public T m11394a(Class<?> cls) {
        if (this.f13531v) {
            return (T) clone().m11394a(cls);
        }
        this.f13528s = (Class) C2725j.m11214a(cls);
        this.f13510a |= 4096;
        return m11408a();
    }

    /* renamed from: d */
    public final boolean m11383d() {
        return this.f13523n;
    }

    /* renamed from: e */
    public final boolean m11381e() {
        return m11386c(2048);
    }

    /* renamed from: a */
    public T m11401a(DownsampleStrategy kVar) {
        return m11397a((Option<Option>) DownsampleStrategy.f14218h, (Option) C2725j.m11214a(kVar));
    }

    /* renamed from: f */
    public T m11380f() {
        return m11400a(DownsampleStrategy.f14212b, new CenterCrop());
    }

    /* renamed from: g */
    public T m11379g() {
        return m11388b(DownsampleStrategy.f14212b, new CenterCrop());
    }

    /* renamed from: h */
    public T m11378h() {
        return m11382d(DownsampleStrategy.f14211a, new FitCenter());
    }

    /* renamed from: i */
    public T m11377i() {
        return m11384c(DownsampleStrategy.f14211a, new FitCenter());
    }

    /* renamed from: j */
    public T m11376j() {
        return m11382d(DownsampleStrategy.f14215e, new CenterInside());
    }

    /* renamed from: a */
    final T m11400a(DownsampleStrategy kVar, Transformation<Bitmap> mVar) {
        if (this.f13531v) {
            return (T) clone().m11400a(kVar, mVar);
        }
        m11401a(kVar);
        return m11395a(mVar, false);
    }

    /* renamed from: b */
    final T m11388b(DownsampleStrategy kVar, Transformation<Bitmap> mVar) {
        if (this.f13531v) {
            return (T) clone().m11388b(kVar, mVar);
        }
        m11401a(kVar);
        return m11396a(mVar);
    }

    /* renamed from: c */
    private T m11384c(DownsampleStrategy kVar, Transformation<Bitmap> mVar) {
        return m11399a(kVar, mVar, true);
    }

    /* renamed from: d */
    private T m11382d(DownsampleStrategy kVar, Transformation<Bitmap> mVar) {
        return m11399a(kVar, mVar, false);
    }

    /* renamed from: a */
    private T m11399a(DownsampleStrategy kVar, Transformation<Bitmap> mVar, boolean z) {
        T b = z ? m11388b(kVar, mVar) : m11400a(kVar, mVar);
        b.f13534y = true;
        return b;
    }

    /* renamed from: a */
    public T m11396a(Transformation<Bitmap> mVar) {
        return m11395a(mVar, true);
    }

    /* renamed from: a */
    public T m11391a(Transformation<Bitmap>... mVarArr) {
        if (mVarArr.length > 1) {
            return m11395a((Transformation<Bitmap>) new MultiTransformation(mVarArr), true);
        }
        if (mVarArr.length == 1) {
            return m11396a(mVarArr[0]);
        }
        return m11408a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    T m11395a(Transformation<Bitmap> mVar, boolean z) {
        if (this.f13531v) {
            return (T) clone().m11395a(mVar, z);
        }
        DrawableTransformation nVar = new DrawableTransformation(mVar, z);
        m11393a(Bitmap.class, mVar, z);
        m11393a(Drawable.class, nVar, z);
        m11393a(BitmapDrawable.class, nVar.m10639a(), z);
        m11393a(GifDrawable.class, new GifDrawableTransformation(mVar), z);
        return m11408a();
    }

    /* renamed from: a */
    <Y> T m11393a(Class<Y> cls, Transformation<Y> mVar, boolean z) {
        if (this.f13531v) {
            return (T) clone().m11393a(cls, mVar, z);
        }
        C2725j.m11214a(cls);
        C2725j.m11214a(mVar);
        this.f13527r.put(cls, mVar);
        this.f13510a |= 2048;
        this.f13523n = true;
        this.f13510a |= 65536;
        this.f13534y = false;
        if (z) {
            this.f13510a |= 131072;
            this.f13522m = true;
        }
        return m11408a();
    }

    /* renamed from: k */
    public T m11375k() {
        return m11397a((Option<Option>) GifOptions.f14325b, (Option) true);
    }

    /* renamed from: b */
    public T mo11147b(BaseRequestOptions<?> aVar) {
        if (this.f13531v) {
            return (T) clone().mo11147b(aVar);
        }
        if (m11405a(aVar.f13510a, 2)) {
            this.f13511b = aVar.f13511b;
        }
        if (m11405a(aVar.f13510a, (int) NTLMConstants.FLAG_TARGET_TYPE_SHARE)) {
            this.f13532w = aVar.f13532w;
        }
        if (m11405a(aVar.f13510a, (int) NTLMConstants.FLAG_UNIDENTIFIED_4)) {
            this.f13535z = aVar.f13535z;
        }
        if (m11405a(aVar.f13510a, 4)) {
            this.f13512c = aVar.f13512c;
        }
        if (m11405a(aVar.f13510a, 8)) {
            this.f13513d = aVar.f13513d;
        }
        if (m11405a(aVar.f13510a, 16)) {
            this.f13514e = aVar.f13514e;
            this.f13515f = 0;
            this.f13510a &= -33;
        }
        if (m11405a(aVar.f13510a, 32)) {
            this.f13515f = aVar.f13515f;
            this.f13514e = null;
            this.f13510a &= -17;
        }
        if (m11405a(aVar.f13510a, 64)) {
            this.f13516g = aVar.f13516g;
            this.f13517h = 0;
            this.f13510a &= -129;
        }
        if (m11405a(aVar.f13510a, 128)) {
            this.f13517h = aVar.f13517h;
            this.f13516g = null;
            this.f13510a &= -65;
        }
        if (m11405a(aVar.f13510a, 256)) {
            this.f13518i = aVar.f13518i;
        }
        if (m11405a(aVar.f13510a, 512)) {
            this.f13520k = aVar.f13520k;
            this.f13519j = aVar.f13519j;
        }
        if (m11405a(aVar.f13510a, 1024)) {
            this.f13521l = aVar.f13521l;
        }
        if (m11405a(aVar.f13510a, 4096)) {
            this.f13528s = aVar.f13528s;
        }
        if (m11405a(aVar.f13510a, 8192)) {
            this.f13524o = aVar.f13524o;
            this.f13525p = 0;
            this.f13510a &= -16385;
        }
        if (m11405a(aVar.f13510a, 16384)) {
            this.f13525p = aVar.f13525p;
            this.f13524o = null;
            this.f13510a &= -8193;
        }
        if (m11405a(aVar.f13510a, 32768)) {
            this.f13530u = aVar.f13530u;
        }
        if (m11405a(aVar.f13510a, 65536)) {
            this.f13523n = aVar.f13523n;
        }
        if (m11405a(aVar.f13510a, 131072)) {
            this.f13522m = aVar.f13522m;
        }
        if (m11405a(aVar.f13510a, 2048)) {
            this.f13527r.putAll(aVar.f13527r);
            this.f13534y = aVar.f13534y;
        }
        if (m11405a(aVar.f13510a, (int) NTLMConstants.FLAG_NEGOTIATE_NTLM2)) {
            this.f13533x = aVar.f13533x;
        }
        if (!this.f13523n) {
            this.f13527r.clear();
            this.f13510a &= -2049;
            this.f13522m = false;
            this.f13510a &= -131073;
            this.f13534y = true;
        }
        this.f13510a |= aVar.f13510a;
        this.f13526q.m10476a(aVar.f13526q);
        return m11408a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions aVar = (BaseRequestOptions) obj;
        return Float.compare(aVar.f13511b, this.f13511b) == 0 && this.f13515f == aVar.f13515f && C2726k.m11200a(this.f13514e, aVar.f13514e) && this.f13517h == aVar.f13517h && C2726k.m11200a(this.f13516g, aVar.f13516g) && this.f13525p == aVar.f13525p && C2726k.m11200a(this.f13524o, aVar.f13524o) && this.f13518i == aVar.f13518i && this.f13519j == aVar.f13519j && this.f13520k == aVar.f13520k && this.f13522m == aVar.f13522m && this.f13523n == aVar.f13523n && this.f13532w == aVar.f13532w && this.f13533x == aVar.f13533x && this.f13512c.equals(aVar.f13512c) && this.f13513d == aVar.f13513d && this.f13526q.equals(aVar.f13526q) && this.f13527r.equals(aVar.f13527r) && this.f13528s.equals(aVar.f13528s) && C2726k.m11200a(this.f13521l, aVar.f13521l) && C2726k.m11200a(this.f13530u, aVar.f13530u);
    }

    public int hashCode() {
        return C2726k.m11201a(this.f13530u, C2726k.m11201a(this.f13521l, C2726k.m11201a(this.f13528s, C2726k.m11201a(this.f13527r, C2726k.m11201a(this.f13526q, C2726k.m11201a(this.f13513d, C2726k.m11201a(this.f13512c, C2726k.m11198a(this.f13533x, C2726k.m11198a(this.f13532w, C2726k.m11198a(this.f13523n, C2726k.m11198a(this.f13522m, C2726k.m11193b(this.f13520k, C2726k.m11193b(this.f13519j, C2726k.m11198a(this.f13518i, C2726k.m11201a(this.f13524o, C2726k.m11193b(this.f13525p, C2726k.m11201a(this.f13516g, C2726k.m11193b(this.f13517h, C2726k.m11201a(this.f13514e, C2726k.m11193b(this.f13515f, C2726k.m11208a(this.f13511b)))))))))))))))))))));
    }

    /* renamed from: l */
    public T m11374l() {
        this.f13529t = true;
        return m11390b();
    }

    /* renamed from: m */
    public T m11373m() {
        if (!this.f13529t || this.f13531v) {
            this.f13531v = true;
            return m11374l();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: a */
    private T m11408a() {
        if (!this.f13529t) {
            return m11390b();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    /* renamed from: n */
    public final boolean m11372n() {
        return m11386c(4);
    }

    /* renamed from: o */
    public final boolean m11371o() {
        return m11386c(256);
    }

    /* renamed from: p */
    public final Map<Class<?>, Transformation<?>> m11370p() {
        return this.f13527r;
    }

    /* renamed from: q */
    public final boolean m11369q() {
        return this.f13522m;
    }

    /* renamed from: r */
    public final Options m11368r() {
        return this.f13526q;
    }

    /* renamed from: s */
    public final Class<?> m11367s() {
        return this.f13528s;
    }

    /* renamed from: t */
    public final DiskCacheStrategy m11366t() {
        return this.f13512c;
    }

    /* renamed from: u */
    public final Drawable m11365u() {
        return this.f13514e;
    }

    /* renamed from: v */
    public final int m11364v() {
        return this.f13515f;
    }

    /* renamed from: w */
    public final int m11363w() {
        return this.f13517h;
    }

    /* renamed from: x */
    public final Drawable m11362x() {
        return this.f13516g;
    }

    /* renamed from: y */
    public final int m11361y() {
        return this.f13525p;
    }

    /* renamed from: z */
    public final Drawable m11360z() {
        return this.f13524o;
    }

    /* renamed from: A */
    public final Resources.Theme m11421A() {
        return this.f13530u;
    }

    /* renamed from: B */
    public final boolean m11420B() {
        return this.f13518i;
    }

    /* renamed from: C */
    public final Key m11419C() {
        return this.f13521l;
    }

    /* renamed from: D */
    public final boolean m11418D() {
        return m11386c(8);
    }

    /* renamed from: E */
    public final Priority m11417E() {
        return this.f13513d;
    }

    /* renamed from: F */
    public final int m11416F() {
        return this.f13520k;
    }

    /* renamed from: G */
    public final boolean m11415G() {
        return C2726k.m11205a(this.f13520k, this.f13519j);
    }

    /* renamed from: H */
    public final int m11414H() {
        return this.f13519j;
    }

    /* renamed from: I */
    public final float m11413I() {
        return this.f13511b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public boolean m11412J() {
        return this.f13534y;
    }

    /* renamed from: c */
    private boolean m11386c(int i) {
        return m11405a(this.f13510a, i);
    }

    /* renamed from: K */
    public final boolean m11411K() {
        return this.f13532w;
    }

    /* renamed from: L */
    public final boolean m11410L() {
        return this.f13535z;
    }

    /* renamed from: M */
    public final boolean m11409M() {
        return this.f13533x;
    }
}
