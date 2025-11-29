package a.d.a.i;

import a.d.a.i.c;
import java.util.ArrayList;

/* compiled from: ConstraintWidget.java */
/* loaded from: classes.dex */
public class d {
    public static float j0 = 0.5f;
    public a[] C;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public Object X;
    public k c;
    public k d;

    /* renamed from: a  reason: collision with root package name */
    public int f811a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f812b = -1;
    public int e = 0;
    public int f = 0;
    public int[] g = new int[2];
    public int h = 0;
    public int i = 0;
    public float j = 1.0f;
    public int k = 0;
    public int l = 0;
    public float m = 1.0f;
    public int n = -1;
    public float o = 1.0f;
    public f p = null;
    public int[] q = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float r = 0.0f;
    public c s = new c(this, c.EnumC0004c.LEFT);
    public c t = new c(this, c.EnumC0004c.TOP);
    public c u = new c(this, c.EnumC0004c.RIGHT);
    public c v = new c(this, c.EnumC0004c.BOTTOM);
    public c w = new c(this, c.EnumC0004c.BASELINE);
    public c x = new c(this, c.EnumC0004c.CENTER_X);
    public c y = new c(this, c.EnumC0004c.CENTER_Y);
    public c z = new c(this, c.EnumC0004c.CENTER);
    public c[] A = {this.s, this.u, this.t, this.v, this.w, this.z};
    public ArrayList<c> B = new ArrayList<>();
    public d D = null;
    public int E = 0;
    public int F = 0;
    public float G = 0.0f;
    public int H = -1;
    public int I = 0;
    public int J = 0;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = 0;
    public int P = 0;
    public int Q = 0;
    public int Y = 0;
    public String Z = null;
    public String a0 = null;
    public boolean b0 = false;
    public boolean c0 = false;
    public boolean d0 = false;
    public int e0 = 0;
    public int f0 = 0;
    public float[] g0 = {-1.0f, -1.0f};
    public d[] h0 = {null, null};
    public d[] i0 = {null, null};

