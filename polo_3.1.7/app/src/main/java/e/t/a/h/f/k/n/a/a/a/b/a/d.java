package e.t.a.h.f.k.n.a.a.a.b.a;

import android.util.SparseArray;

/* compiled from: BaseDanmaku.java */
/* loaded from: classes2.dex */
public abstract class d {
    public String B;
    public boolean C;
    public f D;

    /* renamed from: a  reason: collision with root package name */
    public long f13351a;

    /* renamed from: b  reason: collision with root package name */
    public long f13352b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f13353c;

    /* renamed from: d  reason: collision with root package name */
    public String[] f13354d;

    /* renamed from: e  reason: collision with root package name */
    public Object f13355e;

    /* renamed from: f  reason: collision with root package name */
    public int f13356f;

    /* renamed from: g  reason: collision with root package name */
    public float f13357g;

    /* renamed from: h  reason: collision with root package name */
    public float f13358h;

    /* renamed from: i  reason: collision with root package name */
    public int f13359i;
    public g q;
    public int r;
    public int s;
    public n<?> x;
    public boolean y;
    public boolean z;
    public int j = 0;
    public float k = -1.0f;
    public int l = 0;
    public int m = 0;
    public byte n = 0;
    public float o = -1.0f;
    public float p = -1.0f;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = -1;
    public int A = 0;
    public int E = c.f13349a;
    public int F = 0;
    public int G = -1;
    public j H = null;
    public int I = 0;
    public int J = -1;

    public d() {
        new SparseArray();
    }

    public int a(m mVar) {
        return mVar.b(this);
    }

    public abstract void a(m mVar, float f2, float f3);

    public abstract float[] a(m mVar, long j);

    public void b(m mVar, boolean z) {
        mVar.b(this, z);
        this.w = this.H.f13370f;
    }

    public abstract float c();

    public void c(long j) {
        this.f13351a = j;
        this.f13352b = 0L;
    }

    public n<?> d() {
        return this.x;
    }

    public long e() {
        return this.q.f13364d;
    }

    public abstract float f();

    public abstract float g();

    public long h() {
        return this.f13351a;
    }

    public f i() {
        return this.D;
    }

    public abstract float j();

    public abstract int k();

    public boolean l() {
        if (this.G == this.H.f13367c) {
            return true;
        }
        this.F = 0;
        return false;
    }

    public boolean m() {
        return this.G == this.H.f13367c && this.F != 0;
    }

    public boolean n() {
        f fVar = this.D;
        return fVar == null || fVar.f13360a < a();
    }

    public boolean o() {
        return this.o > -1.0f && this.p > -1.0f && this.u == this.H.f13365a;
    }

    public boolean p() {
        j jVar = this.H;
        if (jVar != null && jVar.f13369e == this.v) {
            return this.f13352b != 0;
        }
        this.f13352b = 0L;
        return false;
    }

    public boolean q() {
        f fVar = this.D;
        return fVar == null || a(fVar.f13360a);
    }

    public boolean r() {
        return this.w == this.H.f13370f;
    }

    public boolean s() {
        return this.s == 1 && this.t == this.H.f13366b;
    }

    public boolean t() {
        f fVar = this.D;
        return fVar == null || b(fVar.f13360a);
    }

    public void a(m mVar, boolean z) {
        mVar.a(this, z);
        this.u = this.H.f13365a;
    }

    public void d(long j) {
        this.f13352b = j;
        this.v = this.H.f13369e;
    }

    public boolean b(long j) {
        return j - a() >= this.q.f13364d;
    }

    public boolean a(long j) {
        long a2 = j - a();
        return a2 <= 0 || a2 >= this.q.f13364d;
    }

    public int b() {
        return this.E;
    }

    public void a(boolean z) {
        if (z) {
            this.t = this.H.f13366b;
            this.s = 1;
            return;
        }
        this.s = 0;
    }

    public void a(f fVar) {
        this.D = fVar;
    }

    public void a(Object obj) {
        this.f13355e = obj;
    }

    public long a() {
        j jVar = this.H;
        if (jVar != null && jVar.f13369e == this.v) {
            return this.f13351a + this.f13352b;
        }
        this.f13352b = 0L;
        return this.f13351a;
    }
}
