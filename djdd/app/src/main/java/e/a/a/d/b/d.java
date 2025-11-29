package e.a.a.d.b;

import android.util.SparseArray;

/* compiled from: BaseDanmaku.java */
/* loaded from: classes.dex */
public abstract class d {
    public static final String DANMAKU_BR_CHAR = "/n";
    public static final int FLAG_REQUEST_INVALIDATE = 2;
    public static final int FLAG_REQUEST_REMEASURE = 1;
    public static final int INVISIBLE = 0;
    public static final int TYPE_FIX_BOTTOM = 4;
    public static final int TYPE_FIX_TOP = 5;
    public static final int TYPE_MOVEABLE_XXX = 0;
    public static final int TYPE_SCROLL_LR = 6;
    public static final int TYPE_SCROLL_RL = 1;
    public static final int TYPE_SPECIAL = 7;
    public static final int VISIBLE = 1;
    public boolean A;
    public String C;
    public boolean D;
    protected f E;

    /* renamed from: a  reason: collision with root package name */
    private long f11209a;

    /* renamed from: b  reason: collision with root package name */
    public long f11210b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f11211c;

    /* renamed from: d  reason: collision with root package name */
    public String[] f11212d;

    /* renamed from: e  reason: collision with root package name */
    public Object f11213e;

    /* renamed from: f  reason: collision with root package name */
    public Object f11214f;

    /* renamed from: g  reason: collision with root package name */
    public int f11215g;

    /* renamed from: h  reason: collision with root package name */
    public float f11216h;

    /* renamed from: i  reason: collision with root package name */
    public float f11217i;

    /* renamed from: j  reason: collision with root package name */
    public int f11218j;
    public g r;
    public int s;
    public int t;
    public o<?> y;
    public boolean z;

    /* renamed from: k  reason: collision with root package name */
    public int f11219k = 0;
    public float l = -1.0f;
    public int m = 0;
    public int n = 0;
    public byte o = 0;
    public float p = -1.0f;
    public float q = -1.0f;
    private int u = 0;
    public int v = 0;
    public int w = 0;
    public int x = -1;
    public int B = 0;
    protected int F = c.MAX;
    public int G = 0;
    public int H = -1;
    public j I = null;
    public int J = 0;
    public int K = -1;
    private SparseArray<Object> L = new SparseArray<>();

    public void a(g gVar) {
        this.r = gVar;
    }

    public abstract void a(n nVar, float f2, float f3);

    public abstract float[] a(n nVar, long j2);

    public void b(n nVar, boolean z) {
        nVar.b(this, z);
        this.x = this.I.f11230f;
    }

    public abstract float c();

    public void c(long j2) {
        this.f11209a = j2;
        this.f11210b = 0L;
    }

    public o<?> d() {
        return this.y;
    }

    public long e() {
        return this.r.f11224c;
    }

    public abstract float f();

    public abstract float g();

    public long h() {
        return this.f11209a;
    }

    public f i() {
        return this.E;
    }

    public abstract float j();

    public abstract int k();

    public boolean l() {
        if (this.H == this.I.f11227c) {
            return true;
        }
        this.G = 0;
        return false;
    }

    public boolean m() {
        return this.H == this.I.f11227c && this.G != 0;
    }

    public boolean n() {
        f fVar = this.E;
        return fVar == null || fVar.f11220a < a();
    }

    public boolean o() {
        return this.p > -1.0f && this.q > -1.0f && this.v == this.I.f11225a;
    }

    public boolean p() {
        j jVar = this.I;
        if (jVar != null && jVar.f11229e == this.w) {
            return this.f11210b != 0;
        }
        this.f11210b = 0L;
        return false;
    }

    public boolean q() {
        f fVar = this.E;
        return fVar == null || a(fVar.f11220a);
    }

    public boolean r() {
        return this.x == this.I.f11230f;
    }

    public boolean s() {
        return this.t == 1 && this.u == this.I.f11226b;
    }

    public boolean t() {
        f fVar = this.E;
        return fVar == null || b(fVar.f11220a);
    }

    public int a(n nVar) {
        return nVar.a(this);
    }

    public void d(long j2) {
        this.f11210b = j2;
        this.w = this.I.f11229e;
    }

    public void a(n nVar, boolean z) {
        nVar.a(this, z);
        this.v = this.I.f11225a;
    }

    public boolean b(long j2) {
        return j2 - a() >= this.r.f11224c;
    }

    public boolean b(int i2) {
        return this.H == this.I.f11227c && (this.G & i2) == i2;
    }

    public boolean a(long j2) {
        long a2 = j2 - a();
        return a2 <= 0 || a2 >= this.r.f11224c;
    }

    public int b() {
        return this.F;
    }

    public void a(boolean z) {
        if (z) {
            this.u = this.I.f11226b;
            this.t = 1;
            return;
        }
        this.t = 0;
    }

    public void a(f fVar) {
        this.E = fVar;
    }

    public void a(Object obj) {
        this.f11214f = obj;
    }

    public void a(int i2, Object obj) {
        this.L.put(i2, obj);
    }

    public Object a(int i2) {
        SparseArray<Object> sparseArray = this.L;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i2);
    }

    public long a() {
        j jVar = this.I;
        if (jVar != null && jVar.f11229e == this.w) {
            return this.f11209a + this.f11210b;
        }
        this.f11210b = 0L;
        return this.f11209a;
    }
}
