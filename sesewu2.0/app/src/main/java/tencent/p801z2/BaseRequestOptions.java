package tencent.p801z2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Map;
import java.util.Objects;
import tencent.p085c2.Priority;
import tencent.p086c3.EmptySignature;
import tencent.p118d3.C1479j;
import tencent.p118d3.CachedHashCodeArrayMap;
import tencent.p212g2.Key;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p212g2.Transformation;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p522q2.CenterCrop;
import tencent.p522q2.CenterInside;
import tencent.p522q2.DownsampleStrategy;
import tencent.p522q2.DrawableTransformation;
import tencent.p522q2.FitCenter;
import tencent.p646u2.GifDrawable;
import tencent.p646u2.GifDrawableTransformation;
import tencent.p646u2.GifOptions;
import tencent.p801z2.BaseRequestOptions;

/* renamed from: tencent.z2.a */
/* loaded from: classes.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* renamed from: a */
    public int f26843a;

    /* renamed from: e */
    public Drawable f26847e;

    /* renamed from: f */
    public int f26848f;

    /* renamed from: g */
    public Drawable f26849g;

    /* renamed from: h */
    public int f26850h;

    /* renamed from: m */
    public boolean f26855m;

    /* renamed from: o */
    public Drawable f26857o;

    /* renamed from: p */
    public int f26858p;

    /* renamed from: t */
    public boolean f26862t;

    /* renamed from: u */
    public Resources.Theme f26863u;

    /* renamed from: v */
    public boolean f26864v;

    /* renamed from: w */
    public boolean f26865w;

    /* renamed from: x */
    public boolean f26866x;

    /* renamed from: z */
    public boolean f26868z;

    /* renamed from: b */
    public float f26844b = 1.0f;

    /* renamed from: c */
    public DiskCacheStrategy f26845c = DiskCacheStrategy.f11258d;

    /* renamed from: d */
    public Priority f26846d = Priority.NORMAL;

    /* renamed from: i */
    public boolean f26851i = true;

    /* renamed from: j */
    public int f26852j = -1;

    /* renamed from: k */
    public int f26853k = -1;

    /* renamed from: l */
    public Key f26854l = EmptySignature.f6495b;

    /* renamed from: n */
    public boolean f26856n = true;

    /* renamed from: q */
    public Options f26859q = new Options();

    /* renamed from: r */
    public Map<Class<?>, Transformation<?>> f26860r = new CachedHashCodeArrayMap();

    /* renamed from: s */
    public Class<?> f26861s = Object.class;

    /* renamed from: y */
    public boolean f26867y = true;

    public BaseRequestOptions() {
        EmptySignature aVar = EmptySignature.f6495b;
    }

    /* renamed from: i */
    public static boolean m428i(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: a */
    public T mo436a(BaseRequestOptions<?> aVar) {
        if (this.f26864v) {
            return (T) clone().mo436a(aVar);
        }
        if (m428i(aVar.f26843a, 2)) {
            this.f26844b = aVar.f26844b;
        }
        if (m428i(aVar.f26843a, NeuQuant.alpharadbias)) {
            this.f26865w = aVar.f26865w;
        }
        if (m428i(aVar.f26843a, 1048576)) {
            this.f26868z = aVar.f26868z;
        }
        if (m428i(aVar.f26843a, 4)) {
            this.f26845c = aVar.f26845c;
        }
        if (m428i(aVar.f26843a, 8)) {
            this.f26846d = aVar.f26846d;
        }
        if (m428i(aVar.f26843a, 16)) {
            this.f26847e = aVar.f26847e;
            this.f26848f = 0;
            this.f26843a &= -33;
        }
        if (m428i(aVar.f26843a, 32)) {
            this.f26848f = aVar.f26848f;
            this.f26847e = null;
            this.f26843a &= -17;
        }
        if (m428i(aVar.f26843a, 64)) {
            this.f26849g = aVar.f26849g;
            this.f26850h = 0;
            this.f26843a &= -129;
        }
        if (m428i(aVar.f26843a, RecyclerView.AbstractC0155d0.FLAG_IGNORE)) {
            this.f26850h = aVar.f26850h;
            this.f26849g = null;
            this.f26843a &= -65;
        }
        if (m428i(aVar.f26843a, 256)) {
            this.f26851i = aVar.f26851i;
        }
        if (m428i(aVar.f26843a, 512)) {
            this.f26853k = aVar.f26853k;
            this.f26852j = aVar.f26852j;
        }
        if (m428i(aVar.f26843a, 1024)) {
            this.f26854l = aVar.f26854l;
        }
        if (m428i(aVar.f26843a, RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT)) {
            this.f26861s = aVar.f26861s;
        }
        if (m428i(aVar.f26843a, RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST)) {
            this.f26857o = aVar.f26857o;
            this.f26858p = 0;
            this.f26843a &= -16385;
        }
        if (m428i(aVar.f26843a, 16384)) {
            this.f26858p = aVar.f26858p;
            this.f26857o = null;
            this.f26843a &= -8193;
        }
        if (m428i(aVar.f26843a, 32768)) {
            this.f26863u = aVar.f26863u;
        }
        if (m428i(aVar.f26843a, 65536)) {
            this.f26856n = aVar.f26856n;
        }
        if (m428i(aVar.f26843a, 131072)) {
            this.f26855m = aVar.f26855m;
        }
        if (m428i(aVar.f26843a, 2048)) {
            this.f26860r.putAll(aVar.f26860r);
            this.f26867y = aVar.f26867y;
        }
        if (m428i(aVar.f26843a, 524288)) {
            this.f26866x = aVar.f26866x;
        }
        if (!this.f26856n) {
            this.f26860r.clear();
            int i = this.f26843a & (-2049);
            this.f26843a = i;
            this.f26855m = false;
            this.f26843a = i & (-131073);
            this.f26867y = true;
        }
        this.f26843a |= aVar.f26843a;
        this.f26859q.m8491d(aVar.f26859q);
        m419r();
        return this;
    }

    /* renamed from: b */
    public T mo435b() {
        if (!this.f26862t || this.f26864v) {
            this.f26864v = true;
            return mo427j();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: c */
    public T clone() {
        try {
            T t = (T) super.clone();
            Options oVar = new Options();
            t.f26859q = oVar;
            oVar.m8491d(this.f26859q);
            CachedHashCodeArrayMap bVar = new CachedHashCodeArrayMap();
            t.f26860r = bVar;
            bVar.putAll(this.f26860r);
            t.f26862t = false;
            t.f26864v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: d */
    public T mo433d(Class<?> cls) {
        if (this.f26864v) {
            return (T) clone().mo433d(cls);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        this.f26861s = cls;
        this.f26843a |= RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;
        m419r();
        return this;
    }

    /* renamed from: e */
    public T mo432e(DiskCacheStrategy kVar) {
        if (this.f26864v) {
            return (T) clone().mo432e(kVar);
        }
        Objects.requireNonNull(kVar, "Argument must not be null");
        this.f26845c = kVar;
        this.f26843a |= 4;
        m419r();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions aVar = (BaseRequestOptions) obj;
        return Float.compare(aVar.f26844b, this.f26844b) == 0 && this.f26848f == aVar.f26848f && C1479j.m9255b(this.f26847e, aVar.f26847e) && this.f26850h == aVar.f26850h && C1479j.m9255b(this.f26849g, aVar.f26849g) && this.f26858p == aVar.f26858p && C1479j.m9255b(this.f26857o, aVar.f26857o) && this.f26851i == aVar.f26851i && this.f26852j == aVar.f26852j && this.f26853k == aVar.f26853k && this.f26855m == aVar.f26855m && this.f26856n == aVar.f26856n && this.f26865w == aVar.f26865w && this.f26866x == aVar.f26866x && this.f26845c.equals(aVar.f26845c) && this.f26846d == aVar.f26846d && this.f26859q.equals(aVar.f26859q) && this.f26860r.equals(aVar.f26860r) && this.f26861s.equals(aVar.f26861s) && C1479j.m9255b(this.f26854l, aVar.f26854l) && C1479j.m9255b(this.f26863u, aVar.f26863u);
    }

    /* renamed from: f */
    public T mo431f() {
        return mo418s(GifOptions.f21023b, Boolean.TRUE);
    }

    /* renamed from: g */
    public T mo430g(DownsampleStrategy mVar) {
        Option nVar = DownsampleStrategy.f17598f;
        Objects.requireNonNull(mVar, "Argument must not be null");
        return mo418s(nVar, mVar);
    }

    /* renamed from: h */
    public T mo429h() {
        T x = m413x(DownsampleStrategy.f17593a, new FitCenter());
        x.f26867y = true;
        return x;
    }

    public int hashCode() {
        float f = this.f26844b;
        char[] cArr = C1479j.f7212a;
        return C1479j.m9250g(this.f26863u, C1479j.m9250g(this.f26854l, C1479j.m9250g(this.f26861s, C1479j.m9250g(this.f26860r, C1479j.m9250g(this.f26859q, C1479j.m9250g(this.f26846d, C1479j.m9250g(this.f26845c, (((((((((((((C1479j.m9250g(this.f26857o, (C1479j.m9250g(this.f26849g, (C1479j.m9250g(this.f26847e, ((Float.floatToIntBits(f) + 527) * 31) + this.f26848f) * 31) + this.f26850h) * 31) + this.f26858p) * 31) + (this.f26851i ? 1 : 0)) * 31) + this.f26852j) * 31) + this.f26853k) * 31) + (this.f26855m ? 1 : 0)) * 31) + (this.f26856n ? 1 : 0)) * 31) + (this.f26865w ? 1 : 0)) * 31) + (this.f26866x ? 1 : 0))))))));
    }

    /* renamed from: j */
    public T mo427j() {
        this.f26862t = true;
        return this;
    }

    /* renamed from: k */
    public T mo426k() {
        return m423n(DownsampleStrategy.f17595c, new CenterCrop());
    }

    /* renamed from: l */
    public T mo425l() {
        T n = m423n(DownsampleStrategy.f17594b, new CenterInside());
        n.f26867y = true;
        return n;
    }

    /* renamed from: m */
    public T mo424m() {
        T n = m423n(DownsampleStrategy.f17593a, new FitCenter());
        n.f26867y = true;
        return n;
    }

    /* renamed from: n */
    public final T m423n(DownsampleStrategy mVar, Transformation<Bitmap> sVar) {
        if (this.f26864v) {
            return (T) clone().m423n(mVar, sVar);
        }
        mo430g(mVar);
        return m414w(sVar, false);
    }

    /* renamed from: o */
    public T mo422o(int i, int i2) {
        if (this.f26864v) {
            return (T) clone().mo422o(i, i2);
        }
        this.f26853k = i;
        this.f26852j = i2;
        this.f26843a |= 512;
        m419r();
        return this;
    }

    /* renamed from: p */
    public T mo421p(int i) {
        if (this.f26864v) {
            return (T) clone().mo421p(i);
        }
        this.f26850h = i;
        int i2 = this.f26843a | RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        this.f26843a = i2;
        this.f26849g = null;
        this.f26843a = i2 & (-65);
        m419r();
        return this;
    }

    /* renamed from: q */
    public T mo420q(Priority gVar) {
        if (this.f26864v) {
            return (T) clone().mo420q(gVar);
        }
        Objects.requireNonNull(gVar, "Argument must not be null");
        this.f26846d = gVar;
        this.f26843a |= 8;
        m419r();
        return this;
    }

    /* renamed from: r */
    public final T m419r() {
        if (!this.f26862t) {
            return this;
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    /* renamed from: s */
    public <Y> T mo418s(Option<Y> nVar, Y y) {
        if (this.f26864v) {
            return (T) clone().mo418s(nVar, y);
        }
        Objects.requireNonNull(nVar, "Argument must not be null");
        Objects.requireNonNull(y, "Argument must not be null");
        this.f26859q.f9607b.put(nVar, y);
        m419r();
        return this;
    }

    /* renamed from: t */
    public T mo417t(Key mVar) {
        if (this.f26864v) {
            return (T) clone().mo417t(mVar);
        }
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.f26854l = mVar;
        this.f26843a |= 1024;
        m419r();
        return this;
    }

    /* renamed from: u */
    public T mo416u(boolean z) {
        if (this.f26864v) {
            return (T) clone().mo416u(true);
        }
        this.f26851i = !z;
        this.f26843a |= 256;
        m419r();
        return this;
    }

    /* renamed from: v */
    public T mo415v(Transformation<Bitmap> sVar) {
        return m414w(sVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public T m414w(Transformation<Bitmap> sVar, boolean z) {
        if (this.f26864v) {
            return (T) clone().m414w(sVar, z);
        }
        DrawableTransformation pVar = new DrawableTransformation(sVar, z);
        m412y(Bitmap.class, sVar, z);
        m412y(Drawable.class, pVar, z);
        m412y(BitmapDrawable.class, pVar, z);
        m412y(GifDrawable.class, new GifDrawableTransformation(sVar), z);
        m419r();
        return this;
    }

    /* renamed from: x */
    public final T m413x(DownsampleStrategy mVar, Transformation<Bitmap> sVar) {
        if (this.f26864v) {
            return (T) clone().m413x(mVar, sVar);
        }
        mo430g(mVar);
        return mo415v(sVar);
    }

    /* renamed from: y */
    public <Y> T m412y(Class<Y> cls, Transformation<Y> sVar, boolean z) {
        if (this.f26864v) {
            return (T) clone().m412y(cls, sVar, z);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.f26860r.put(cls, sVar);
        int i = this.f26843a | 2048;
        this.f26843a = i;
        this.f26856n = true;
        int i2 = i | 65536;
        this.f26843a = i2;
        this.f26867y = false;
        if (z) {
            this.f26843a = i2 | 131072;
            this.f26855m = true;
        }
        m419r();
        return this;
    }

    /* renamed from: z */
    public T mo411z(boolean z) {
        if (this.f26864v) {
            return (T) clone().mo411z(z);
        }
        this.f26868z = z;
        this.f26843a |= 1048576;
        m419r();
        return this;
    }
}
