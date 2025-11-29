package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.e */
/* loaded from: classes.dex */
public class LinearSystem {

    /* renamed from: a */
    public static final boolean f1962a = false;

    /* renamed from: h */
    public static Metrics f1963h = null;

    /* renamed from: i */
    private static final boolean f1964i = false;

    /* renamed from: j */
    private static int f1965j = 1000;

    /* renamed from: c */
    ArrayRow[] f1967c;

    /* renamed from: n */
    private int f1975n;

    /* renamed from: o */
    private boolean[] f1976o;

    /* renamed from: p */
    private int f1977p;

    /* renamed from: s */
    private ArrayRow[] f1980s;

    /* renamed from: b */
    int f1966b = 0;

    /* renamed from: k */
    private HashMap<String, SolverVariable> f1972k = null;

    /* renamed from: m */
    private int f1974m = 32;

    /* renamed from: d */
    public boolean f1968d = false;

    /* renamed from: e */
    int f1969e = 1;

    /* renamed from: f */
    int f1970f = 0;

    /* renamed from: q */
    private SolverVariable[] f1978q = new SolverVariable[f1965j];

    /* renamed from: r */
    private int f1979r = 0;

    /* renamed from: g */
    final Cache f1971g = new Cache();

    /* renamed from: l */
    private AbstractC0302a f1973l = new GoalRow(this.f1971g);

    /* renamed from: t */
    private final AbstractC0302a f1981t = new ArrayRow(this.f1971g);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* renamed from: androidx.constraintlayout.solver.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0302a {
        /* renamed from: a */
        SolverVariable mo37055a(LinearSystem eVar, boolean[] zArr);

        /* renamed from: a */
        void mo37056a(AbstractC0302a aVar);

        /* renamed from: d */
        void mo37054d(SolverVariable solverVariable);

        /* renamed from: f */
        boolean mo37053f();

        /* renamed from: g */
        void mo37052g();

        /* renamed from: h */
        SolverVariable mo37051h();
    }

    /* renamed from: c */
    private String m37077c(int i) {
        return i == 1 ? "LOW" : i == 2 ? "MEDIUM" : i == 3 ? "HIGH" : i == 4 ? "HIGHEST" : i == 5 ? "EQUALITY" : i == 6 ? "FIXED" : "NONE";
    }

    public LinearSystem() {
        int i = this.f1974m;
        this.f1975n = i;
        this.f1967c = null;
        this.f1976o = new boolean[i];
        this.f1977p = i;
        this.f1980s = new ArrayRow[i];
        this.f1967c = new ArrayRow[i];
        m37060p();
    }

    /* renamed from: a */
    public void m37093a(Metrics fVar) {
        f1963h = fVar;
    }

    /* renamed from: a */
    public static Metrics m37111a() {
        return f1963h;
    }