    /* compiled from: ConstraintWidget.java */
    /* loaded from: classes.dex */
    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        a aVar = a.FIXED;
        this.C = new a[]{aVar, aVar};
        float f = j0;
        this.V = f;
        this.W = f;
        this.B.add(this.s);
        this.B.add(this.t);
        this.B.add(this.u);
        this.B.add(this.v);
        this.B.add(this.x);
        this.B.add(this.y);
        this.B.add(this.z);
        this.B.add(this.w);
    }

    public void a(int i) {
        i.a(i, this);
    }

    public void b(a.d.a.e eVar) {
        eVar.a(this.s);
        eVar.a(this.t);
        eVar.a(this.u);
        eVar.a(this.v);
        if (this.Q > 0) {
            eVar.a(this.w);
        }
    }

    public int c() {
        if (this.Y == 8) {
            return 0;
        }
        return this.F;
    }

    public a d() {
        return this.C[0];
    }

    public k e() {
        if (this.d == null) {
            this.d = new k();
        }
        return this.d;
    }

    public k f() {
        if (this.c == null) {
            this.c = new k();
        }
        return this.c;
    }

    public a g() {
        return this.C[1];
    }

    public int h() {
        if (this.Y == 8) {
            return 0;
        }
        return this.E;
    }

    public boolean i() {
        return this.Q > 0;
    }

    public boolean j() {
        return this.s.f806a.f818b == 1 && this.u.f806a.f818b == 1 && this.t.f806a.f818b == 1 && this.v.f806a.f818b == 1;
    }

    public void k() {
        this.s.e();
        this.t.e();
        this.u.e();
        this.v.e();
        this.w.e();
        this.x.e();
        this.y.e();
        this.z.e();
        this.D = null;
        this.r = 0.0f;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.J = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        float f = j0;
        this.V = f;
        this.W = f;
        a[] aVarArr = this.C;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.X = null;
        this.Y = 0;
        this.a0 = null;
        this.e0 = 0;
        this.f0 = 0;
        float[] fArr = this.g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f811a = -1;
        this.f812b = -1;
        int[] iArr = this.q;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.e = 0;
        this.f = 0;
        this.j = 1.0f;
        this.m = 1.0f;
        this.i = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.h = 0;
        this.k = 0;
        this.n = -1;
        this.o = 1.0f;
        k kVar = this.c;
        if (kVar != null) {
            kVar.e();
        }
        k kVar2 = this.d;
        if (kVar2 != null) {
            kVar2.e();
        }
        this.p = null;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
    }

    public void l() {
        for (int i = 0; i < 6; i++) {
            this.A[i].f806a.e();
        }
    }

    public void m() {
    }

    public void n() {
        int i = this.I;
        int i2 = this.J;
        this.M = i;
        this.N = i2;
    }

    public void o() {
        for (int i = 0; i < 6; i++) {
            j jVar = this.A[i].f806a;
            c cVar = jVar.c;
            c cVar2 = cVar.d;
            if (cVar2 != null) {
                if (cVar2.d == cVar) {
                    jVar.h = 4;
                    cVar2.f806a.h = 4;
                }
                int b2 = jVar.c.b();
                c.EnumC0004c enumC0004c = jVar.c.c;
                if (enumC0004c == c.EnumC0004c.RIGHT || enumC0004c == c.EnumC0004c.BOTTOM) {
                    b2 = -b2;
                }
                jVar.a(cVar2.f806a, b2);
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.a0 != null) {
            StringBuilder a2 = b.a.a.a.a.a("type: ");
            a2.append(this.a0);
            a2.append(" ");
            str = a2.toString();
        } else {
            str = str2;
        }
        sb.append(str);
        if (this.Z != null) {
            StringBuilder a3 = b.a.a.a.a.a("id: ");
            a3.append(this.Z);
            a3.append(" ");
            str2 = a3.toString();
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.I);
        sb.append(", ");
        sb.append(this.J);
        sb.append(") - (");
        sb.append(this.E);
        sb.append(" x ");
        sb.append(this.F);
        sb.append(") wrap: (");
        sb.append(this.T);
        sb.append(" x ");
        sb.append(this.U);
        sb.append(")");
        return sb.toString();
    }

    public void a(a.d.a.c cVar) {
        this.s.f();
        this.t.f();
        this.u.f();
        this.v.f();
        this.w.f();
        this.z.f();
        this.x.f();
        this.y.f();
    }

    public final boolean d(int i) {
        int i2 = i * 2;
        c[] cVarArr = this.A;
        if (cVarArr[i2].d != null && cVarArr[i2].d.d != cVarArr[i2]) {
            int i3 = i2 + 1;
            if (cVarArr[i3].d != null && cVarArr[i3].d.d == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public int c(int i) {
        if (i == 0) {
            return h();
        }
        if (i != 1) {
            return 0;
        }
        return c();
    }

    public void e(int i) {
        this.F = i;
        int i2 = this.F;
        int i3 = this.S;
        if (i2 < i3) {
            this.F = i3;
        }
    }

    public void f(int i) {
        this.E = i;
        int i2 = this.E;
        int i3 = this.R;
        if (i2 < i3) {
            this.E = i3;
        }
    }

    public void c(int i, int i2) {
        this.J = i;
        this.F = i2 - i;
        int i3 = this.F;
        int i4 = this.S;
        if (i3 < i4) {
            this.F = i4;
        }
    }

    public ArrayList<c> b() {
        return this.B;
    }

    public void b(int i, int i2) {
        this.O = i;
        this.P = i2;
    }

    public void c(a.d.a.e eVar) {
        int i;
        int i2;
        int b2 = eVar.b(this.s);
        int b3 = eVar.b(this.t);
        int b4 = eVar.b(this.u);
        int b5 = eVar.b(this.v);
        int i3 = b5 - b3;
        if (b4 - b2 < 0 || i3 < 0 || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE || b5 == Integer.MIN_VALUE || b5 == Integer.MAX_VALUE) {
            b5 = 0;
            b2 = 0;
            b3 = 0;
            b4 = 0;
        }
        int i4 = b4 - b2;
        int i5 = b5 - b3;
        this.I = b2;
        this.J = b3;
        if (this.Y == 8) {
            this.E = 0;
            this.F = 0;
            return;
        }
        if (this.C[0] != a.FIXED || i4 >= (i = this.E)) {
            i = i4;
        }
        if (this.C[1] == a.FIXED && i5 < (i2 = this.F)) {
            i5 = i2;
        }
        this.E = i;
        this.F = i5;
        int i6 = this.F;
        int i7 = this.S;
        if (i6 < i7) {
            this.F = i7;
        }
        int i8 = this.E;
        int i9 = this.R;
        if (i8 < i9) {
            this.E = i9;
        }
        this.c0 = true;
    }

    public void a(int i, int i2, int i3) {
        if (i3 == 0) {
            a(i, i2);
        } else if (i3 == 1) {
            c(i, i2);
        }
        this.c0 = true;
    }

    public a b(int i) {
        if (i == 0) {
            return d();
        }
        if (i != 1) {
            return null;
        }
        return g();
    }

    public void b(a aVar) {
        this.C[1] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            e(this.U);
        }
    }

    public void a(int i, int i2) {
        this.I = i;
        this.E = i2 - i;
        int i3 = this.E;
        int i4 = this.R;
        if (i3 < i4) {
            this.E = i4;
        }
    }

    public boolean a() {
        return this.Y != 8;
    }

    public void a(c.EnumC0004c enumC0004c, d dVar, c.EnumC0004c enumC0004c2, int i, int i2) {
        a(enumC0004c).a(dVar.a(enumC0004c2), i, i2, c.b.STRONG, 0, true);
    }

    public c a(c.EnumC0004c enumC0004c) {
        switch (enumC0004c.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.s;
            case 2:
                return this.t;
            case 3:
                return this.u;
            case 4:
                return this.v;
            case 5:
                return this.w;
            case 6:
                return this.z;
            case 7:
                return this.x;
            case 8:
                return this.y;
            default:
                throw new AssertionError(enumC0004c.name());
        }
    }

    public void a(a aVar) {
        this.C[0] = aVar;
        if (aVar == a.WRAP_CONTENT) {
            f(this.T);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0348 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(a.d.a.e eVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z5;
        boolean z6;
        a.d.a.h hVar;
        a.d.a.h hVar2;
        a.d.a.h hVar3;
        a.d.a.h hVar4;
        a.d.a.e eVar2;
        boolean z7;
        a.d.a.h hVar5;
        d dVar;
        int i5;
        int i6;
        c cVar;
        c cVar2;
        boolean z8;
        c cVar3;
        c cVar4;
        boolean z9;
        a.d.a.h a2 = eVar.a(this.s);
        a.d.a.h a3 = eVar.a(this.u);
        a.d.a.h a4 = eVar.a(this.t);
        a.d.a.h a5 = eVar.a(this.v);
        a.d.a.h a6 = eVar.a(this.w);
        d dVar2 = this.D;
        if (dVar2 != null) {
            boolean z10 = dVar2 != null && dVar2.C[0] == a.WRAP_CONTENT;
            d dVar3 = this.D;
            boolean z11 = dVar3 != null && dVar3.C[1] == a.WRAP_CONTENT;
            if (d(0)) {
                ((e) this.D).a(this, 0);
            } else {
                c cVar5 = this.s;
                c cVar6 = cVar5.d;
                if ((cVar6 == null || cVar6.d != cVar5) && ((cVar2 = (cVar = this.u).d) == null || cVar2.d != cVar)) {
                    z8 = false;
                    if (!d(1)) {
                        ((e) this.D).a(this, 1);
                    } else {
                        c cVar7 = this.t;
                        c cVar8 = cVar7.d;
                        if ((cVar8 == null || cVar8.d != cVar7) && ((cVar4 = (cVar3 = this.v).d) == null || cVar4.d != cVar3)) {
                            z9 = false;
                            if (z10 && this.Y != 8 && this.s.d == null && this.u.d == null) {
                                eVar.b(eVar.a(this.D.u), a3, 0, 1);
                            }
                            if (z11 && this.Y != 8 && this.t.d == null && this.v.d == null && this.w == null) {
                                eVar.b(eVar.a(this.D.v), a5, 0, 1);
                            }
                            z = z10;
                            z3 = z11;
                            z2 = z8;
                            z4 = z9;
                        }
                    }
                    z9 = true;
                    if (z10) {
                        eVar.b(eVar.a(this.D.u), a3, 0, 1);
                    }
                    if (z11) {
                        eVar.b(eVar.a(this.D.v), a5, 0, 1);
                    }
                    z = z10;
                    z3 = z11;
                    z2 = z8;
                    z4 = z9;
                }
            }
            z8 = true;
            if (!d(1)) {
            }
            z9 = true;
            if (z10) {
            }
            if (z11) {
            }
            z = z10;
            z3 = z11;
            z2 = z8;
            z4 = z9;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        int i7 = this.E;
        int i8 = this.R;
        if (i7 < i8) {
            i7 = i8;
        }
        int i9 = this.F;
        int i10 = this.S;
        if (i9 < i10) {
            i9 = i10;
        }
        boolean z12 = this.C[0] != a.MATCH_CONSTRAINT;
        boolean z13 = this.C[1] != a.MATCH_CONSTRAINT;
        this.n = this.H;
        float f = this.G;
        this.o = f;
        int i11 = this.e;
        int i12 = this.f;
        if (f <= 0.0f || this.Y == 8) {
            i = i7;
            i2 = i9;
            i3 = i11;
            i4 = i12;
        } else {
            if (this.C[0] == a.MATCH_CONSTRAINT && i11 == 0) {
                i11 = 3;
            }
            if (this.C[1] == a.MATCH_CONSTRAINT && i12 == 0) {
                i12 = 3;
            }
            a[] aVarArr = this.C;
            a aVar = aVarArr[0];
            a aVar2 = a.MATCH_CONSTRAINT;
            if (aVar == aVar2 && aVarArr[1] == aVar2 && i11 == 3 && i12 == 3) {
                if (this.n == -1) {
                    if (z12 && !z13) {
                        this.n = 0;
                    } else if (!z12 && z13) {
                        this.n = 1;
                        if (this.H == -1) {
                            this.o = 1.0f / this.o;
                        }
                    }
                }
                if (this.n == 0 && (!this.t.d() || !this.v.d())) {
                    this.n = 1;
                } else if (this.n == 1 && (!this.s.d() || !this.u.d())) {
                    this.n = 0;
                }
                if (this.n == -1 && (!this.t.d() || !this.v.d() || !this.s.d() || !this.u.d())) {
                    if (this.t.d() && this.v.d()) {
                        this.n = 0;
                    } else if (this.s.d() && this.u.d()) {
                        this.o = 1.0f / this.o;
                        this.n = 1;
                    }
                }
                if (this.n == -1) {
                    if (z && !z3) {
                        this.n = 0;
                    } else if (!z && z3) {
                        this.o = 1.0f / this.o;
                        this.n = 1;
                    }
                }
                if (this.n == -1) {
                    if (this.h > 0 && this.k == 0) {
                        this.n = 0;
                    } else if (this.h == 0 && this.k > 0) {
                        this.o = 1.0f / this.o;
                        this.n = 1;
                    }
                }
                if (this.n == -1 && z && z3) {
                    this.o = 1.0f / this.o;
                    this.n = 1;
                }
            } else {
                a[] aVarArr2 = this.C;
                a aVar3 = aVarArr2[0];
                a aVar4 = a.MATCH_CONSTRAINT;
                if (aVar3 == aVar4 && i11 == 3) {
                    this.n = 0;
                    i7 = (int) (this.o * this.F);
                    if (aVarArr2[1] != aVar4) {
                        i = i7;
                        i2 = i9;
                        i4 = i12;
                        i3 = 4;
                    }
                } else if (this.C[1] == a.MATCH_CONSTRAINT && i12 == 3) {
                    this.n = 1;
                    if (this.H == -1) {
                        this.o = 1.0f / this.o;
                    }
                    a aVar5 = this.C[0];
                    a aVar6 = a.MATCH_CONSTRAINT;
                    i = i7;
                    i2 = (int) (this.o * this.E);
                    i3 = i11;
                    if (aVar5 != aVar6) {
                        i4 = 4;
                    }
                    i4 = i12;
                    z5 = true;
                }
                int[] iArr = this.g;
                iArr[0] = i3;
                iArr[1] = i4;
                if (!z5 && ((i6 = this.n) == 0 || i6 == -1)) {
                    z6 = true;
                    boolean z14 = this.C[0] != a.WRAP_CONTENT && (this instanceof e);
                    boolean z15 = !this.z.d();
                    if (this.f811a != 2) {
                        d dVar4 = this.D;
                        a.d.a.h a7 = dVar4 != null ? eVar.a(dVar4.u) : null;
                        d dVar5 = this.D;
                        hVar = a6;
                        hVar2 = a5;
                        hVar3 = a4;
                        boolean z16 = z14;
                        hVar4 = a3;
                        a(eVar, z, dVar5 != null ? eVar.a(dVar5.s) : null, a7, this.C[0], z16, this.s, this.u, this.I, i, this.R, this.q[0], this.V, z6, z2, i3, this.h, this.i, this.j, z15);
                    } else {
                        hVar = a6;
                        hVar2 = a5;
                        hVar3 = a4;
                        hVar4 = a3;
                    }
                    if (this.f812b == 2) {
                        return;
                    }
                    boolean z17 = this.C[1] == a.WRAP_CONTENT && (this instanceof e);
                    boolean z18 = z5 && ((i5 = this.n) == 1 || i5 == -1);
                    int i13 = this.Q;
                    if (i13 > 0) {
                        j jVar = this.w.f806a;
                        if (jVar.f818b == 1) {
                            eVar2 = eVar;
                            jVar.a(eVar2);
                        } else {
                            eVar2 = eVar;
                            a.d.a.h hVar6 = hVar;
                            hVar5 = hVar3;
                            eVar2.a(hVar6, hVar5, i13, 6);
                            c cVar9 = this.w.d;
                            if (cVar9 != null) {
                                eVar2.a(hVar6, eVar2.a(cVar9), 0, 6);
                                z7 = false;
                                d dVar6 = this.D;
                                a.d.a.h a8 = dVar6 != null ? eVar2.a(dVar6.v) : null;
                                d dVar7 = this.D;
                                boolean z19 = z3;
                                a.d.a.h hVar7 = hVar5;
                                a(eVar, z19, dVar7 != null ? eVar2.a(dVar7.t) : null, a8, this.C[1], z17, this.t, this.v, this.J, i2, this.S, this.q[1], this.W, z18, z4, i4, this.k, this.l, this.m, z7);
                                if (z5) {
                                    dVar = this;
                                    if (dVar.n == 1) {
                                        eVar.a(hVar2, hVar7, hVar4, a2, dVar.o, 6);
                                    } else {
                                        eVar.a(hVar4, a2, hVar2, hVar7, dVar.o, 6);
                                    }
                                } else {
                                    dVar = this;
                                }
                                if (!dVar.z.d()) {
                                    return;
                                }
                                d dVar8 = dVar.z.d.f807b;
                                int b2 = dVar.z.b();
                                a.d.a.h a9 = eVar.a(dVar.a(c.EnumC0004c.LEFT));
                                a.d.a.h a10 = eVar.a(dVar.a(c.EnumC0004c.TOP));
                                a.d.a.h a11 = eVar.a(dVar.a(c.EnumC0004c.RIGHT));
                                a.d.a.h a12 = eVar.a(dVar.a(c.EnumC0004c.BOTTOM));
                                a.d.a.h a13 = eVar.a(dVar8.a(c.EnumC0004c.LEFT));
                                a.d.a.h a14 = eVar.a(dVar8.a(c.EnumC0004c.TOP));
                                a.d.a.h a15 = eVar.a(dVar8.a(c.EnumC0004c.RIGHT));
                                a.d.a.h a16 = eVar.a(dVar8.a(c.EnumC0004c.BOTTOM));
                                a.d.a.b b3 = eVar.b();
                                double radians = (float) Math.toRadians(dVar.r + 90.0f);
                                double sin = Math.sin(radians);
                                double d = b2;
                                Double.isNaN(d);
                                Double.isNaN(d);
                                b3.b(a10, a12, a14, a16, (float) (sin * d));
                                eVar.a(b3);
                                a.d.a.b b4 = eVar.b();
                                double cos = Math.cos(radians);
                                Double.isNaN(d);
                                Double.isNaN(d);
                                b4.b(a9, a11, a13, a15, (float) (cos * d));
                                eVar.a(b4);
                                return;
                            }
                            z7 = z15;
                            d dVar62 = this.D;
                            if (dVar62 != null) {
                            }
                            d dVar72 = this.D;
                            boolean z192 = z3;
                            a.d.a.h hVar72 = hVar5;
                            a(eVar, z192, dVar72 != null ? eVar2.a(dVar72.t) : null, a8, this.C[1], z17, this.t, this.v, this.J, i2, this.S, this.q[1], this.W, z18, z4, i4, this.k, this.l, this.m, z7);
                            if (z5) {
                            }
                            if (!dVar.z.d()) {
                            }
                        }
                    } else {
                        eVar2 = eVar;
                    }
                    hVar5 = hVar3;
                    z7 = z15;
                    d dVar622 = this.D;
                    if (dVar622 != null) {
                    }
                    d dVar722 = this.D;
                    boolean z1922 = z3;
                    a.d.a.h hVar722 = hVar5;
                    a(eVar, z1922, dVar722 != null ? eVar2.a(dVar722.t) : null, a8, this.C[1], z17, this.t, this.v, this.J, i2, this.S, this.q[1], this.W, z18, z4, i4, this.k, this.l, this.m, z7);
                    if (z5) {
                    }
                    if (!dVar.z.d()) {
                    }
                }
                z6 = false;
                if (this.C[0] != a.WRAP_CONTENT) {
                }
                boolean z152 = !this.z.d();
                if (this.f811a != 2) {
                }
                if (this.f812b == 2) {
                }
            }
            i = i7;
            i2 = i9;
            i3 = i11;
            i4 = i12;
            z5 = true;
            int[] iArr2 = this.g;
            iArr2[0] = i3;
            iArr2[1] = i4;
            if (!z5) {
                z6 = true;
                if (this.C[0] != a.WRAP_CONTENT) {
                }
                boolean z1522 = !this.z.d();
                if (this.f811a != 2) {
                }
                if (this.f812b == 2) {
                }
            }
            z6 = false;
            if (this.C[0] != a.WRAP_CONTENT) {
            }
            boolean z15222 = !this.z.d();
            if (this.f811a != 2) {
            }
            if (this.f812b == 2) {
            }
        }
        z5 = false;
        int[] iArr22 = this.g;
        iArr22[0] = i3;
        iArr22[1] = i4;
        if (!z5) {
        }
        z6 = false;
        if (this.C[0] != a.WRAP_CONTENT) {
        }
        boolean z152222 = !this.z.d();
        if (this.f811a != 2) {
        }
        if (this.f812b == 2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0311 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(a.d.a.e eVar, boolean z, a.d.a.h hVar, a.d.a.h hVar2, a aVar, boolean z2, c cVar, c cVar2, int i, int i2, int i3, int i4, float f, boolean z3, boolean z4, int i5, int i6, int i7, float f2, boolean z5) {
        int i8;
        boolean z6;
        int i9;
        a.d.a.h hVar3;
        int i10;
        int i11;
        int i12;
        a.d.a.h a2;
        a.d.a.h a3;
        int i13;
        a.d.a.h hVar4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        a.d.a.h hVar5;
        int i19;
        boolean z7;
        a.d.a.h hVar6;
        boolean z8;
        int i20;
        boolean z9;
        a.d.a.h hVar7;
        a.d.a.h hVar8;
        a.d.a.h hVar9;
        boolean z10;
        boolean z11;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z12;
        a.d.a.h a4 = eVar.a(cVar);
        a.d.a.h a5 = eVar.a(cVar2);
        a.d.a.h a6 = eVar.a(cVar.d);
        a.d.a.h a7 = eVar.a(cVar2.d);
        if (eVar.g) {
            j jVar = cVar.f806a;
            if (jVar.f818b == 1 && cVar2.f806a.f818b == 1) {
                jVar.a(eVar);
                cVar2.f806a.a(eVar);
                if (z4 || !z) {
                    return;
                }
                eVar.b(hVar2, a5, 0, 6);
                return;
            }
        }
        boolean d = cVar.d();
        boolean d2 = cVar2.d();
        boolean d3 = this.z.d();
        int i25 = d ? 1 : 0;
        if (d2) {
            i25++;
        }
        if (d3) {
            i25++;
        }
        int i26 = i25;
        int i27 = z3 ? 3 : i5;
        int ordinal = aVar.ordinal();
        if (ordinal != 0) {
            i8 = i26;
            if (ordinal != 1 && ordinal == 2 && i27 != 4) {
                z6 = true;
                if (this.Y != 8) {
                    i9 = 0;
                    z6 = false;
                } else {
                    i9 = i2;
                }
                if (z5) {
                    if (!d && !d2 && !d3) {
                        eVar.a(a4, i);
                    } else if (d && !d2) {
                        hVar3 = a7;
                        eVar.a(a4, a6, cVar.b(), 6);
                        if (!z6) {
                            if (z2) {
                                eVar.a(a5, a4, 0, 3);
                                if (i3 > 0) {
                                    eVar.b(a5, a4, i3, 6);
                                }
                                if (i4 < Integer.MAX_VALUE) {
                                    eVar.c(a5, a4, i4, 6);
                                }
                            } else {
                                eVar.a(a5, a4, i9, 6);
                            }
                            i19 = i7;
                            z7 = z6;
                            i15 = i27;
                            hVar4 = a6;
                            i14 = i8;
                            hVar5 = hVar3;
                            i16 = i6;
                        } else {
                            if (i6 == -2) {
                                i11 = i7;
                                i10 = i9;
                            } else {
                                i10 = i6;
                                i11 = i7;
                            }
                            if (i11 == -2) {
                                i11 = i9;
                            }
                            if (i10 > 0) {
                                eVar.b(a5, a4, i10, 6);
                                i9 = Math.max(i9, i10);
                            }
                            if (i11 > 0) {
                                eVar.c(a5, a4, i11, 6);
                                i9 = Math.min(i9, i11);
                            }
                            if (i27 != 1) {
                                i12 = i10;
                                if (i27 == 2) {
                                    c.EnumC0004c enumC0004c = cVar.c;
                                    if (enumC0004c != c.EnumC0004c.TOP && enumC0004c != c.EnumC0004c.BOTTOM) {
                                        a2 = eVar.a(this.D.a(c.EnumC0004c.LEFT));
                                        a3 = eVar.a(this.D.a(c.EnumC0004c.RIGHT));
                                    } else {
                                        a2 = eVar.a(this.D.a(c.EnumC0004c.TOP));
                                        a3 = eVar.a(this.D.a(c.EnumC0004c.BOTTOM));
                                    }
                                    a.d.a.h hVar10 = a3;
                                    a.d.a.b b2 = eVar.b();
                                    i13 = i9;
                                    hVar4 = a6;
                                    i14 = i8;
                                    i15 = i27;
                                    i16 = i12;
                                    i17 = 2;
                                    i18 = i11;
                                    hVar5 = hVar3;
                                    b2.a(a5, a4, hVar10, a2, f2);
                                    eVar.a(b2);
                                    z6 = false;
                                    if (z6) {
                                    }
                                    i19 = i18;
                                    z7 = z6;
                                }
                                i13 = i9;
                                i15 = i27;
                                i18 = i11;
                                hVar4 = a6;
                                i14 = i8;
                                hVar5 = hVar3;
                                i17 = 2;
                                i16 = i12;
                                if (z6) {
                                }
                                i19 = i18;
                                z7 = z6;
                            } else if (z) {
                                eVar.a(a5, a4, i9, 6);
                                i13 = i9;
                                i15 = i27;
                                i18 = i11;
                                hVar4 = a6;
                                i14 = i8;
                                hVar5 = hVar3;
                                i17 = 2;
                                i16 = i10;
                                if (z6 || i14 == i17 || z3) {
                                    i19 = i18;
                                    z7 = z6;
                                } else {
                                    int max = Math.max(i16, i13);
                                    i19 = i18;
                                    if (i19 > 0) {
                                        max = Math.min(i19, max);
                                    }
                                    eVar.a(a5, a4, max, 6);
                                    z7 = false;
                                }
                            } else {
                                if (z4) {
                                    i12 = i10;
                                    eVar.a(a5, a4, i9, 4);
                                } else {
                                    i12 = i10;
                                    eVar.a(a5, a4, i9, 1);
                                }
                                i13 = i9;
                                i15 = i27;
                                i18 = i11;
                                hVar4 = a6;
                                i14 = i8;
                                hVar5 = hVar3;
                                i17 = 2;
                                i16 = i12;
                                if (z6) {
                                }
                                i19 = i18;
                                z7 = z6;
                            }
                        }
                        if (z5 || z4) {
                            if (i14 < 2 || !z) {
                                return;
                            }
                            eVar.b(a4, hVar, 0, 6);
                            eVar.b(hVar2, a5, 0, 6);
                            return;
                        }
                        if (d || d2 || d3) {
                            if (!d || d2) {
                                if (d || !d2) {
                                    a.d.a.h hVar11 = hVar5;
                                    if (d && d2) {
                                        if (z7) {
                                            if (z && i3 == 0) {
                                                eVar.b(a5, a4, 0, 6);
                                            }
                                            int i28 = i15;
                                            if (i28 == 0) {
                                                if (i19 > 0 || i16 > 0) {
                                                    i24 = 4;
                                                    z12 = true;
                                                } else {
                                                    i24 = 6;
                                                    z12 = false;
                                                }
                                                hVar6 = hVar4;
                                                eVar.a(a4, hVar6, cVar.b(), i24);
                                                eVar.a(a5, hVar11, -cVar2.b(), i24);
                                                z8 = i19 > 0 || i16 > 0;
                                                z9 = z12;
                                                i20 = 5;
                                            } else {
                                                hVar6 = hVar4;
                                                if (i28 == 1) {
                                                    z8 = true;
                                                    i20 = 6;
                                                    z9 = true;
                                                } else if (i28 == 3) {
                                                    int i29 = (z3 || this.n == -1 || i19 > 0) ? 4 : 6;
                                                    eVar.a(a4, hVar6, cVar.b(), i29);
                                                    eVar.a(a5, hVar11, -cVar2.b(), i29);
                                                    z8 = true;
                                                    i20 = 5;
                                                    z9 = true;
                                                    if (z8) {
                                                        hVar8 = hVar11;
                                                        hVar7 = hVar6;
                                                        z11 = true;
                                                        hVar9 = a5;
                                                        eVar.a(a4, hVar6, cVar.b(), f, hVar11, a5, cVar2.b(), i20);
                                                        boolean z13 = cVar.d.f807b instanceof a.d.a.i.a;
                                                        boolean z14 = cVar2.d.f807b instanceof a.d.a.i.a;
                                                        if (z13 && !z14) {
                                                            z11 = z;
                                                            z10 = true;
                                                            i21 = 6;
                                                            i22 = 5;
                                                            if (z9) {
                                                            }
                                                            if (!z7) {
                                                                eVar.b(a4, hVar7, cVar.b(), i22);
                                                                if (!z7) {
                                                                    eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                                                    i23 = 0;
                                                                    if (z) {
                                                                    }
                                                                    if (z) {
                                                                    }
                                                                }
                                                                eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                                                i23 = 0;
                                                                if (z) {
                                                                }
                                                                if (z) {
                                                                }
                                                            }
                                                            eVar.b(a4, hVar7, cVar.b(), i22);
                                                            if (!z7) {
                                                            }
                                                            eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                                            i23 = 0;
                                                            if (z) {
                                                            }
                                                            if (z) {
                                                            }
                                                        } else if (!z13 && z14) {
                                                            z10 = z;
                                                            i21 = 5;
                                                            i22 = 6;
                                                            if (z9) {
                                                                i21 = 6;
                                                                i22 = 6;
                                                            }
                                                            if ((!z7 && z11) || z9) {
                                                                eVar.b(a4, hVar7, cVar.b(), i22);
                                                            }
                                                            if ((!z7 && z10) || z9) {
                                                                eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                                            }
                                                            i23 = 0;
                                                            if (z) {
                                                                eVar.b(a4, hVar, 0, 6);
                                                            }
                                                            if (z) {
                                                                return;
                                                            }
                                                            eVar.b(hVar2, hVar9, i23, 6);
                                                            return;
                                                        }
                                                    } else {
                                                        hVar7 = hVar6;
                                                        hVar8 = hVar11;
                                                        hVar9 = a5;
                                                    }
                                                    z10 = z;
                                                    z11 = z10;
                                                    i21 = 5;
                                                    i22 = 5;
                                                    if (z9) {
                                                    }
                                                    if (!z7) {
                                                    }
                                                    eVar.b(a4, hVar7, cVar.b(), i22);
                                                    if (!z7) {
                                                    }
                                                    eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                                    i23 = 0;
                                                    if (z) {
                                                    }
                                                    if (z) {
                                                    }
                                                } else {
                                                    z8 = false;
                                                }
                                            }
                                            if (z8) {
                                            }
                                            z10 = z;
                                            z11 = z10;
                                            i21 = 5;
                                            i22 = 5;
                                            if (z9) {
                                            }
                                            if (!z7) {
                                            }
                                            eVar.b(a4, hVar7, cVar.b(), i22);
                                            if (!z7) {
                                            }
                                            eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                            i23 = 0;
                                            if (z) {
                                            }
                                            if (z) {
                                            }
                                        } else {
                                            hVar6 = hVar4;
                                            z8 = true;
                                        }
                                        i20 = 5;
                                        z9 = false;
                                        if (z8) {
                                        }
                                        z10 = z;
                                        z11 = z10;
                                        i21 = 5;
                                        i22 = 5;
                                        if (z9) {
                                        }
                                        if (!z7) {
                                        }
                                        eVar.b(a4, hVar7, cVar.b(), i22);
                                        if (!z7) {
                                        }
                                        eVar.c(hVar9, hVar8, -cVar2.b(), i21);
                                        i23 = 0;
                                        if (z) {
                                        }
                                        if (z) {
                                        }
                                    }
                                } else {
                                    eVar.a(a5, hVar5, -cVar2.b(), 6);
                                    if (z) {
                                        eVar.b(a4, hVar, 0, 5);
                                    }
                                }
                            } else if (z) {
                                eVar.b(hVar2, a5, 0, 5);
                            }
                        } else if (z) {
                            eVar.b(hVar2, a5, 0, 5);
                        }
                        hVar9 = a5;
                        i23 = 0;
                        if (z) {
                        }
                    }
                }
                hVar3 = a7;
                if (!z6) {
                }
                if (z5) {
                }
                if (i14 < 2) {
                    return;
                }
                return;
            }
        } else {
            i8 = i26;
        }
        z6 = false;
        if (this.Y != 8) {
        }
        if (z5) {
        }
        hVar3 = a7;
        if (!z6) {
        }
        if (z5) {
        }
        if (i14 < 2) {
        }
    }
}
