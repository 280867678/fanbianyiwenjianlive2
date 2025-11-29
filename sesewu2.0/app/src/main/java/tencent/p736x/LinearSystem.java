package tencent.p736x;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import tencent.p736x.SolverVariable;
import tencent.p767y.ConstraintAnchor;

/* renamed from: tencent.x.d */
/* loaded from: classes.dex */
public class LinearSystem {

    /* renamed from: o */
    public static int f24030o = 1000;

    /* renamed from: p */
    public static boolean f24031p = true;

    /* renamed from: q */
    public static long f24032q;

    /* renamed from: r */
    public static long f24033r;

    /* renamed from: b */
    public AbstractC6318a f24035b;

    /* renamed from: e */
    public ArrayRow[] f24038e;

    /* renamed from: k */
    public final C6317c f24044k;

    /* renamed from: n */
    public AbstractC6318a f24047n;

    /* renamed from: a */
    public int f24034a = 0;

    /* renamed from: c */
    public int f24036c = 32;

    /* renamed from: d */
    public int f24037d = 32;

    /* renamed from: f */
    public boolean f24039f = false;

    /* renamed from: g */
    public boolean[] f24040g = new boolean[32];

    /* renamed from: h */
    public int f24041h = 1;

    /* renamed from: i */
    public int f24042i = 0;

    /* renamed from: j */
    public int f24043j = 32;

    /* renamed from: l */
    public SolverVariable[] f24045l = new SolverVariable[f24030o];

    /* renamed from: m */
    public int f24046m = 0;

    /* compiled from: LinearSystem.java */
    /* renamed from: tencent.x.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC6318a {
        /* renamed from: a */
        void mo1669a(SolverVariable gVar);

        /* renamed from: b */
        SolverVariable mo1668b(LinearSystem dVar, boolean[] zArr);

