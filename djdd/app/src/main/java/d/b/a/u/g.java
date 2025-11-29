package d.b.a.u;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.j;
import a.b.a.p;
import a.b.a.q;
import a.b.a.x;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.n;
import d.b.a.q.p.i;
import d.b.a.q.r.c.b0;
import d.b.a.q.r.c.e;
import d.b.a.q.r.c.o;
import d.b.a.q.r.c.r;
import d.b.a.q.r.g.c;
import d.b.a.q.r.g.f;
import d.b.a.v.b;
import d.b.a.w.l;
import java.util.Map;

/* compiled from: RequestOptions.java */
/* loaded from: classes.dex */
public class g implements Cloneable {
    private static final int A = -1;
    private static final int B = 2;
    private static final int C = 4;
    private static final int D = 8;
    private static final int E = 16;
    private static final int F = 32;
    private static final int G = 64;
    private static final int H = 128;
    private static final int I = 256;
    private static final int J = 512;
    private static final int K = 1024;
    private static final int L = 2048;
    private static final int M = 4096;
    private static final int N = 8192;
    private static final int O = 16384;
    private static final int P = 32768;
    private static final int Q = 65536;
    private static final int R = 131072;
    private static final int S = 262144;
    private static final int T = 524288;
    private static final int U = 1048576;
    @h0
    private static g V;
    @h0
    private static g W;
    @h0
    private static g X;
    @h0
    private static g Y;
    @h0
    private static g Z;
    @h0
    private static g a0;
    @h0
    private static g b0;
    @h0
    private static g c0;

    /* renamed from: a  reason: collision with root package name */
    private int f7158a;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private Drawable f7162e;

    /* renamed from: f  reason: collision with root package name */
    private int f7163f;
    @h0

    /* renamed from: g  reason: collision with root package name */
    private Drawable f7164g;

    /* renamed from: h  reason: collision with root package name */
    private int f7165h;
    private boolean m;
    @h0
    private Drawable o;
    private int p;
    private boolean t;
    @h0
    private Resources.Theme u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean z;

    /* renamed from: b  reason: collision with root package name */
    private float f7159b = 1.0f;
    @g0

    /* renamed from: c  reason: collision with root package name */
    private i f7160c = i.AUTOMATIC;
    @g0

    /* renamed from: d  reason: collision with root package name */
    private d.b.a.i f7161d = d.b.a.i.NORMAL;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7166i = true;

    /* renamed from: j  reason: collision with root package name */
    private int f7167j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f7168k = -1;
    @g0
    private h l = b.a();
    private boolean n = true;
    @g0
    private k q = new k();
    @g0
    private Map<Class<?>, n<?>> r = new d.b.a.w.b();
    @g0
    private Class<?> s = Object.class;
    private boolean y = true;

    @g0
    @j
    public static g R() {
        if (Z == null) {
            Z = new g().b().a();
        }
        return Z;
    }

    @g0
    @j
    public static g S() {
        if (Y == null) {
            Y = new g().c().a();
        }
        return Y;
    }

    @g0
    @j
    public static g T() {
        if (a0 == null) {
            a0 = new g().d().a();
        }
        return a0;
    }

    @g0
    @j
    public static g Z() {
        if (X == null) {
            X = new g().h().a();
        }
        return X;
    }

    @g0
    @j
    public static g a0() {
        if (c0 == null) {
            c0 = new g().f().a();
        }
        return c0;
    }

    @g0
    @j
    public static g b(@q(from = 0.0d, to = 1.0d) float f2) {
        return new g().a(f2);
    }

