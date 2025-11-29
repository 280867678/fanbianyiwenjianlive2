package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: LinearSystem.java */
/* loaded from: classes.dex */
public class e {
    public static boolean A = false;
    private static int B = 1000;
    public static f C = null;
    public static long D = 0;
    public static long E = 0;
    public static final boolean r = false;
    public static final boolean s = false;
    public static final boolean t = false;
    private static final boolean u = false;
    public static boolean v = false;
    public static boolean w = true;
    public static boolean x = true;
    public static boolean y = true;
    public static boolean z = true;
    private int f;
    androidx.constraintlayout.solver.b[] g;
    private boolean[] j;
    private int m;
    private a q;

    /* renamed from: a  reason: collision with root package name */
    public boolean f441a = false;

    /* renamed from: b  reason: collision with root package name */
    int f442b = 0;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, SolverVariable> f443c = null;
    private int e = 32;
    public boolean h = false;
    public boolean i = false;
    int k = 1;
    int l = 0;
    private SolverVariable[] o = new SolverVariable[B];
    private int p = 0;
    final c n = new c();

    /* renamed from: d  reason: collision with root package name */
    private a f444d = new h(this.n);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public interface a {
        SolverVariable a(e eVar, boolean[] zArr);

        void a(SolverVariable solverVariable);

        void a(a aVar);

        void a(e eVar);

        void a(e eVar, SolverVariable solverVariable, boolean z);

        void a(e eVar, androidx.constraintlayout.solver.b bVar, boolean z);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public class b extends androidx.constraintlayout.solver.b {
        public b(c cVar) {
            this.e = new i(this, cVar);
        }
    }

    public e() {
        int i = this.e;
        this.f = i;
        this.g = null;
        this.j = new boolean[i];
        this.m = i;
        this.g = new androidx.constraintlayout.solver.b[i];
        t();
        if (A) {
            this.q = new b(this.n);
        } else {
            this.q = new androidx.constraintlayout.solver.b(this.n);
        }
    }

    private String c(int i) {
        return i == 1 ? "LOW" : i == 2 ? "MEDIUM" : i == 3 ? "HIGH" : i == 4 ? "HIGHEST" : i == 5 ? "EQUALITY" : i == 8 ? "FIXED" : i == 6 ? "BARRIER" : "NONE";
    }

    private void o() {
        for (int i = 0; i < this.l; i++) {
            androidx.constraintlayout.solver.b bVar = this.g[i];
            bVar.f433a.f = bVar.f434b;
        }
    }

    private void p() {
        q();
        String str = "";
        for (int i = 0; i < this.l; i++) {
            str = (str + this.g[i]) + "\n";
        }
        System.out.println(str + this.f444d + "\n");
    }

    private void q() {
        System.out.println("Display Rows (" + this.l + "x" + this.k + ")\n");
    }

    public static f r() {
        return C;
    }

    private void s() {
        this.e *= 2;
        this.g = (androidx.constraintlayout.solver.b[]) Arrays.copyOf(this.g, this.e);
        c cVar = this.n;
        cVar.f440d = (SolverVariable[]) Arrays.copyOf(cVar.f440d, this.e);
        int i = this.e;
        this.j = new boolean[i];
        this.f = i;
        this.m = i;
        f fVar = C;
        if (fVar != null) {
            fVar.h++;
            fVar.t = Math.max(fVar.t, i);
            f fVar2 = C;
            fVar2.J = fVar2.t;
        }
    }

    private void t() {
        int i = 0;
        if (A) {
            while (i < this.l) {
                androidx.constraintlayout.solver.b bVar = this.g[i];
                if (bVar != null) {
                    this.n.f437a.a(bVar);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            androidx.constraintlayout.solver.b bVar2 = this.g[i];
            if (bVar2 != null) {
                this.n.f438b.a(bVar2);
            }
            this.g[i] = null;
            i++;
        }
    }

    public void a(f fVar) {
        C = fVar;
    }

    public SolverVariable b() {
        f fVar = C;
        if (fVar != null) {
            fVar.s++;
        }
        if (this.k + 1 >= this.f) {
            s();
        }
        SolverVariable a2 = a(SolverVariable.Type.SLACK, (String) null);
        this.f442b++;
        this.k++;
        int i = this.f442b;
        a2.f426c = i;
        this.n.f440d[i] = a2;
        return a2;
    }

    public androidx.constraintlayout.solver.b c() {
        androidx.constraintlayout.solver.b bVar;
        if (A) {
            bVar = this.n.f437a.a();
            if (bVar == null) {
                bVar = new b(this.n);
                E++;
            } else {
                bVar.c();
            }
        } else {
            bVar = this.n.f438b.a();
            if (bVar == null) {
                bVar = new androidx.constraintlayout.solver.b(this.n);
                D++;
            } else {
                bVar.c();
            }
        }
        SolverVariable.e();
        return bVar;
    }

    public SolverVariable d() {
        f fVar = C;
        if (fVar != null) {
            fVar.r++;
        }
        if (this.k + 1 >= this.f) {
            s();
        }
        SolverVariable a2 = a(SolverVariable.Type.SLACK, (String) null);
        this.f442b++;
        this.k++;
        int i = this.f442b;
        a2.f426c = i;
        this.n.f440d[i] = a2;
        return a2;
    }

    public void e() {
        q();
        String str = " num vars " + this.f442b + "\n";
        for (int i = 0; i < this.f442b + 1; i++) {
            SolverVariable solverVariable = this.n.f440d[i];
            if (solverVariable != null && solverVariable.g) {
                str = str + " $[" + i + "] => " + solverVariable + " = " + solverVariable.f + "\n";
            }
        }
        String str2 = str + "\n";
        for (int i2 = 0; i2 < this.f442b + 1; i2++) {
            SolverVariable[] solverVariableArr = this.n.f440d;
            SolverVariable solverVariable2 = solverVariableArr[i2];
            if (solverVariable2 != null && solverVariable2.n) {
                str2 = str2 + " ~[" + i2 + "] => " + solverVariable2 + " = " + solverVariableArr[solverVariable2.o] + " + " + solverVariable2.p + "\n";
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i3 = 0; i3 < this.l; i3++) {
            str3 = (str3 + this.g[i3].e()) + "\n #  ";
        }
        if (this.f444d != null) {
            str3 = str3 + "Goal: " + this.f444d + "\n";
        }
        System.out.println(str3);
    }

    void f() {
        int i = 0;
        for (int i2 = 0; i2 < this.e; i2++) {
            androidx.constraintlayout.solver.b[] bVarArr = this.g;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].d();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.l; i4++) {
            androidx.constraintlayout.solver.b[] bVarArr2 = this.g;
            if (bVarArr2[i4] != null) {
                i3 += bVarArr2[i4].d();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.e);
        sb.append(" (");
        int i5 = this.e;
        sb.append(b(i5 * i5));
        sb.append(") -- row sizes: ");
        sb.append(b(i));
        sb.append(", actual size: ");
        sb.append(b(i3));
        sb.append(" rows: ");
        sb.append(this.l);
        sb.append("/");
        sb.append(this.m);
        sb.append(" cols: ");
        sb.append(this.k);
        sb.append("/");
        sb.append(this.f);
        sb.append(" ");
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(b(0));
        printStream.println(sb.toString());
    }

    public void g() {
        q();
        String str = "";
        for (int i = 0; i < this.l; i++) {
            if (this.g[i].f433a.j == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.g[i].e()) + "\n";
            }
        }
        System.out.println(str + this.f444d + "\n");
    }

    public c h() {
        return this.n;
    }

    a i() {
        return this.f444d;
    }

    public int j() {
        int i = 0;
        for (int i2 = 0; i2 < this.l; i2++) {
            androidx.constraintlayout.solver.b[] bVarArr = this.g;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].d();
            }
        }
        return i;
    }

    public int k() {
        return this.l;
    }

    public int l() {
        return this.f442b;
    }

    public void m() throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.i++;
        }
        if (this.f444d.isEmpty()) {
            o();
        } else if (this.h || this.i) {
            f fVar2 = C;
            if (fVar2 != null) {
                fVar2.v++;
            }
            boolean z2 = false;
            int i = 0;
            while (true) {
                if (i >= this.l) {
                    z2 = true;
                    break;
                } else if (!this.g[i].f) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z2) {
                a(this.f444d);
                return;
            }
            f fVar3 = C;
            if (fVar3 != null) {
                fVar3.u++;
            }
            o();
        } else {
            a(this.f444d);
        }
    }

    public void n() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.n;
            SolverVariable[] solverVariableArr = cVar.f440d;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.c();
            }
            i++;
        }
        cVar.f439c.a(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.f440d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f443c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f442b = 0;
        this.f444d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            androidx.constraintlayout.solver.b[] bVarArr = this.g;
            if (bVarArr[i2] != null) {
                bVarArr[i2].f435c = false;
            }
        }
        t();
        this.l = 0;
        if (A) {
            this.q = new b(this.n);
        } else {
            this.q = new androidx.constraintlayout.solver.b(this.n);
        }
    }

    public SolverVariable a(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            s();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.f();
            if (solverVariable == null) {
                constraintAnchor.a(this.n);
                solverVariable = constraintAnchor.f();
            }
            int i = solverVariable.f426c;
            if (i == -1 || i > this.f442b || this.n.f440d[i] == null) {
                if (solverVariable.f426c != -1) {
                    solverVariable.c();
                }
                this.f442b++;
                this.k++;
                int i2 = this.f442b;
                solverVariable.f426c = i2;
                solverVariable.j = SolverVariable.Type.UNRESTRICTED;
                this.n.f440d[i2] = solverVariable;
            }
        }
        return solverVariable;
    }

    private SolverVariable b(String str, SolverVariable.Type type) {
        f fVar = C;
        if (fVar != null) {
            fVar.p++;
        }
        if (this.k + 1 >= this.f) {
            s();
        }
        SolverVariable a2 = a(type, (String) null);
        a2.a(str);
        this.f442b++;
        this.k++;
        a2.f426c = this.f442b;
        if (this.f443c == null) {
            this.f443c = new HashMap<>();
        }
        this.f443c.put(str, a2);
        this.n.f440d[this.f442b] = a2;
        return a2;
    }

    private final void d(androidx.constraintlayout.solver.b bVar) {
        int i;
        if (!x || !bVar.f) {
            androidx.constraintlayout.solver.b[] bVarArr = this.g;
            int i2 = this.l;
            bVarArr[i2] = bVar;
            SolverVariable solverVariable = bVar.f433a;
            solverVariable.f427d = i2;
            this.l = i2 + 1;
            solverVariable.a(this, bVar);
        } else {
            bVar.f433a.a(this, bVar.f434b);
        }
        if (x && this.f441a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.solver.b[] bVarArr2 = this.g;
                if (bVarArr2[i3] != null && bVarArr2[i3].f) {
                    androidx.constraintlayout.solver.b bVar2 = bVarArr2[i3];
                    bVar2.f433a.a(this, bVar2.f434b);
                    if (A) {
                        this.n.f437a.a(bVar2);
                    } else {
                        this.n.f438b.a(bVar2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        androidx.constraintlayout.solver.b[] bVarArr3 = this.g;
                        int i6 = i4 - 1;
                        bVarArr3[i6] = bVarArr3[i4];
                        if (bVarArr3[i6].f433a.f427d == i4) {
                            bVarArr3[i6].f433a.f427d = i6;
                        }
                        i4++;
                        i5 = i4;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l--;
                    i3--;
                }
                i3++;
            }
            this.f441a = false;
        }
    }

    private void c(androidx.constraintlayout.solver.b bVar) {
        bVar.a(this, 0);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        androidx.constraintlayout.solver.b c2 = c();
        SolverVariable d2 = d();
        d2.e = 0;
        c2.b(solverVariable, solverVariable2, d2, i);
        if (i2 != 8) {
            a(c2, (int) (c2.e.a(d2) * (-1.0f)), i2);
        }
        a(c2);
    }

    private void a(androidx.constraintlayout.solver.b bVar, int i) {
        a(bVar, i, 0);
    }

    void a(androidx.constraintlayout.solver.b bVar, int i, int i2) {
        bVar.a(a(i2, (String) null), i);
    }

    public SolverVariable a(int i, String str) {
        f fVar = C;
        if (fVar != null) {
            fVar.q++;
        }
        if (this.k + 1 >= this.f) {
            s();
        }
        SolverVariable a2 = a(SolverVariable.Type.ERROR, str);
        this.f442b++;
        this.k++;
        int i2 = this.f442b;
        a2.f426c = i2;
        a2.e = i;
        this.n.f440d[i2] = a2;
        this.f444d.a(a2);
        return a2;
    }

    public int b(Object obj) {
        SolverVariable f = ((ConstraintAnchor) obj).f();
        if (f != null) {
            return (int) (f.f + 0.5f);
        }
        return 0;
    }

    public void b(androidx.constraintlayout.solver.b bVar) {
        SolverVariable solverVariable;
        int i;
        if (bVar.f && (solverVariable = bVar.f433a) != null) {
            int i2 = solverVariable.f427d;
            if (i2 != -1) {
                while (true) {
                    i = this.l;
                    if (i2 >= i - 1) {
                        break;
                    }
                    int i3 = i2 + 1;
                    SolverVariable solverVariable2 = this.g[i3].f433a;
                    if (solverVariable2.f427d == i3) {
                        solverVariable2.f427d = i2;
                    }
                    androidx.constraintlayout.solver.b[] bVarArr = this.g;
                    bVarArr[i2] = bVarArr[i3];
                    i2 = i3;
                }
                this.l = i - 1;
            }
            SolverVariable solverVariable3 = bVar.f433a;
            if (!solverVariable3.g) {
                solverVariable3.a(this, bVar.f434b);
            }
            if (A) {
                this.n.f437a.a(bVar);
            } else {
                this.n.f438b.a(bVar);
            }
        }
    }

    private SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable a2 = this.n.f439c.a();
        if (a2 == null) {
            a2 = new SolverVariable(type, str);
            a2.a(type, str);
        } else {
            a2.c();
            a2.a(type, str);
        }
        int i = this.p;
        int i2 = B;
        if (i >= i2) {
            B = i2 * 2;
            this.o = (SolverVariable[]) Arrays.copyOf(this.o, B);
        }
        SolverVariable[] solverVariableArr = this.o;
        int i3 = this.p;
        this.p = i3 + 1;
        solverVariableArr[i3] = a2;
        return a2;
    }

    private int b(a aVar) throws Exception {
        boolean z2;
        int i = 0;
        while (true) {
            if (i >= this.l) {
                z2 = false;
                break;
            }
            androidx.constraintlayout.solver.b[] bVarArr = this.g;
            if (bVarArr[i].f433a.j != SolverVariable.Type.UNRESTRICTED && bVarArr[i].f434b < 0.0f) {
                z2 = true;
                break;
            }
            i++;
        }
        if (!z2) {
            return 0;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            f fVar = C;
            if (fVar != null) {
                fVar.o++;
            }
            i2++;
            int i3 = -1;
            int i4 = -1;
            float f = Float.MAX_VALUE;
            int i5 = 0;
            for (int i6 = 0; i6 < this.l; i6++) {
                androidx.constraintlayout.solver.b bVar = this.g[i6];
                if (bVar.f433a.j != SolverVariable.Type.UNRESTRICTED && !bVar.f && bVar.f434b < 0.0f) {
                    int i7 = 9;
                    if (z) {
                        int b2 = bVar.e.b();
                        int i8 = i5;
                        float f2 = f;
                        int i9 = i4;
                        int i10 = i3;
                        int i11 = 0;
                        while (i11 < b2) {
                            SolverVariable a2 = bVar.e.a(i11);
                            float a3 = bVar.e.a(a2);
                            if (a3 > 0.0f) {
                                int i12 = i8;
                                int i13 = 0;
                                while (i13 < i7) {
                                    float f3 = a2.h[i13] / a3;
                                    if ((f3 < f2 && i13 == i12) || i13 > i12) {
                                        i10 = i6;
                                        i9 = a2.f426c;
                                        f2 = f3;
                                        i12 = i13;
                                    }
                                    i13++;
                                    i7 = 9;
                                }
                                i8 = i12;
                            }
                            i11++;
                            i7 = 9;
                        }
                        i3 = i10;
                        i4 = i9;
                        f = f2;
                        i5 = i8;
                    } else {
                        for (int i14 = 1; i14 < this.k; i14++) {
                            SolverVariable solverVariable = this.n.f440d[i14];
                            float a4 = bVar.e.a(solverVariable);
                            if (a4 > 0.0f) {
                                for (int i15 = 0; i15 < 9; i15++) {
                                    float f4 = solverVariable.h[i15] / a4;
                                    if ((f4 < f && i15 == i5) || i15 > i5) {
                                        i4 = i14;
                                        i3 = i6;
                                        i5 = i15;
                                        f = f4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i3 != -1) {
                androidx.constraintlayout.solver.b bVar2 = this.g[i3];
                bVar2.f433a.f427d = -1;
                f fVar2 = C;
                if (fVar2 != null) {
                    fVar2.n++;
                }
                bVar2.d(this.n.f440d[i4]);
                SolverVariable solverVariable2 = bVar2.f433a;
                solverVariable2.f427d = i3;
                solverVariable2.a(this, bVar2);
            } else {
                z3 = true;
            }
            if (i2 > this.k / 2) {
                z3 = true;
            }
        }
        return i2;
    }

    androidx.constraintlayout.solver.b a(int i) {
        return this.g[i];
    }

    float a(String str) {
        SolverVariable a2 = a(str, SolverVariable.Type.UNRESTRICTED);
        if (a2 == null) {
            return 0.0f;
        }
        return a2.f;
    }

    SolverVariable a(String str, SolverVariable.Type type) {
        if (this.f443c == null) {
            this.f443c = new HashMap<>();
        }
        SolverVariable solverVariable = this.f443c.get(str);
        return solverVariable == null ? b(str, type) : solverVariable;
    }

    void a(a aVar) throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.z++;
            fVar.A = Math.max(fVar.A, this.k);
            f fVar2 = C;
            fVar2.B = Math.max(fVar2.B, this.l);
        }
        b(aVar);
        a(aVar, false);
        o();
    }

    final void a() {
        int i;
        int i2 = 0;
        while (i2 < this.l) {
            androidx.constraintlayout.solver.b bVar = this.g[i2];
            if (bVar.e.b() == 0) {
                bVar.f = true;
            }
            if (bVar.f) {
                SolverVariable solverVariable = bVar.f433a;
                solverVariable.f = bVar.f434b;
                solverVariable.b(bVar);
                int i3 = i2;
                while (true) {
                    i = this.l;
                    if (i3 >= i - 1) {
                        break;
                    }
                    androidx.constraintlayout.solver.b[] bVarArr = this.g;
                    int i4 = i3 + 1;
                    bVarArr[i3] = bVarArr[i4];
                    i3 = i4;
                }
                this.g[i - 1] = null;
                this.l = i - 1;
                i2--;
                if (A) {
                    this.n.f437a.a(bVar);
                } else {
                    this.n.f438b.a(bVar);
                }
            }
            i2++;
        }
    }

    public void a(androidx.constraintlayout.solver.b bVar) {
        SolverVariable c2;
        if (bVar != null) {
            f fVar = C;
            if (fVar != null) {
                fVar.j++;
                if (bVar.f) {
                    fVar.k++;
                }
            }
            if (this.l + 1 >= this.m || this.k + 1 >= this.f) {
                s();
            }
            boolean z2 = false;
            if (!bVar.f) {
                bVar.a(this);
                if (!bVar.isEmpty()) {
                    bVar.a();
                    if (bVar.b(this)) {
                        SolverVariable b2 = b();
                        bVar.f433a = b2;
                        int i = this.l;
                        d(bVar);
                        if (this.l == i + 1) {
                            this.q.a(bVar);
                            a(this.q, true);
                            if (b2.f427d == -1) {
                                if (bVar.f433a == b2 && (c2 = bVar.c(b2)) != null) {
                                    f fVar2 = C;
                                    if (fVar2 != null) {
                                        fVar2.n++;
                                    }
                                    bVar.d(c2);
                                }
                                if (!bVar.f) {
                                    bVar.f433a.a(this, bVar);
                                }
                                if (A) {
                                    this.n.f437a.a(bVar);
                                } else {
                                    this.n.f438b.a(bVar);
                                }
                                this.l--;
                            }
                            z2 = true;
                        }
                    }
                    if (!bVar.b()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z2) {
                d(bVar);
            }
        }
    }

    private String b(int i) {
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

    public void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        androidx.constraintlayout.solver.b c2 = c();
        SolverVariable d2 = d();
        d2.e = 0;
        c2.a(solverVariable, solverVariable2, d2, i);
        if (i2 != 8) {
            a(c2, (int) (c2.e.a(d2) * (-1.0f)), i2);
        }
        a(c2);
    }

    public void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z2) {
        androidx.constraintlayout.solver.b c2 = c();
        SolverVariable d2 = d();
        d2.e = 0;
        c2.b(solverVariable, solverVariable2, d2, i);
        a(c2);
    }

    private final int a(a aVar, boolean z2) {
        f fVar = C;
        if (fVar != null) {
            fVar.l++;
        }
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            f fVar2 = C;
            if (fVar2 != null) {
                fVar2.m++;
            }
            i2++;
            if (i2 >= this.k * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.j[aVar.getKey().f426c] = true;
            }
            SolverVariable a2 = aVar.a(this, this.j);
            if (a2 != null) {
                boolean[] zArr = this.j;
                int i3 = a2.f426c;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (a2 != null) {
                int i4 = -1;
                float f = Float.MAX_VALUE;
                for (int i5 = 0; i5 < this.l; i5++) {
                    androidx.constraintlayout.solver.b bVar = this.g[i5];
                    if (bVar.f433a.j != SolverVariable.Type.UNRESTRICTED && !bVar.f && bVar.b(a2)) {
                        float a3 = bVar.e.a(a2);
                        if (a3 < 0.0f) {
                            float f2 = (-bVar.f434b) / a3;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    androidx.constraintlayout.solver.b bVar2 = this.g[i4];
                    bVar2.f433a.f427d = -1;
                    f fVar3 = C;
                    if (fVar3 != null) {
                        fVar3.n++;
                    }
                    bVar2.d(a2);
                    SolverVariable solverVariable = bVar2.f433a;
                    solverVariable.f427d = i4;
                    solverVariable.a(this, bVar2);
                }
            } else {
                z3 = true;
            }
        }
        return i2;
    }

    public void a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z2) {
        androidx.constraintlayout.solver.b c2 = c();
        SolverVariable d2 = d();
        d2.e = 0;
        c2.a(solverVariable, solverVariable2, d2, i);
        a(c2);
    }

    public void a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        androidx.constraintlayout.solver.b c2 = c();
        c2.a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 8) {
            c2.a(this, i3);
        }
        a(c2);
    }

    public void a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        androidx.constraintlayout.solver.b c2 = c();
        c2.a(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 8) {
            c2.a(this, i);
        }
        a(c2);
    }

    public void a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        if (solverVariable.f427d == -1 && i == 0) {
            if (solverVariable2.n) {
                float f = solverVariable2.p;
                solverVariable2 = this.n.f440d[solverVariable2.o];
            }
            if (solverVariable.n) {
                float f2 = solverVariable.p;
                SolverVariable solverVariable3 = this.n.f440d[solverVariable.o];
                return;
            }
            solverVariable.a(this, solverVariable2, 0.0f);
            return;
        }
        a(solverVariable, solverVariable2, i, 8);
    }

    public androidx.constraintlayout.solver.b a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (!w || i2 != 8 || !solverVariable2.g || solverVariable.f427d != -1) {
            androidx.constraintlayout.solver.b c2 = c();
            c2.a(solverVariable, solverVariable2, i);
            if (i2 != 8) {
                c2.a(this, i2);
            }
            a(c2);
            return c2;
        }
        solverVariable.a(this, solverVariable2.f + i);
        return null;
    }

    public void a(SolverVariable solverVariable, int i) {
        if (!w || solverVariable.f427d != -1) {
            int i2 = solverVariable.f427d;
            if (i2 != -1) {
                androidx.constraintlayout.solver.b bVar = this.g[i2];
                if (bVar.f) {
                    bVar.f434b = i;
                } else if (bVar.e.b() == 0) {
                    bVar.f = true;
                    bVar.f434b = i;
                } else {
                    androidx.constraintlayout.solver.b c2 = c();
                    c2.c(solverVariable, i);
                    a(c2);
                }
            } else {
                androidx.constraintlayout.solver.b c3 = c();
                c3.b(solverVariable, i);
                a(c3);
            }
        } else {
            float f = i;
            solverVariable.a(this, f);
            for (int i3 = 0; i3 < this.f442b + 1; i3++) {
                SolverVariable solverVariable2 = this.n.f440d[i3];
                if (solverVariable2 != null && solverVariable2.n && solverVariable2.o == solverVariable.f426c) {
                    solverVariable2.a(this, solverVariable2.p + f);
                }
            }
        }
    }

    public static androidx.constraintlayout.solver.b a(e eVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        return eVar.c().a(solverVariable, solverVariable2, f);
    }

    public void a(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable a2 = a(constraintWidget.a(ConstraintAnchor.Type.LEFT));
        SolverVariable a3 = a(constraintWidget.a(ConstraintAnchor.Type.TOP));
        SolverVariable a4 = a(constraintWidget.a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a5 = a(constraintWidget.a(ConstraintAnchor.Type.BOTTOM));
        SolverVariable a6 = a(constraintWidget2.a(ConstraintAnchor.Type.LEFT));
        SolverVariable a7 = a(constraintWidget2.a(ConstraintAnchor.Type.TOP));
        SolverVariable a8 = a(constraintWidget2.a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a9 = a(constraintWidget2.a(ConstraintAnchor.Type.BOTTOM));
        androidx.constraintlayout.solver.b c2 = c();
        double d2 = f;
        double d3 = i;
        c2.b(a3, a5, a7, a9, (float) (Math.sin(d2) * d3));
        a(c2);
        androidx.constraintlayout.solver.b c3 = c();
        c3.b(a2, a4, a6, a8, (float) (Math.cos(d2) * d3));
        a(c3);
    }
}