        void clear();
    }

    /* compiled from: LinearSystem.java */
    /* renamed from: tencent.x.d$b */
    /* loaded from: classes.dex */
    public class C6319b extends ArrayRow {
        public C6319b(LinearSystem dVar, C6317c cVar) {
            this.f24024d = new SolverVariableValues(this, cVar);
        }
    }

    public LinearSystem() {
        this.f24038e = null;
        this.f24038e = new ArrayRow[32];
        m1673s();
        C6317c cVar = new C6317c();
        this.f24044k = cVar;
        this.f24035b = new PriorityGoalRow(cVar);
        if (f24031p) {
            this.f24047n = new C6319b(this, cVar);
        } else {
            this.f24047n = new ArrayRow(cVar);
        }
    }

    /* renamed from: a */
    public final SolverVariable m1691a(SolverVariable.EnumC6323a aVar, String str) {
        SolverVariable a = this.f24044k.f24028c.m1671a();
        if (a == null) {
            a = new SolverVariable(aVar);
            a.f24065i = aVar;
        } else {
            a.m1662c();
            a.f24065i = aVar;
        }
        int i = this.f24046m;
        int i2 = f24030o;
        if (i >= i2) {
            int i3 = i2 * 2;
            f24030o = i3;
            this.f24045l = (SolverVariable[]) Arrays.copyOf(this.f24045l, i3);
        }
        SolverVariable[] gVarArr = this.f24045l;
        int i4 = this.f24046m;
        this.f24046m = i4 + 1;
        gVarArr[i4] = a;
        return a;
    }

    /* renamed from: b */
    public void m1690b(SolverVariable gVar, SolverVariable gVar2, int i, float f, SolverVariable gVar3, SolverVariable gVar4, int i2, int i3) {
        ArrayRow m = m1679m();
        if (gVar2 == gVar3) {
            m.f24024d.mo1653g(gVar, 1.0f);
            m.f24024d.mo1653g(gVar4, 1.0f);
            m.f24024d.mo1653g(gVar2, -2.0f);
        } else if (f == 0.5f) {
            m.f24024d.mo1653g(gVar, 1.0f);
            m.f24024d.mo1653g(gVar2, -1.0f);
            m.f24024d.mo1653g(gVar3, -1.0f);
            m.f24024d.mo1653g(gVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                m.f24022b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            m.f24024d.mo1653g(gVar, -1.0f);
            m.f24024d.mo1653g(gVar2, 1.0f);
            m.f24022b = i;
        } else if (f >= 1.0f) {
            m.f24024d.mo1653g(gVar4, -1.0f);
            m.f24024d.mo1653g(gVar3, 1.0f);
            m.f24022b = -i2;
        } else {
            float f2 = 1.0f - f;
            m.f24024d.mo1653g(gVar, f2 * 1.0f);
            m.f24024d.mo1653g(gVar2, f2 * (-1.0f));
            m.f24024d.mo1653g(gVar3, (-1.0f) * f);
            m.f24024d.mo1653g(gVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                m.f24022b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            m.m1700c(this, i3);
        }
        m1689c(m);
    }

    /* renamed from: c */
    public void m1689c(ArrayRow bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        SolverVariable i;
        boolean z4;
        boolean z5;
        SolverVariable.EnumC6323a aVar = SolverVariable.EnumC6323a.UNRESTRICTED;
        boolean z6 = true;
        if (this.f24042i + 1 >= this.f24043j || this.f24041h + 1 >= this.f24037d) {
            m1676p();
        }
        if (!bVar.f24025e) {
            if (this.f24038e.length != 0) {
                boolean z7 = false;
                while (!z7) {
                    int e = bVar.f24024d.mo1655e();
                    for (int i2 = 0; i2 < e; i2++) {
                        SolverVariable i3 = bVar.f24024d.mo1651i(i2);
                        if (i3.f24059c != -1 || i3.f24062f) {
                            bVar.f24023c.add(i3);
                        }
                    }
                    if (bVar.f24023c.size() > 0) {
                        Iterator<SolverVariable> it = bVar.f24023c.iterator();
                        while (it.hasNext()) {
                            SolverVariable next = it.next();
                            if (next.f24062f) {
                                bVar.m1692k(next, true);
                            } else {
                                bVar.mo1667l(this.f24038e[next.f24059c], true);
                            }
                        }
                        bVar.f24023c.clear();
                    } else {
                        z7 = true;
                    }
                }
            }
            if (!(bVar.f24021a == null && bVar.f24022b == 0.0f && bVar.f24024d.mo1655e() == 0)) {
                float f = bVar.f24022b;
                if (f < 0.0f) {
                    bVar.f24022b = f * (-1.0f);
                    bVar.f24024d.mo1649k();
                }
                int e2 = bVar.f24024d.mo1655e();
                float f2 = 0.0f;
                float f3 = 0.0f;
                SolverVariable gVar = null;
                SolverVariable gVar2 = null;
                boolean z8 = false;
                boolean z9 = false;
                for (int i4 = 0; i4 < e2; i4++) {
                    float a = bVar.f24024d.mo1659a(i4);
                    SolverVariable i5 = bVar.f24024d.mo1651i(i4);
                    if (i5.f24065i == aVar) {
                        if (gVar == null) {
                            z5 = bVar.m1695h(i5);
                        } else if (f2 > a) {
                            z5 = bVar.m1695h(i5);
                        } else if (!z8 && bVar.m1695h(i5)) {
                            z8 = true;
                            f2 = a;
                            gVar = i5;
                        }
                        z8 = z5;
                        f2 = a;
                        gVar = i5;
                    } else if (gVar == null && a < 0.0f) {
                        if (gVar2 == null) {
                            z4 = bVar.m1695h(i5);
                        } else if (f3 > a) {
                            z4 = bVar.m1695h(i5);
                        } else if (!z9 && bVar.m1695h(i5)) {
                            z9 = true;
                            f3 = a;
                            gVar2 = i5;
                        }
                        z9 = z4;
                        f3 = a;
                        gVar2 = i5;
                    }
                }
                if (gVar == null) {
                    gVar = gVar2;
                }
                if (gVar == null) {
                    z2 = true;
                } else {
                    bVar.m1693j(gVar);
                    z2 = false;
                }
                if (bVar.f24024d.mo1655e() == 0) {
                    bVar.f24025e = true;
                }
                if (z2) {
                    if (this.f24041h + 1 >= this.f24037d) {
                        m1676p();
                    }
                    SolverVariable a2 = m1691a(SolverVariable.EnumC6323a.SLACK, null);
                    int i6 = this.f24034a + 1;
                    this.f24034a = i6;
                    this.f24041h++;
                    a2.f24058b = i6;
                    this.f24044k.f24029d[i6] = a2;
                    bVar.f24021a = a2;
                    m1683i(bVar);
                    ArrayRow bVar2 = (ArrayRow) this.f24047n;
                    Objects.requireNonNull(bVar2);
                    bVar2.f24021a = null;
                    bVar2.f24024d.clear();
                    for (int i7 = 0; i7 < bVar.f24024d.mo1655e(); i7++) {
                        bVar2.f24024d.mo1658b(bVar.f24024d.mo1651i(i7), bVar.f24024d.mo1659a(i7), true);
                    }
                    m1674r(this.f24047n);
                    if (a2.f24059c == -1) {
                        if (bVar.f24021a == a2 && (i = bVar.m1694i(null, a2)) != null) {
                            bVar.m1693j(i);
                        }
                        if (!bVar.f24025e) {
                            bVar.f24021a.m1660e(bVar);
                        }
                        this.f24042i--;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                SolverVariable gVar3 = bVar.f24021a;
                if (gVar3 == null || (gVar3.f24065i != aVar && bVar.f24022b < 0.0f)) {
                    z6 = false;
                }
                if (z6) {
                    z = z3;
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            z = false;
        }
        if (!z) {
            m1683i(bVar);
        }
    }

    /* renamed from: d */
    public ArrayRow m1688d(SolverVariable gVar, SolverVariable gVar2, int i, int i2) {
        if (i2 == 8 && gVar2.f24062f && gVar.f24059c == -1) {
            gVar.m1661d(this, gVar2.f24061e + i);
            return null;
        }
        ArrayRow m = m1679m();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            m.f24022b = i;
        }
        if (!z) {
            m.f24024d.mo1653g(gVar, -1.0f);
            m.f24024d.mo1653g(gVar2, 1.0f);
        } else {
            m.f24024d.mo1653g(gVar, 1.0f);
            m.f24024d.mo1653g(gVar2, -1.0f);
        }
        if (i2 != 8) {
            m.m1700c(this, i2);
        }
        m1689c(m);
        return m;
    }

    /* renamed from: e */
    public void m1687e(SolverVariable gVar, int i) {
        int i2 = gVar.f24059c;
        if (i2 == -1) {
            gVar.m1661d(this, i);
        } else if (i2 != -1) {
            ArrayRow bVar = this.f24038e[i2];
            if (bVar.f24025e) {
                bVar.f24022b = i;
            } else if (bVar.f24024d.mo1655e() == 0) {
                bVar.f24025e = true;
                bVar.f24022b = i;
            } else {
                ArrayRow m = m1679m();
                if (i < 0) {
                    m.f24022b = i * (-1);
                    m.f24024d.mo1653g(gVar, 1.0f);
                } else {
                    m.f24022b = i;
                    m.f24024d.mo1653g(gVar, -1.0f);
                }
                m1689c(m);
            }
        } else {
            ArrayRow m2 = m1679m();
            m2.f24021a = gVar;
            float f = i;
            gVar.f24061e = f;
            m2.f24022b = f;
            m2.f24025e = true;
            m1689c(m2);
        }
    }

    /* renamed from: f */
    public void m1686f(SolverVariable gVar, SolverVariable gVar2, int i, int i2) {
        ArrayRow m = m1679m();
        SolverVariable n = m1678n();
        n.f24060d = 0;
        m.m1698e(gVar, gVar2, n, i);
        if (i2 != 8) {
            m.f24024d.mo1653g(m1681k(i2, null), (int) (m.f24024d.mo1657c(n) * (-1.0f)));
        }
        m1689c(m);
    }

    /* renamed from: g */
    public void m1685g(SolverVariable gVar, SolverVariable gVar2, int i, int i2) {
        ArrayRow m = m1679m();
        SolverVariable n = m1678n();
        n.f24060d = 0;
        m.m1697f(gVar, gVar2, n, i);
        if (i2 != 8) {
            m.f24024d.mo1653g(m1681k(i2, null), (int) (m.f24024d.mo1657c(n) * (-1.0f)));
        }
        m1689c(m);
    }

    /* renamed from: h */
    public void m1684h(SolverVariable gVar, SolverVariable gVar2, SolverVariable gVar3, SolverVariable gVar4, float f, int i) {
        ArrayRow m = m1679m();
        m.m1699d(gVar, gVar2, gVar3, gVar4, f);
        if (i != 8) {
            m.m1700c(this, i);
        }
        m1689c(m);
    }

    /* renamed from: i */
    public final void m1683i(ArrayRow bVar) {
        if (f24031p) {
            ArrayRow[] bVarArr = this.f24038e;
            int i = this.f24042i;
            if (bVarArr[i] != null) {
                this.f24044k.f24026a.m1670b(bVarArr[i]);
            }
        } else {
            ArrayRow[] bVarArr2 = this.f24038e;
            int i2 = this.f24042i;
            if (bVarArr2[i2] != null) {
                this.f24044k.f24027b.m1670b(bVarArr2[i2]);
            }
        }
        ArrayRow[] bVarArr3 = this.f24038e;
        int i3 = this.f24042i;
        bVarArr3[i3] = bVar;
        SolverVariable gVar = bVar.f24021a;
        gVar.f24059c = i3;
        this.f24042i = i3 + 1;
        gVar.m1660e(bVar);
    }

    /* renamed from: j */
    public final void m1682j() {
        for (int i = 0; i < this.f24042i; i++) {
            ArrayRow bVar = this.f24038e[i];
            bVar.f24021a.f24061e = bVar.f24022b;
        }
    }

    /* renamed from: k */
    public SolverVariable m1681k(int i, String str) {
        if (this.f24041h + 1 >= this.f24037d) {
            m1676p();
        }
        SolverVariable a = m1691a(SolverVariable.EnumC6323a.ERROR, str);
        int i2 = this.f24034a + 1;
        this.f24034a = i2;
        this.f24041h++;
        a.f24058b = i2;
        a.f24060d = i;
        this.f24044k.f24029d[i2] = a;
        this.f24035b.mo1669a(a);
        return a;
    }

    /* renamed from: l */
    public SolverVariable m1680l(Object obj) {
        SolverVariable gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f24041h + 1 >= this.f24037d) {
            m1676p();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor cVar = (ConstraintAnchor) obj;
            gVar = cVar.f25638g;
            if (gVar == null) {
                cVar.m1175i();
                gVar = cVar.f25638g;
            }
            int i = gVar.f24058b;
            if (i == -1 || i > this.f24034a || this.f24044k.f24029d[i] == null) {
                if (i != -1) {
                    gVar.m1662c();
                }
                int i2 = this.f24034a + 1;
                this.f24034a = i2;
                this.f24041h++;
                gVar.f24058b = i2;
                gVar.f24065i = SolverVariable.EnumC6323a.UNRESTRICTED;
                this.f24044k.f24029d[i2] = gVar;
            }
        }
        return gVar;
    }

    /* renamed from: m */
    public ArrayRow m1679m() {
        ArrayRow bVar;
        if (f24031p) {
            bVar = this.f24044k.f24026a.m1671a();
            if (bVar == null) {
                bVar = new C6319b(this, this.f24044k);
                f24033r++;
            } else {
                bVar.f24021a = null;
                bVar.f24024d.clear();
                bVar.f24022b = 0.0f;
                bVar.f24025e = false;
            }
        } else {
            bVar = this.f24044k.f24027b.m1671a();
            if (bVar == null) {
                bVar = new ArrayRow(this.f24044k);
                f24032q++;
            } else {
                bVar.f24021a = null;
                bVar.f24024d.clear();
                bVar.f24022b = 0.0f;
                bVar.f24025e = false;
            }
        }
        SolverVariable.f24056m++;
        return bVar;
    }

    /* renamed from: n */
    public SolverVariable m1678n() {
        if (this.f24041h + 1 >= this.f24037d) {
            m1676p();
        }
        SolverVariable a = m1691a(SolverVariable.EnumC6323a.SLACK, null);
        int i = this.f24034a + 1;
        this.f24034a = i;
        this.f24041h++;
        a.f24058b = i;
        this.f24044k.f24029d[i] = a;
        return a;
    }

    /* renamed from: o */
    public int m1677o(Object obj) {
        SolverVariable gVar = ((ConstraintAnchor) obj).f25638g;
        if (gVar != null) {
            return (int) (gVar.f24061e + 0.5f);
        }
        return 0;
    }

    /* renamed from: p */
    public final void m1676p() {
        int i = this.f24036c * 2;
        this.f24036c = i;
        this.f24038e = (ArrayRow[]) Arrays.copyOf(this.f24038e, i);
        C6317c cVar = this.f24044k;
        cVar.f24029d = (SolverVariable[]) Arrays.copyOf(cVar.f24029d, this.f24036c);
        int i2 = this.f24036c;
        this.f24040g = new boolean[i2];
        this.f24037d = i2;
        this.f24043j = i2;
    }

    /* renamed from: q */
    public void m1675q(AbstractC6318a aVar) {
        float f;
        int i;
        boolean z;
        SolverVariable.EnumC6323a aVar2 = SolverVariable.EnumC6323a.UNRESTRICTED;
        int i2 = 0;
        while (true) {
            f = 0.0f;
            i = 1;
            if (i2 >= this.f24042i) {
                z = false;
                break;
            }
            ArrayRow[] bVarArr = this.f24038e;
            if (bVarArr[i2].f24021a.f24065i != aVar2 && bVarArr[i2].f24022b < 0.0f) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                i3 += i;
                float f2 = Float.MAX_VALUE;
                int i4 = -1;
                int i5 = -1;
                int i6 = 0;
                int i7 = 0;
                while (i6 < this.f24042i) {
                    ArrayRow bVar = this.f24038e[i6];
                    if (bVar.f24021a.f24065i != aVar2 && !bVar.f24025e && bVar.f24022b < f) {
                        int i8 = i;
                        while (i8 < this.f24041h) {
                            SolverVariable gVar = this.f24044k.f24029d[i8];
                            float c = bVar.f24024d.mo1657c(gVar);
                            if (c > f) {
                                for (int i9 = 0; i9 < 9; i9++) {
                                    float f3 = gVar.f24063g[i9] / c;
                                    if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                        i7 = i9;
                                        f2 = f3;
                                        i4 = i6;
                                        i5 = i8;
                                    }
                                }
                            }
                            i8++;
                            f = 0.0f;
                        }
                    }
                    i6++;
                    f = 0.0f;
                    i = 1;
                }
                if (i4 != -1) {
                    ArrayRow bVar2 = this.f24038e[i4];
                    bVar2.f24021a.f24059c = -1;
                    bVar2.m1693j(this.f24044k.f24029d[i5]);
                    SolverVariable gVar2 = bVar2.f24021a;
                    gVar2.f24059c = i4;
                    gVar2.m1660e(bVar2);
                } else {
                    z2 = true;
                }
                if (i3 > this.f24041h / 2) {
                    z2 = true;
                }
                f = 0.0f;
                i = 1;
            }
        }
        m1674r(aVar);
        m1682j();
    }

    /* renamed from: r */
    public final int m1674r(AbstractC6318a aVar) {
        for (int i = 0; i < this.f24041h; i++) {
            this.f24040g[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.f24041h * 2) {
                return i2;
            }
            SolverVariable gVar = ((ArrayRow) aVar).f24021a;
            if (gVar != null) {
                this.f24040g[gVar.f24058b] = true;
            }
            SolverVariable b = aVar.mo1668b(this, this.f24040g);
            if (b != null) {
                boolean[] zArr = this.f24040g;
                int i3 = b.f24058b;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (b != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.f24042i; i5++) {
                    ArrayRow bVar = this.f24038e[i5];
                    if (bVar.f24021a.f24065i != SolverVariable.EnumC6323a.UNRESTRICTED && !bVar.f24025e && bVar.f24024d.mo1656d(b)) {
                        float c = bVar.f24024d.mo1657c(b);
                        if (c < 0.0f) {
                            float f2 = (-bVar.f24022b) / c;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    ArrayRow bVar2 = this.f24038e[i4];
                    bVar2.f24021a.f24059c = -1;
                    bVar2.m1693j(b);
                    SolverVariable gVar2 = bVar2.f24021a;
                    gVar2.f24059c = i4;
                    gVar2.m1660e(bVar2);
                }
            } else {
                z = true;
            }
        }
        return i2;
    }

    /* renamed from: s */
    public final void m1673s() {
        int i = 0;
        if (f24031p) {
            while (true) {
                ArrayRow[] bVarArr = this.f24038e;
                if (i < bVarArr.length) {
                    ArrayRow bVar = bVarArr[i];
                    if (bVar != null) {
                        this.f24044k.f24026a.m1670b(bVar);
                    }
                    this.f24038e[i] = null;
                    i++;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                ArrayRow[] bVarArr2 = this.f24038e;
                if (i < bVarArr2.length) {
                    ArrayRow bVar2 = bVarArr2[i];
                    if (bVar2 != null) {
                        this.f24044k.f24027b.m1670b(bVar2);
                    }
                    this.f24038e[i] = null;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: t */
    public void m1672t() {
        C6317c cVar;
        int i = 0;
        while (true) {
            cVar = this.f24044k;
            SolverVariable[] gVarArr = cVar.f24029d;
            if (i >= gVarArr.length) {
                break;
            }
            SolverVariable gVar = gVarArr[i];
            if (gVar != null) {
                gVar.m1662c();
            }
            i++;
        }
        C6320e<SolverVariable> eVar = cVar.f24028c;
        SolverVariable[] gVarArr2 = this.f24045l;
        int i2 = this.f24046m;
        Objects.requireNonNull(eVar);
        if (i2 > gVarArr2.length) {
            i2 = gVarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            SolverVariable gVar2 = gVarArr2[i3];
            int i4 = eVar.f24049b;
            Object[] objArr = eVar.f24048a;
            if (i4 < objArr.length) {
                objArr[i4] = gVar2;
                eVar.f24049b = i4 + 1;
            }
        }
        this.f24046m = 0;
        Arrays.fill(this.f24044k.f24029d, (Object) null);
        this.f24034a = 0;
        this.f24035b.clear();
        this.f24041h = 1;
        for (int i5 = 0; i5 < this.f24042i; i5++) {
            Objects.requireNonNull(this.f24038e[i5]);
        }
        m1673s();
        this.f24042i = 0;
        if (f24031p) {
            this.f24047n = new C6319b(this, this.f24044k);
        } else {
            this.f24047n = new ArrayRow(this.f24044k);
        }
    }
}
