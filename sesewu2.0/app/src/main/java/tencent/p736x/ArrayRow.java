package tencent.p736x;

import java.util.ArrayList;
import tencent.p736x.LinearSystem;
import tencent.p736x.SolverVariable;

/* renamed from: tencent.x.b */
/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.AbstractC6318a {

    /* renamed from: d */
    public AbstractC6316a f24024d;

    /* renamed from: a */
    public SolverVariable f24021a = null;

    /* renamed from: b */
    public float f24022b = 0.0f;

    /* renamed from: c */
    public ArrayList<SolverVariable> f24023c = new ArrayList<>();

    /* renamed from: e */
    public boolean f24025e = false;

    /* compiled from: ArrayRow.java */
    /* renamed from: tencent.x.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC6316a {
        /* renamed from: a */
        float mo1659a(int i);

        /* renamed from: b */
        void mo1658b(SolverVariable gVar, float f, boolean z);

        /* renamed from: c */
        float mo1657c(SolverVariable gVar);

        void clear();

        /* renamed from: d */
        boolean mo1656d(SolverVariable gVar);

        /* renamed from: e */
        int mo1655e();

        /* renamed from: f */
        float mo1654f(ArrayRow bVar, boolean z);

        /* renamed from: g */
        void mo1653g(SolverVariable gVar, float f);

        /* renamed from: h */
        float mo1652h(SolverVariable gVar, boolean z);

        /* renamed from: i */
        SolverVariable mo1651i(int i);

        /* renamed from: j */
        void mo1650j(float f);

        /* renamed from: k */
        void mo1649k();
    }

    public ArrayRow() {
    }

    @Override // tencent.p736x.LinearSystem.AbstractC6318a
    /* renamed from: a */
    public void mo1669a(SolverVariable gVar) {
        float f;
        int i = gVar.f24060d;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
            this.f24024d.mo1653g(gVar, f);
        }
        f = 1.0f;
        this.f24024d.mo1653g(gVar, f);
    }

    @Override // tencent.p736x.LinearSystem.AbstractC6318a
    /* renamed from: b */
    public SolverVariable mo1668b(LinearSystem dVar, boolean[] zArr) {
        return m1694i(zArr, null);
    }

    /* renamed from: c */
    public ArrayRow m1700c(LinearSystem dVar, int i) {
        this.f24024d.mo1653g(dVar.m1681k(i, "ep"), 1.0f);
        this.f24024d.mo1653g(dVar.m1681k(i, "em"), -1.0f);
        return this;
    }

    @Override // tencent.p736x.LinearSystem.AbstractC6318a
    public void clear() {
        this.f24024d.clear();
        this.f24021a = null;
        this.f24022b = 0.0f;
    }

    /* renamed from: d */
    public ArrayRow m1699d(SolverVariable gVar, SolverVariable gVar2, SolverVariable gVar3, SolverVariable gVar4, float f) {
        this.f24024d.mo1653g(gVar, -1.0f);
        this.f24024d.mo1653g(gVar2, 1.0f);
        this.f24024d.mo1653g(gVar3, f);
        this.f24024d.mo1653g(gVar4, -f);
        return this;
    }

    /* renamed from: e */
    public ArrayRow m1698e(SolverVariable gVar, SolverVariable gVar2, SolverVariable gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f24022b = i;
        }
        if (!z) {
            this.f24024d.mo1653g(gVar, -1.0f);
            this.f24024d.mo1653g(gVar2, 1.0f);
            this.f24024d.mo1653g(gVar3, 1.0f);
        } else {
            this.f24024d.mo1653g(gVar, 1.0f);
            this.f24024d.mo1653g(gVar2, -1.0f);
            this.f24024d.mo1653g(gVar3, -1.0f);
        }
        return this;
    }

    /* renamed from: f */
    public ArrayRow m1697f(SolverVariable gVar, SolverVariable gVar2, SolverVariable gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f24022b = i;
        }
        if (!z) {
            this.f24024d.mo1653g(gVar, -1.0f);
            this.f24024d.mo1653g(gVar2, 1.0f);
            this.f24024d.mo1653g(gVar3, -1.0f);
        } else {
            this.f24024d.mo1653g(gVar, 1.0f);
            this.f24024d.mo1653g(gVar2, -1.0f);
            this.f24024d.mo1653g(gVar3, 1.0f);
        }
        return this;
    }

    /* renamed from: g */
    public ArrayRow m1696g(SolverVariable gVar, SolverVariable gVar2, SolverVariable gVar3, SolverVariable gVar4, float f) {
        this.f24024d.mo1653g(gVar3, 0.5f);
        this.f24024d.mo1653g(gVar4, 0.5f);
        this.f24024d.mo1653g(gVar, -0.5f);
        this.f24024d.mo1653g(gVar2, -0.5f);
        this.f24022b = -f;
        return this;
    }

    /* renamed from: h */
    public final boolean m1695h(SolverVariable gVar) {
        return gVar.f24068l <= 1;
    }

    /* renamed from: i */
    public final SolverVariable m1694i(boolean[] zArr, SolverVariable gVar) {
        SolverVariable.EnumC6323a aVar;
        int e = this.f24024d.mo1655e();
        SolverVariable gVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < e; i++) {
            float a = this.f24024d.mo1659a(i);
            if (a < 0.0f) {
                SolverVariable i2 = this.f24024d.mo1651i(i);
                if ((zArr == null || !zArr[i2.f24058b]) && i2 != gVar && (((aVar = i2.f24065i) == SolverVariable.EnumC6323a.SLACK || aVar == SolverVariable.EnumC6323a.ERROR) && a < f)) {
                    f = a;
                    gVar2 = i2;
                }
            }
        }
        return gVar2;
    }

    /* renamed from: j */
    public void m1693j(SolverVariable gVar) {
        SolverVariable gVar2 = this.f24021a;
        if (gVar2 != null) {
            this.f24024d.mo1653g(gVar2, -1.0f);
            this.f24021a = null;
        }
        float h = this.f24024d.mo1652h(gVar, true) * (-1.0f);
        this.f24021a = gVar;
        if (h != 1.0f) {
            this.f24022b /= h;
            this.f24024d.mo1650j(h);
        }
    }

    /* renamed from: k */
    public void m1692k(SolverVariable gVar, boolean z) {
        if (gVar.f24062f) {
            float c = this.f24024d.mo1657c(gVar);
            this.f24022b = (gVar.f24061e * c) + this.f24022b;
            this.f24024d.mo1652h(gVar, z);
            if (z) {
                gVar.m1663b(this);
            }
        }
    }

    /* renamed from: l */
    public void mo1667l(ArrayRow bVar, boolean z) {
        float f = this.f24024d.mo1654f(bVar, z);
        this.f24022b = (bVar.f24022b * f) + this.f24022b;
        if (z) {
            bVar.f24021a.m1663b(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            tencent.x.g r0 = r10.f24021a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L16
        L7:
            java.lang.String r0 = ""
            java.lang.StringBuilder r0 = tencent.p583s1.outline.m3646T(r0)
            tencent.x.g r1 = r10.f24021a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L16:
            java.lang.String r1 = " = "
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
            float r1 = r10.f24022b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L34
            java.lang.StringBuilder r0 = tencent.p583s1.outline.m3646T(r0)
            float r1 = r10.f24022b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r4
            goto L35
        L34:
            r1 = r3
        L35:
            tencent.x.b$a r5 = r10.f24024d
            int r5 = r5.mo1655e()
        L3b:
            if (r3 >= r5) goto L9a
            tencent.x.b$a r6 = r10.f24024d
            tencent.x.g r6 = r6.mo1651i(r3)
            if (r6 != 0) goto L46
            goto L97
        L46:
            tencent.x.b$a r7 = r10.f24024d
            float r7 = r7.mo1659a(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L51
            goto L97
        L51:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L64
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L74
            java.lang.String r1 = "- "
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
            goto L73
        L64:
            if (r8 <= 0) goto L6d
            java.lang.String r1 = " + "
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
            goto L74
        L6d:
            java.lang.String r1 = " - "
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
        L73:
            float r7 = r7 * r9
        L74:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L7f
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r6)
            goto L96
        L7f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L96:
            r1 = r4
        L97:
            int r3 = r3 + 1
            goto L3b
        L9a:
            if (r1 != 0) goto La2
            java.lang.String r1 = "0.0"
            java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p736x.ArrayRow.toString():java.lang.String");
    }

    public ArrayRow(C6317c cVar) {
        this.f24024d = new ArrayLinkedVariables(this, cVar);
    }
}