    /* renamed from: o */
    private void m37061o() {
        this.f1974m *= 2;
        this.f1967c = (ArrayRow[]) Arrays.copyOf(this.f1967c, this.f1974m);
        Cache cVar = this.f1971g;
        cVar.f1961c = (SolverVariable[]) Arrays.copyOf(cVar.f1961c, this.f1974m);
        int i = this.f1974m;
        this.f1976o = new boolean[i];
        this.f1975n = i;
        this.f1977p = i;
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1989d++;
            Metrics fVar2 = f1963h;
            fVar2.f2001p = Math.max(fVar2.f2001p, this.f1974m);
            Metrics fVar3 = f1963h;
            fVar3.f1985D = fVar3.f2001p;
        }
    }

    /* renamed from: p */
    private void m37060p() {
        int i = 0;
        while (true) {
            ArrayRow[] bVarArr = this.f1967c;
            if (i < bVarArr.length) {
                ArrayRow bVar = bVarArr[i];
                if (bVar != null) {
                    this.f1971g.f1959a.mo37048a(bVar);
                }
                this.f1967c[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m37088b() {
        for (int i = 0; i < this.f1971g.f1961c.length; i++) {
            SolverVariable solverVariable = this.f1971g.f1961c[i];
            if (solverVariable != null) {
                solverVariable.m37155d();
            }
        }
        this.f1971g.f1960b.mo37047a(this.f1978q, this.f1979r);
        this.f1979r = 0;
        Arrays.fill(this.f1971g.f1961c, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f1972k;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f1966b = 0;
        this.f1973l.mo37052g();
        this.f1969e = 1;
        for (int i2 = 0; i2 < this.f1970f; i2++) {
            this.f1967c[i2].f1956c = false;
        }
        m37060p();
        this.f1970f = 0;
    }

    /* renamed from: a */
    public SolverVariable m37091a(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f1969e + 1 >= this.f1975n) {
            m37061o();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.m37032b();
            if (solverVariable == null) {
                constraintAnchor.m37043a(this.f1971g);
                solverVariable = constraintAnchor.m37032b();
            }
            if (solverVariable.f1926i == -1 || solverVariable.f1926i > this.f1966b || this.f1971g.f1961c[solverVariable.f1926i] == null) {
                if (solverVariable.f1926i != -1) {
                    solverVariable.m37155d();
                }
                this.f1966b++;
                this.f1969e++;
                solverVariable.f1926i = this.f1966b;
                solverVariable.f1931o = SolverVariable.Type.UNRESTRICTED;
                this.f1971g.f1961c[this.f1966b] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: c */
    public ArrayRow m37078c() {
        ArrayRow a = this.f1971g.f1959a.mo37049a();
        if (a == null) {
            a = new ArrayRow(this.f1971g);
        } else {
            a.m37116c();
        }
        SolverVariable.m37164a();
        return a;
    }

    /* renamed from: d */
    public SolverVariable m37073d() {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1999n++;
        }
        if (this.f1969e + 1 >= this.f1975n) {
            m37061o();
        }
        SolverVariable a = m37108a(SolverVariable.Type.SLACK, (String) null);
        this.f1966b++;
        this.f1969e++;
        a.f1926i = this.f1966b;
        this.f1971g.f1961c[this.f1966b] = a;
        return a;
    }

    /* renamed from: e */
    public SolverVariable m37071e() {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f2000o++;
        }
        if (this.f1969e + 1 >= this.f1975n) {
            m37061o();
        }
        SolverVariable a = m37108a(SolverVariable.Type.SLACK, (String) null);
        this.f1966b++;
        this.f1969e++;
        a.f1926i = this.f1966b;
        this.f1971g.f1961c[this.f1966b] = a;
        return a;
    }

    /* renamed from: b */
    private void m37083b(ArrayRow bVar) {
        bVar.m37122a(this, 0);
    }

    /* renamed from: a */
    private void m37100a(ArrayRow bVar, int i) {
        m37099a(bVar, i, 0);
    }

    /* renamed from: a */
    void m37099a(ArrayRow bVar, int i, int i2) {
        bVar.m37114c(m37109a(i2, (String) null), i);
    }

    /* renamed from: b */
    private SolverVariable m37079b(String str, SolverVariable.Type type) {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1997l++;
        }
        if (this.f1969e + 1 >= this.f1975n) {
            m37061o();
        }
        SolverVariable a = m37108a(type, (String) null);
        a.m37161a(str);
        this.f1966b++;
        this.f1969e++;
        a.f1926i = this.f1966b;
        if (this.f1972k == null) {
            this.f1972k = new HashMap<>();
        }
        this.f1972k.put(str, a);
        this.f1971g.f1961c[this.f1966b] = a;
        return a;
    }

    /* renamed from: a */
    public SolverVariable m37109a(int i, String str) {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1998m++;
        }
        if (this.f1969e + 1 >= this.f1975n) {
            m37061o();
        }
        SolverVariable a = m37108a(SolverVariable.Type.ERROR, str);
        this.f1966b++;
        this.f1969e++;
        a.f1926i = this.f1966b;
        a.f1928k = i;
        this.f1971g.f1961c[this.f1966b] = a;
        this.f1973l.mo37054d(a);
        return a;
    }

    /* renamed from: a */
    private SolverVariable m37108a(SolverVariable.Type type, String str) {
        SolverVariable a = this.f1971g.f1960b.mo37049a();
        if (a == null) {
            a = new SolverVariable(type, str);
            a.m37163a(type, str);
        } else {
            a.m37155d();
            a.m37163a(type, str);
        }
        int i = this.f1979r;
        int i2 = f1965j;
        if (i >= i2) {
            f1965j = i2 * 2;
            this.f1978q = (SolverVariable[]) Arrays.copyOf(this.f1978q, f1965j);
        }
        SolverVariable[] solverVariableArr = this.f1978q;
        int i3 = this.f1979r;
        this.f1979r = i3 + 1;
        solverVariableArr[i3] = a;
        return a;
    }

    /* renamed from: f */
    AbstractC0302a m37070f() {
        return this.f1973l;
    }

    /* renamed from: a */
    ArrayRow m37110a(int i) {
        return this.f1967c[i];
    }

    /* renamed from: a */
    float m37090a(String str) {
        SolverVariable a = m37089a(str, SolverVariable.Type.UNRESTRICTED);
        if (a == null) {
            return 0.0f;
        }
        return a.f1929l;
    }

    /* renamed from: b */
    public int m37080b(Object obj) {
        SolverVariable b = ((ConstraintAnchor) obj).m37032b();
        if (b != null) {
            return (int) (b.f1929l + 0.5f);
        }
        return 0;
    }

    /* renamed from: a */
    SolverVariable m37089a(String str, SolverVariable.Type type) {
        if (this.f1972k == null) {
            this.f1972k = new HashMap<>();
        }
        SolverVariable solverVariable = this.f1972k.get(str);
        return solverVariable == null ? m37079b(str, type) : solverVariable;
    }

    /* renamed from: g */
    public void m37069g() throws Exception {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1990e++;
        }
        if (this.f1968d) {
            Metrics fVar2 = f1963h;
            if (fVar2 != null) {
                fVar2.f2003r++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f1970f) {
                    z = true;
                    break;
                } else if (!this.f1967c[i].f1958e) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m37098a(this.f1973l);
                return;
            }
            Metrics fVar3 = f1963h;
            if (fVar3 != null) {
                fVar3.f2002q++;
            }
            m37059q();
            return;
        }
        m37098a(this.f1973l);
    }

    /* renamed from: a */
    void m37098a(AbstractC0302a aVar) throws Exception {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f2005t++;
            Metrics fVar2 = f1963h;
            fVar2.f2006u = Math.max(fVar2.f2006u, this.f1969e);
            Metrics fVar3 = f1963h;
            fVar3.f2007v = Math.max(fVar3.f2007v, this.f1970f);
        }
        m37075c((ArrayRow) aVar);
        m37082b(aVar);
        m37097a(aVar, false);
        m37059q();
    }

    /* renamed from: c */
    private final void m37075c(ArrayRow bVar) {
        if (this.f1970f > 0) {
            bVar.f1957d.m37144a(bVar, this.f1967c);
            if (bVar.f1957d.f1941a == 0) {
                bVar.f1958e = true;
            }
        }
    }

    /* renamed from: a */
    public void m37101a(ArrayRow bVar) {
        SolverVariable b;
        if (bVar != null) {
            Metrics fVar = f1963h;
            if (fVar != null) {
                fVar.f1991f++;
                if (bVar.f1958e) {
                    f1963h.f1992g++;
                }
            }
            if (this.f1970f + 1 >= this.f1977p || this.f1969e + 1 >= this.f1975n) {
                m37061o();
            }
            boolean z = false;
            if (!bVar.f1958e) {
                m37075c(bVar);
                if (!bVar.mo37053f()) {
                    bVar.m37112e();
                    if (bVar.m37123a(this)) {
                        SolverVariable e = m37071e();
                        bVar.f1954a = e;
                        m37072d(bVar);
                        this.f1981t.mo37056a(bVar);
                        m37097a(this.f1981t, true);
                        if (e.f1927j == -1) {
                            if (bVar.f1954a == e && (b = bVar.m37120b(e)) != null) {
                                Metrics fVar2 = f1963h;
                                if (fVar2 != null) {
                                    fVar2.f1995j++;
                                }
                                bVar.m37115c(b);
                            }
                            if (!bVar.f1958e) {
                                bVar.f1954a.m37156c(bVar);
                            }
                            this.f1970f--;
                        }
                        z = true;
                    }
                    if (!bVar.m37134a()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m37072d(bVar);
            }
        }
    }

    /* renamed from: d */
    private final void m37072d(ArrayRow bVar) {
        if (this.f1967c[this.f1970f] != null) {
            this.f1971g.f1959a.mo37048a(this.f1967c[this.f1970f]);
        }
        this.f1967c[this.f1970f] = bVar;
        SolverVariable solverVariable = bVar.f1954a;
        int i = this.f1970f;
        solverVariable.f1927j = i;
        this.f1970f = i + 1;
        bVar.f1954a.m37156c(bVar);
    }

    /* renamed from: a */
    private final int m37097a(AbstractC0302a aVar, boolean z) {
        Metrics fVar = f1963h;
        if (fVar != null) {
            fVar.f1993h++;
        }
        for (int i = 0; i < this.f1969e; i++) {
            this.f1976o[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics fVar2 = f1963h;
            if (fVar2 != null) {
                fVar2.f1994i++;
            }
            i2++;
            if (i2 >= this.f1969e * 2) {
                return i2;
            }
            if (aVar.mo37051h() != null) {
                this.f1976o[aVar.mo37051h().f1926i] = true;
            }
            SolverVariable a = aVar.mo37055a(this, this.f1976o);
            if (a != null) {
                if (this.f1976o[a.f1926i]) {
                    return i2;
                }
                this.f1976o[a.f1926i] = true;
            }
            if (a != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.f1970f; i4++) {
                    ArrayRow bVar = this.f1967c[i4];
                    if (bVar.f1954a.f1931o != SolverVariable.Type.UNRESTRICTED && !bVar.f1958e && bVar.m37131a(a)) {
                        float b = bVar.f1957d.m37139b(a);
                        if (b < 0.0f) {
                            float f2 = (-bVar.f1955b) / b;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    ArrayRow bVar2 = this.f1967c[i3];
                    bVar2.f1954a.f1927j = -1;
                    Metrics fVar3 = f1963h;
                    if (fVar3 != null) {
                        fVar3.f1995j++;
                    }
                    bVar2.m37115c(a);
                    bVar2.f1954a.f1927j = i3;
                    bVar2.f1954a.m37156c(bVar2);
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: b */
    private int m37082b(AbstractC0302a aVar) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f1970f) {
                z = false;
                break;
            } else if (this.f1967c[i].f1954a.f1931o != SolverVariable.Type.UNRESTRICTED && this.f1967c[i].f1955b < 0.0f) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics fVar = f1963h;
            if (fVar != null) {
                fVar.f1996k++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.f1970f) {
                ArrayRow bVar = this.f1967c[i3];
                if (bVar.f1954a.f1931o != SolverVariable.Type.UNRESTRICTED && !bVar.f1958e && bVar.f1955b < f) {
                    int i7 = 1;
                    while (i7 < this.f1969e) {
                        SolverVariable solverVariable = this.f1971g.f1961c[i7];
                        float b = bVar.f1957d.m37139b(solverVariable);
                        if (b > f) {
                            int i8 = i6;
                            float f3 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 7; i11++) {
                                float f4 = solverVariable.f1930n[i11] / b;
                                if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                    i9 = i7;
                                    i10 = i3;
                                    f3 = f4;
                                    i8 = i11;
                                }
                            }
                            i4 = i10;
                            i5 = i9;
                            f2 = f3;
                            i6 = i8;
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                ArrayRow bVar2 = this.f1967c[i4];
                bVar2.f1954a.f1927j = -1;
                Metrics fVar2 = f1963h;
                if (fVar2 != null) {
                    fVar2.f1995j++;
                }
                bVar2.m37115c(this.f1971g.f1961c[i5]);
                bVar2.f1954a.f1927j = i4;
                bVar2.f1954a.m37156c(bVar2);
            } else {
                z2 = true;
            }
            if (i2 > this.f1969e / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: q */
    private void m37059q() {
        for (int i = 0; i < this.f1970f; i++) {
            ArrayRow bVar = this.f1967c[i];
            bVar.f1954a.f1929l = bVar.f1955b;
        }
    }

    /* renamed from: r */
    private void m37058r() {
        m37057s();
        String str = "";
        for (int i = 0; i < this.f1970f; i++) {
            str = (str + this.f1967c[i]) + "\n";
        }
        System.out.println(str + this.f1973l + "\n");
    }

    /* renamed from: h */
    void m37068h() {
        m37057s();
        String str = " #  ";
        for (int i = 0; i < this.f1970f; i++) {
            str = (str + this.f1967c[i].m37121b()) + "\n #  ";
        }
        if (this.f1973l != null) {
            str = str + this.f1973l + "\n";
        }
        System.out.println(str);
    }

    /* renamed from: i */
    public void m37067i() {
        m37057s();
        String str = "";
        for (int i = 0; i < this.f1970f; i++) {
            if (this.f1967c[i].f1954a.f1931o == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f1967c[i].m37121b()) + "\n";
            }
        }
        System.out.println(str + this.f1973l + "\n");
    }

    /* renamed from: j */
    public int m37066j() {
        int i = 0;
        for (int i2 = 0; i2 < this.f1970f; i2++) {
            ArrayRow[] bVarArr = this.f1967c;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m37113d();
            }
        }
        return i;
    }

    /* renamed from: k */
    public int m37065k() {
        return this.f1970f;
    }

    /* renamed from: l */
    public int m37064l() {
        return this.f1966b;
    }

    /* renamed from: m */
    void m37063m() {
        int i = 0;
        for (int i2 = 0; i2 < this.f1974m; i2++) {
            ArrayRow[] bVarArr = this.f1967c;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m37113d();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f1970f; i4++) {
            ArrayRow[] bVarArr2 = this.f1967c;
            if (bVarArr2[i4] != null) {
                i3 += bVarArr2[i4].m37113d();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.f1974m);
        sb.append(" (");
        int i5 = this.f1974m;
        sb.append(m37087b(i5 * i5));
        sb.append(") -- row sizes: ");
        sb.append(m37087b(i));
        sb.append(", actual size: ");
        sb.append(m37087b(i3));
        sb.append(" rows: ");
        sb.append(this.f1970f);
        sb.append("/");
        sb.append(this.f1977p);
        sb.append(" cols: ");
        sb.append(this.f1969e);
        sb.append("/");
        sb.append(this.f1975n);
        sb.append(" ");
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(m37087b(0));
        printStream.println(sb.toString());
    }

    /* renamed from: s */
    private void m37057s() {
        System.out.println("Display Rows (" + this.f1970f + "x" + this.f1969e + ")\n");
    }

    /* renamed from: b */
    private String m37087b(int i) {
        int i2 = i * 4;
        int i3 = i2 / 1024;
        int i4 = i3 / 1024;
        if (i4 > 0) {
            return "" + i4 + " Mb";
        } else if (i3 > 0) {
            return "" + i3 + " Kb";
        } else {
            return "" + i2 + " bytes";
        }
    }

    /* renamed from: n */
    public Cache m37062n() {
        return this.f1971g;
    }

    /* renamed from: a */
    public void m37104a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m37078c();
        SolverVariable d = m37073d();
        d.f1928k = 0;
        c.m37125a(solverVariable, solverVariable2, d, i);
        if (i2 != 6) {
            m37099a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)), i2);
        }
        m37101a(c);
    }

    /* renamed from: a */
    public void m37107a(SolverVariable solverVariable, int i) {
        ArrayRow c = m37078c();
        SolverVariable d = m37073d();
        d.f1928k = 0;
        c.m37129a(solverVariable, i, d);
        m37101a(c);
    }

    /* renamed from: a */
    public void m37102a(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        ArrayRow c = m37078c();
        SolverVariable d = m37073d();
        d.f1928k = 0;
        c.m37125a(solverVariable, solverVariable2, d, 0);
        if (z) {
            m37099a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)), 1);
        }
        m37101a(c);
    }

    /* renamed from: b */
    public void m37085b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m37078c();
        SolverVariable d = m37073d();
        d.f1928k = 0;
        c.m37118b(solverVariable, solverVariable2, d, i);
        if (i2 != 6) {
            m37099a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)), i2);
        }
        m37101a(c);
    }

    /* renamed from: b */
    public void m37084b(SolverVariable solverVariable, SolverVariable solverVariable2, boolean z) {
        ArrayRow c = m37078c();
        SolverVariable d = m37073d();
        d.f1928k = 0;
        c.m37118b(solverVariable, solverVariable2, d, 0);
        if (z) {
            m37099a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)), 1);
        }
        m37101a(c);
    }

    /* renamed from: a */
    public void m37105a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow c = m37078c();
        c.m37127a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 6) {
            c.m37122a(this, i3);
        }
        m37101a(c);
    }

    /* renamed from: a */
    public void m37103a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        ArrayRow c = m37078c();
        c.m37124a(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 6) {
            c.m37122a(this, i);
        }
        m37101a(c);
    }

    /* renamed from: c */
    public ArrayRow m37076c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m37078c();
        c.m37128a(solverVariable, solverVariable2, i);
        if (i2 != 6) {
            c.m37122a(this, i2);
        }
        m37101a(c);
        return c;
    }

    /* renamed from: b */
    public void m37086b(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.f1927j;
        if (solverVariable.f1927j != -1) {
            ArrayRow bVar = this.f1967c[i2];
            if (bVar.f1958e) {
                bVar.f1955b = i;
            } else if (bVar.f1957d.f1941a == 0) {
                bVar.f1958e = true;
                bVar.f1955b = i;
            } else {
                ArrayRow c = m37078c();
                c.m37119b(solverVariable, i);
                m37101a(c);
            }
        } else {
            ArrayRow c2 = m37078c();
            c2.m37130a(solverVariable, i);
            m37101a(c2);
        }
    }

    /* renamed from: a */
    public void m37106a(SolverVariable solverVariable, int i, int i2) {
        int i3 = solverVariable.f1927j;
        if (solverVariable.f1927j != -1) {
            ArrayRow bVar = this.f1967c[i3];
            if (bVar.f1958e) {
                bVar.f1955b = i;
                return;
            }
            ArrayRow c = m37078c();
            c.m37119b(solverVariable, i);
            c.m37122a(this, i2);
            m37101a(c);
            return;
        }
        ArrayRow c2 = m37078c();
        c2.m37130a(solverVariable, i);
        c2.m37122a(this, i2);
        m37101a(c2);
    }

    /* renamed from: a */
    public static ArrayRow m37095a(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow c = eVar.m37078c();
        c.m37128a(solverVariable, solverVariable2, i);
        if (z) {
            eVar.m37100a(c, 1);
        }
        return c;
    }

    /* renamed from: a */
    public static ArrayRow m37094a(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f, boolean z) {
        ArrayRow c = eVar.m37078c();
        if (z) {
            eVar.m37083b(c);
        }
        return c.m37126a(solverVariable, solverVariable2, solverVariable3, f);
    }

    /* renamed from: b */
    public static ArrayRow m37081b(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable d = eVar.m37073d();
        ArrayRow c = eVar.m37078c();
        c.m37125a(solverVariable, solverVariable2, d, i);
        if (z) {
            eVar.m37100a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)));
        }
        return c;
    }

    /* renamed from: c */
    public static ArrayRow m37074c(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        SolverVariable d = eVar.m37073d();
        ArrayRow c = eVar.m37078c();
        c.m37118b(solverVariable, solverVariable2, d, i);
        if (z) {
            eVar.m37100a(c, (int) (c.f1957d.m37139b(d) * (-1.0f)));
        }
        return c;
    }

    /* renamed from: a */
    public static ArrayRow m37096a(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, boolean z) {
        ArrayRow c = eVar.m37078c();
        c.m37127a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (z) {
            c.m37122a(eVar, 4);
        }
        return c;
    }

    /* renamed from: a */
    public void m37092a(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable a = m37091a(constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT));
        SolverVariable a2 = m37091a(constraintWidget.mo36797a(ConstraintAnchor.Type.TOP));
        SolverVariable a3 = m37091a(constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a4 = m37091a(constraintWidget.mo36797a(ConstraintAnchor.Type.BOTTOM));
        SolverVariable a5 = m37091a(constraintWidget2.mo36797a(ConstraintAnchor.Type.LEFT));
        SolverVariable a6 = m37091a(constraintWidget2.mo36797a(ConstraintAnchor.Type.TOP));
        SolverVariable a7 = m37091a(constraintWidget2.mo36797a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a8 = m37091a(constraintWidget2.mo36797a(ConstraintAnchor.Type.BOTTOM));
        ArrayRow c = m37078c();
        double d = f;
        double d2 = i;
        c.m37117b(a2, a4, a6, a8, (float) (Math.sin(d) * d2));
        m37101a(c);
        ArrayRow c2 = m37078c();
        c2.m37117b(a, a3, a5, a7, (float) (Math.cos(d) * d2));
        m37101a(c2);
    }
}
