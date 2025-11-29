package defpackage;

import android.util.SparseArray;

/* compiled from: BaseDanmaku.java */
/* renamed from: gv  reason: default package */
/* loaded from: classes2.dex */
public abstract class gv {
    public String B;
    public boolean C;
    protected iv D;
    private long a;
    public long b;
    public CharSequence c;
    public String[] d;
    public Object e;
    public int f;
    public float g;
    public float h;
    public int i;

    /* renamed from: q  reason: collision with root package name */
    public jv f273q;
    public int r;
    public int s;
    public qv<?> x;
    public boolean y;
    public boolean z;
    public int j = 0;
    public float k = -1.0f;
    public int l = 0;
    public int m = 0;
    public byte n = 0;
    public float o = -1.0f;
    public float p = -1.0f;
    private int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = -1;
    public int A = 0;
    protected int E = fv.a;
    public int F = 0;
    public int G = -1;
    public mv H = null;
    public int I = 0;
    public int J = -1;

    public gv() {
        new SparseArray();
    }

    public int a(pv pvVar) {
        return pvVar.a(this);
    }

    public abstract void a(pv pvVar, float f, float f2);

    public abstract float[] a(pv pvVar, long j);

    public void b(pv pvVar, boolean z) {
        pvVar.b(this, z);
        this.w = this.H.f;
    }

    public abstract float c();

    public void c(long j) {
        this.a = j;
        this.b = 0L;
    }

    public qv<?> d() {
        return this.x;
    }

    public long e() {
        return this.f273q.c;
    }

    public abstract float f();

    public abstract float g();

    public long h() {
        return this.a;
    }

    public iv i() {
        return this.D;
    }

    public abstract float j();

    public abstract int k();

    public boolean l() {
        if (this.G == this.H.c) {
            return true;
        }
        this.F = 0;
        return false;
    }

    public boolean m() {
        return this.G == this.H.c && this.F != 0;
    }

    public boolean n() {
        iv ivVar = this.D;
        return ivVar == null || ivVar.a < a();
    }

    public boolean o() {
        return this.o > -1.0f && this.p > -1.0f && this.u == this.H.a;
    }

    public boolean p() {
        mv mvVar = this.H;
        if (mvVar != null && mvVar.e == this.v) {
            return this.b != 0;
        }
        this.b = 0L;
        return false;
    }

    public boolean q() {
        iv ivVar = this.D;
        return ivVar == null || a(ivVar.a);
    }

    public boolean r() {
        return this.w == this.H.f;
    }

    public boolean s() {
        return this.s == 1 && this.t == this.H.b;
    }

    public boolean t() {
        iv ivVar = this.D;
        return ivVar == null || b(ivVar.a);
    }

    public void a(pv pvVar, boolean z) {
        pvVar.a(this, z);
        this.u = this.H.a;
    }

    public void d(long j) {
        this.b = j;
        this.v = this.H.e;
    }

    public boolean b(long j) {
        return j - a() >= this.f273q.c;
    }

    public boolean a(long j) {
        long a = j - a();
        return a <= 0 || a >= this.f273q.c;
    }

    public int b() {
        return this.E;
    }

    public void a(boolean z) {
        if (z) {
            this.t = this.H.b;
            this.s = 1;
            return;
        }
        this.s = 0;
    }

    public void a(iv ivVar) {
        this.D = ivVar;
    }

    public void a(Object obj) {
        this.e = obj;
    }

    public long a() {
        mv mvVar = this.H;
        if (mvVar != null && mvVar.e == this.v) {
            return this.a + this.b;
        }
        this.b = 0L;
        return this.a;
    }
}