    private static boolean b(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    @g0
    @j
    public static g b0() {
        if (b0 == null) {
            b0 = new g().g().a();
        }
        return b0;
    }

    @g0
    @j
    public static g c(@x(from = 0) int i2, @x(from = 0) int i3) {
        return new g().a(i2, i3);
    }

    @g0
    private g c0() {
        if (!this.t) {
            return this;
        }
        throw new IllegalStateException("You cannot modify locked RequestOptions, consider clone()");
    }

    @g0
    @j
    public static g d(@h0 Drawable drawable) {
        return new g().a(drawable);
    }

    @g0
    @j
    public static g e(@h0 Drawable drawable) {
        return new g().c(drawable);
    }

    @g0
    @j
    public static g g(@x(from = 0, to = 100) int i2) {
        return new g().a(i2);
    }

    @g0
    @j
    public static g h(@p int i2) {
        return new g().b(i2);
    }

    @g0
    @j
    public static g j(@x(from = 0) int i2) {
        return c(i2, i2);
    }

    @g0
    @j
    public static g k(@p int i2) {
        return new g().e(i2);
    }

    @g0
    @j
    public static g l(@x(from = 0) int i2) {
        return new g().f(i2);
    }

    public final boolean A() {
        return this.w;
    }

    protected boolean B() {
        return this.v;
    }

    public final boolean C() {
        return i(4);
    }

    public final boolean D() {
        return this.t;
    }

    public final boolean E() {
        return this.f7166i;
    }

    public final boolean F() {
        return i(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G() {
        return this.y;
    }

    public final boolean H() {
        return i(256);
    }

    public final boolean I() {
        return this.n;
    }

    public final boolean J() {
        return this.m;
    }

    public final boolean K() {
        return i(2048);
    }

    public final boolean L() {
        return l.b(this.f7168k, this.f7167j);
    }

    @g0
    public g M() {
        this.t = true;
        return this;
    }

    @g0
    @j
    public g N() {
        return a(d.b.a.q.r.c.n.CENTER_OUTSIDE, new d.b.a.q.r.c.j());
    }

    @g0
    @j
    public g O() {
        return c(d.b.a.q.r.c.n.CENTER_INSIDE, new d.b.a.q.r.c.k());
    }

    @g0
    @j
    public g P() {
        return a(d.b.a.q.r.c.n.CENTER_OUTSIDE, new d.b.a.q.r.c.l());
    }

    @g0
    @j
    public g Q() {
        return c(d.b.a.q.r.c.n.FIT_CENTER, new r());
    }

    @g0
    @j
    public g a(@q(from = 0.0d, to = 1.0d) float f2) {
        if (this.v) {
            return clone().a(f2);
        }
        if (f2 < CropImageView.DEFAULT_ASPECT_RATIO || f2 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f7159b = f2;
        this.f7158a |= 2;
        return c0();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(gVar.f7159b, this.f7159b) == 0 && this.f7163f == gVar.f7163f && l.b(this.f7162e, gVar.f7162e) && this.f7165h == gVar.f7165h && l.b(this.f7164g, gVar.f7164g) && this.p == gVar.p && l.b(this.o, gVar.o) && this.f7166i == gVar.f7166i && this.f7167j == gVar.f7167j && this.f7168k == gVar.f7168k && this.m == gVar.m && this.n == gVar.n && this.w == gVar.w && this.x == gVar.x && this.f7160c.equals(gVar.f7160c) && this.f7161d == gVar.f7161d && this.q.equals(gVar.q) && this.r.equals(gVar.r) && this.s.equals(gVar.s) && l.b(this.l, gVar.l) && l.b(this.u, gVar.u);
    }

    @g0
    @j
    public g f(@x(from = 0) int i2) {
        return a((d.b.a.q.j<d.b.a.q.j<Integer>>) d.b.a.q.q.y.b.TIMEOUT, (d.b.a.q.j<Integer>) Integer.valueOf(i2));
    }

    public int hashCode() {
        return l.a(this.u, l.a(this.l, l.a(this.s, l.a(this.r, l.a(this.q, l.a(this.f7161d, l.a(this.f7160c, l.a(this.x, l.a(this.w, l.a(this.n, l.a(this.m, l.a(this.f7168k, l.a(this.f7167j, l.a(this.f7166i, l.a(this.o, l.a(this.p, l.a(this.f7164g, l.a(this.f7165h, l.a(this.f7162e, l.a(this.f7163f, l.a(this.f7159b)))))))))))))))))))));
    }

    @g0
    public final i i() {
        return this.f7160c;
    }

    public final int m() {
        return this.p;
    }

    public final boolean n() {
        return this.x;
    }

    @g0
    public final k o() {
        return this.q;
    }

    public final int p() {
        return this.f7167j;
    }

    public final int q() {
        return this.f7168k;
    }

    @h0
    public final Drawable r() {
        return this.f7164g;
    }

    public final int s() {
        return this.f7165h;
    }

    @g0
    public final d.b.a.i t() {
        return this.f7161d;
    }

    @g0
    public final Class<?> u() {
        return this.s;
    }

    @g0
    public final h v() {
        return this.l;
    }

    public final float w() {
        return this.f7159b;
    }

    @h0
    public final Resources.Theme x() {
        return this.u;
    }

    @g0
    public final Map<Class<?>, n<?>> y() {
        return this.r;
    }

    public final boolean z() {
        return this.z;
    }

    @g0
    @j
    public static g b(@g0 i iVar) {
        return new g().a(iVar);
    }

    @g0
    @j
    public static g c(@g0 n<Bitmap> nVar) {
        return new g().b(nVar);
    }

    @g0
    @j
    public static g e(boolean z) {
        if (z) {
            if (V == null) {
                V = new g().b(true).a();
            }
            return V;
        }
        if (W == null) {
            W = new g().b(false).a();
        }
        return W;
    }

    private boolean i(int i2) {
        return b(this.f7158a, i2);
    }

    @j
    public g clone() {
        try {
            g gVar = (g) super.clone();
            gVar.q = new k();
            gVar.q.a(this.q);
            gVar.r = new d.b.a.w.b();
            gVar.r.putAll(this.r);
            gVar.t = false;
            gVar.v = false;
            return gVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    @g0
    @j
    public g d(boolean z) {
        if (this.v) {
            return clone().d(z);
        }
        this.w = z;
        this.f7158a |= S;
        return c0();
    }

    @g0
    @j
    public g f() {
        return a((d.b.a.q.j<d.b.a.q.j<Boolean>>) d.b.a.q.r.g.i.DISABLE_ANIMATION, (d.b.a.q.j<Boolean>) true);
    }

    @g0
    @j
    public g g() {
        if (this.v) {
            return clone().g();
        }
        this.r.clear();
        this.f7158a &= -2049;
        this.m = false;
        this.f7158a &= -131073;
        this.n = false;
        this.f7158a |= 65536;
        this.y = true;
        return c0();
    }

    @g0
    @j
    public g h() {
        return d(d.b.a.q.r.c.n.FIT_CENTER, new r());
    }

    public final int j() {
        return this.f7163f;
    }

    @h0
    public final Drawable k() {
        return this.f7162e;
    }

    @h0
    public final Drawable l() {
        return this.o;
    }

    @g0
    @j
    public static g b(@g0 d.b.a.i iVar) {
        return new g().a(iVar);
    }

    @g0
    @j
    public g c(boolean z) {
        if (this.v) {
            return clone().c(z);
        }
        this.z = z;
        this.f7158a |= U;
        return c0();
    }

    @g0
    @j
    public static g b(@g0 h hVar) {
        return new g().a(hVar);
    }

    @g0
    @j
    public static <T> g b(@g0 d.b.a.q.j<T> jVar, @g0 T t) {
        return new g().a((d.b.a.q.j<d.b.a.q.j<T>>) jVar, (d.b.a.q.j<T>) t);
    }

    @g0
    @j
    public static g b(@g0 Class<?> cls) {
        return new g().a(cls);
    }

    @g0
    @j
    public static g b(@g0 d.b.a.q.b bVar) {
        return new g().a(bVar);
    }

    @g0
    @j
    public g a(boolean z) {
        if (this.v) {
            return clone().a(z);
        }
        this.x = z;
        this.f7158a |= T;
        return c0();
    }

    @g0
    @j
    public g d(int i2) {
        return a(i2, i2);
    }

    @g0
    @j
    public static g b(@x(from = 0) long j2) {
        return new g().a(j2);
    }

    @g0
    @j
    public g c(@h0 Drawable drawable) {
        if (this.v) {
            return clone().c(drawable);
        }
        this.f7164g = drawable;
        this.f7158a |= 64;
        return c0();
    }

    @g0
    @j
    public g d() {
        return b(d.b.a.q.r.c.n.CENTER_INSIDE, new d.b.a.q.r.c.l());
    }

    @g0
    @j
    public g e(@p int i2) {
        if (this.v) {
            return clone().e(i2);
        }
        this.f7165h = i2;
        this.f7158a |= 128;
        return c0();
    }

    @g0
    @j
    public static g b(@g0 d.b.a.q.r.c.n nVar) {
        return new g().a(nVar);
    }

    @g0
    private g d(@g0 d.b.a.q.r.c.n nVar, @g0 n<Bitmap> nVar2) {
        return a(nVar, nVar2, true);
    }

    @g0
    @j
    public static g b(@g0 Bitmap.CompressFormat compressFormat) {
        return new g().a(compressFormat);
    }

    @g0
    @j
    public g b(@h0 Drawable drawable) {
        if (this.v) {
            return clone().b(drawable);
        }
        this.o = drawable;
        this.f7158a |= 8192;
        return c0();
    }

    @g0
    @j
    public g a(@g0 i iVar) {
        if (this.v) {
            return clone().a(iVar);
        }
        this.f7160c = (i) d.b.a.w.j.a(iVar);
        this.f7158a |= 4;
        return c0();
    }

    @g0
    @j
    public g c(@p int i2) {
        if (this.v) {
            return clone().c(i2);
        }
        this.p = i2;
        this.f7158a |= O;
        return c0();
    }

    @g0
    @j
    public g e() {
        return a((d.b.a.q.j<d.b.a.q.j<Boolean>>) o.ALLOW_HARDWARE_CONFIG, (d.b.a.q.j<Boolean>) false);
    }

    @g0
    @j
    public g b(@p int i2) {
        if (this.v) {
            return clone().b(i2);
        }
        this.f7163f = i2;
        this.f7158a |= 32;
        return c0();
    }

    @g0
    @j
    public g a(@g0 d.b.a.i iVar) {
        if (this.v) {
            return clone().a(iVar);
        }
        this.f7161d = (d.b.a.i) d.b.a.w.j.a(iVar);
        this.f7158a |= 8;
        return c0();
    }

    @g0
    @j
    public g c() {
        return d(d.b.a.q.r.c.n.CENTER_INSIDE, new d.b.a.q.r.c.k());
    }

    @g0
    private g c(@g0 d.b.a.q.r.c.n nVar, @g0 n<Bitmap> nVar2) {
        return a(nVar, nVar2, false);
    }

    @g0
    @j
    public g b(boolean z) {
        if (this.v) {
            return clone().b(true);
        }
        this.f7166i = !z;
        this.f7158a |= 256;
        return c0();
    }

    @g0
    @j
    public g a(@h0 Drawable drawable) {
        if (this.v) {
            return clone().a(drawable);
        }
        this.f7162e = drawable;
        this.f7158a |= 16;
        return c0();
    }

    @g0
    @j
    public g b() {
        return b(d.b.a.q.r.c.n.CENTER_OUTSIDE, new d.b.a.q.r.c.j());
    }

    @g0
    @j
    public g a(@h0 Resources.Theme theme) {
        if (this.v) {
            return clone().a(theme);
        }
        this.u = theme;
        this.f7158a |= P;
        return c0();
    }

    @g0
    @j
    final g b(@g0 d.b.a.q.r.c.n nVar, @g0 n<Bitmap> nVar2) {
        if (this.v) {
            return clone().b(nVar, nVar2);
        }
        a(nVar);
        return b(nVar2);
    }

    @g0
    @j
    public g b(@g0 n<Bitmap> nVar) {
        return a(nVar, true);
    }

    @g0
    @j
    public g a(int i2, int i3) {
        if (this.v) {
            return clone().a(i2, i3);
        }
        this.f7168k = i2;
        this.f7167j = i3;
        this.f7158a |= 512;
        return c0();
    }

    @g0
    @j
    public <T> g b(@g0 Class<T> cls, @g0 n<T> nVar) {
        return a((Class) cls, (n) nVar, true);
    }

    @g0
    @j
    public g a(@g0 h hVar) {
        if (this.v) {
            return clone().a(hVar);
        }
        this.l = (h) d.b.a.w.j.a(hVar);
        this.f7158a |= K;
        return c0();
    }

    @g0
    @j
    public <T> g a(@g0 d.b.a.q.j<T> jVar, @g0 T t) {
        if (this.v) {
            return clone().a((d.b.a.q.j<d.b.a.q.j<T>>) jVar, (d.b.a.q.j<T>) t);
        }
        d.b.a.w.j.a(jVar);
        d.b.a.w.j.a(t);
        this.q.a(jVar, t);
        return c0();
    }

    @g0
    @j
    public g a(@g0 Class<?> cls) {
        if (this.v) {
            return clone().a(cls);
        }
        this.s = (Class) d.b.a.w.j.a(cls);
        this.f7158a |= 4096;
        return c0();
    }

    @g0
    @j
    public g a(@g0 Bitmap.CompressFormat compressFormat) {
        return a((d.b.a.q.j<d.b.a.q.j<Bitmap.CompressFormat>>) e.COMPRESSION_FORMAT, (d.b.a.q.j<Bitmap.CompressFormat>) d.b.a.w.j.a(compressFormat));
    }

    @g0
    @j
    public g a(@x(from = 0, to = 100) int i2) {
        return a((d.b.a.q.j<d.b.a.q.j<Integer>>) e.COMPRESSION_QUALITY, (d.b.a.q.j<Integer>) Integer.valueOf(i2));
    }

    @g0
    @j
    public g a(@x(from = 0) long j2) {
        return a((d.b.a.q.j<d.b.a.q.j<Long>>) b0.TARGET_FRAME, (d.b.a.q.j<Long>) Long.valueOf(j2));
    }

    @g0
    @j
    public g a(@g0 d.b.a.q.b bVar) {
        d.b.a.w.j.a(bVar);
        return a((d.b.a.q.j<d.b.a.q.j<d.b.a.q.b>>) o.DECODE_FORMAT, (d.b.a.q.j<d.b.a.q.b>) bVar).a((d.b.a.q.j<d.b.a.q.j<d.b.a.q.b>>) d.b.a.q.r.g.i.DECODE_FORMAT, (d.b.a.q.j<d.b.a.q.b>) bVar);
    }

    @g0
    @j
    public g a(@g0 d.b.a.q.r.c.n nVar) {
        return a((d.b.a.q.j<d.b.a.q.j<d.b.a.q.r.c.n>>) d.b.a.q.r.c.n.OPTION, (d.b.a.q.j<d.b.a.q.r.c.n>) d.b.a.w.j.a(nVar));
    }

    @g0
    final g a(@g0 d.b.a.q.r.c.n nVar, @g0 n<Bitmap> nVar2) {
        if (this.v) {
            return clone().a(nVar, nVar2);
        }
        a(nVar);
        return a(nVar2, false);
    }

    @g0
    private g a(@g0 d.b.a.q.r.c.n nVar, @g0 n<Bitmap> nVar2, boolean z) {
        g b2 = z ? b(nVar, nVar2) : a(nVar, nVar2);
        b2.y = true;
        return b2;
    }

    @g0
    @j
    public g a(@g0 n<Bitmap>... nVarArr) {
        return a((n<Bitmap>) new d.b.a.q.i(nVarArr), true);
    }

    @g0
    @j
    public g a(@g0 n<Bitmap> nVar) {
        return a(nVar, false);
    }

    @g0
    private g a(@g0 n<Bitmap> nVar, boolean z) {
        if (this.v) {
            return clone().a(nVar, z);
        }
        d.b.a.q.r.c.q qVar = new d.b.a.q.r.c.q(nVar, z);
        a(Bitmap.class, nVar, z);
        a(Drawable.class, qVar, z);
        a(BitmapDrawable.class, qVar.a(), z);
        a(c.class, new f(nVar), z);
        return c0();
    }

    @g0
    @j
    public <T> g a(@g0 Class<T> cls, @g0 n<T> nVar) {
        return a((Class) cls, (n) nVar, false);
    }

    @g0
    private <T> g a(@g0 Class<T> cls, @g0 n<T> nVar, boolean z) {
        if (this.v) {
            return clone().a(cls, nVar, z);
        }
        d.b.a.w.j.a(cls);
        d.b.a.w.j.a(nVar);
        this.r.put(cls, nVar);
        this.f7158a |= 2048;
        this.n = true;
        this.f7158a |= 65536;
        this.y = false;
        if (z) {
            this.f7158a |= R;
            this.m = true;
        }
        return c0();
    }

    @g0
    @j
    public g a(@g0 g gVar) {
        if (this.v) {
            return clone().a(gVar);
        }
        if (b(gVar.f7158a, 2)) {
            this.f7159b = gVar.f7159b;
        }
        if (b(gVar.f7158a, (int) S)) {
            this.w = gVar.w;
        }
        if (b(gVar.f7158a, (int) U)) {
            this.z = gVar.z;
        }
        if (b(gVar.f7158a, 4)) {
            this.f7160c = gVar.f7160c;
        }
        if (b(gVar.f7158a, 8)) {
            this.f7161d = gVar.f7161d;
        }
        if (b(gVar.f7158a, 16)) {
            this.f7162e = gVar.f7162e;
        }
        if (b(gVar.f7158a, 32)) {
            this.f7163f = gVar.f7163f;
        }
        if (b(gVar.f7158a, 64)) {
            this.f7164g = gVar.f7164g;
        }
        if (b(gVar.f7158a, 128)) {
            this.f7165h = gVar.f7165h;
        }
        if (b(gVar.f7158a, 256)) {
            this.f7166i = gVar.f7166i;
        }
        if (b(gVar.f7158a, 512)) {
            this.f7168k = gVar.f7168k;
            this.f7167j = gVar.f7167j;
        }
        if (b(gVar.f7158a, (int) K)) {
            this.l = gVar.l;
        }
        if (b(gVar.f7158a, 4096)) {
            this.s = gVar.s;
        }
        if (b(gVar.f7158a, 8192)) {
            this.o = gVar.o;
        }
        if (b(gVar.f7158a, (int) O)) {
            this.p = gVar.p;
        }
        if (b(gVar.f7158a, (int) P)) {
            this.u = gVar.u;
        }
        if (b(gVar.f7158a, 65536)) {
            this.n = gVar.n;
        }
        if (b(gVar.f7158a, (int) R)) {
            this.m = gVar.m;
        }
        if (b(gVar.f7158a, 2048)) {
            this.r.putAll(gVar.r);
            this.y = gVar.y;
        }
        if (b(gVar.f7158a, (int) T)) {
            this.x = gVar.x;
        }
        if (!this.n) {
            this.r.clear();
            this.f7158a &= -2049;
            this.m = false;
            this.f7158a &= -131073;
            this.y = true;
        }
        this.f7158a |= gVar.f7158a;
        this.q.a(gVar.q);
        return c0();
    }

    @g0
    public g a() {
        if (!this.t || this.v) {
            this.v = true;
            return M();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }
}
