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
    public static final boolean f2756a = false;

    /* renamed from: b */
    public static final boolean f2757b = false;

    /* renamed from: c */
    public static final boolean f2758c = false;

    /* renamed from: d */
    public static boolean f2759d = false;

    /* renamed from: e */
    public static boolean f2760e = true;

    /* renamed from: f */
    public static boolean f2761f = true;

    /* renamed from: g */
    public static boolean f2762g = true;

    /* renamed from: h */
    public static boolean f2763h = true;

    /* renamed from: i */
    public static boolean f2764i = false;

    /* renamed from: r */
    public static Metrics f2765r = null;

    /* renamed from: s */
    public static long f2766s = 0;

    /* renamed from: t */
    public static long f2767t = 0;

    /* renamed from: u */
    private static final boolean f2768u = false;

    /* renamed from: v */
    private static int f2769v = 1000;

    /* renamed from: A */
    private boolean[] f2770A;

    /* renamed from: B */
    private int f2771B;

    /* renamed from: E */
    private AbstractC0381a f2774E;

    /* renamed from: l */
    ArrayRow[] f2777l;

    /* renamed from: z */
    private int f2786z;

    /* renamed from: j */
    public boolean f2775j = false;

    /* renamed from: k */
    int f2776k = 0;

    /* renamed from: w */
    private HashMap<String, SolverVariable> f2783w = null;

    /* renamed from: y */
    private int f2785y = 32;

    /* renamed from: m */
    public boolean f2778m = false;

    /* renamed from: n */
    public boolean f2779n = false;

    /* renamed from: o */
    int f2780o = 1;

    /* renamed from: p */
    int f2781p = 0;

    /* renamed from: C */
    private SolverVariable[] f2772C = new SolverVariable[f2769v];

    /* renamed from: D */
    private int f2773D = 0;

    /* renamed from: q */
    final Cache f2782q = new Cache();

    /* renamed from: x */
    private AbstractC0381a f2784x = new PriorityGoalRow(this.f2782q);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* renamed from: androidx.constraintlayout.solver.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0381a {
        /* renamed from: a */
        SolverVariable mo41352a(LinearSystem eVar, boolean[] zArr);

        /* renamed from: a */
        void mo41362a(AbstractC0381a aVar);

        /* renamed from: a */
        void mo41361a(LinearSystem eVar, SolverVariable solverVariable, boolean z);

        /* renamed from: a */
        void mo41353a(LinearSystem eVar, ArrayRow bVar, boolean z);

        /* renamed from: c */
        void mo41360c(LinearSystem eVar);

        /* renamed from: d */
        void mo41350d(SolverVariable solverVariable);

        /* renamed from: f */
        boolean mo41348f();

        /* renamed from: g */
        void mo41346g();

        /* renamed from: h */
        SolverVariable mo41359h();
    }

    /* renamed from: c */
    private String m41383c(int i) {
        return i == 1 ? "LOW" : i == 2 ? "MEDIUM" : i == 3 ? "HIGH" : i == 4 ? "HIGHEST" : i == 5 ? "EQUALITY" : i == 8 ? "FIXED" : i == 6 ? "BARRIER" : "NONE";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* renamed from: androidx.constraintlayout.solver.e$b */
    /* loaded from: classes.dex */
    public class C0382b extends ArrayRow {
        public C0382b(Cache cVar) {
            this.f2750e = new SolverVariableValues(this, cVar);
        }
    }

    public LinearSystem() {
        int i = this.f2785y;
        this.f2786z = i;
        this.f2777l = null;
        this.f2770A = new boolean[i];
        this.f2771B = i;
        this.f2777l = new ArrayRow[i];
        m41366q();
        if (f2764i) {
            this.f2774E = new C0382b(this.f2782q);
        } else {
            this.f2774E = new ArrayRow(this.f2782q);
        }
    }

    /* renamed from: a */
    public void m41397a(Metrics fVar) {
        f2765r = fVar;
    }

    /* renamed from: a */
    public static Metrics m41413a() {
        return f2765r;
    }

    /* renamed from: p */
    private void m41367p() {
        this.f2785y *= 2;
        this.f2777l = (ArrayRow[]) Arrays.copyOf(this.f2777l, this.f2785y);
        Cache cVar = this.f2782q;
        cVar.f2755d = (SolverVariable[]) Arrays.copyOf(cVar.f2755d, this.f2785y);
        int i = this.f2785y;
        this.f2770A = new boolean[i];
        this.f2786z = i;
        this.f2771B = i;
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2812h++;
            Metrics fVar2 = f2765r;
            fVar2.f2824t = Math.max(fVar2.f2824t, this.f2785y);
            Metrics fVar3 = f2765r;
            fVar3.f2797J = fVar3.f2824t;
        }
    }

    /* renamed from: q */
    private void m41366q() {
        int i = 0;
        if (f2764i) {
            while (i < this.f2781p) {
                ArrayRow bVar = this.f2777l[i];
                if (bVar != null) {
                    this.f2782q.f2752a.mo41356a(bVar);
                }
                this.f2777l[i] = null;
                i++;
            }
            return;
        }
        while (i < this.f2781p) {
            ArrayRow bVar2 = this.f2777l[i];
            if (bVar2 != null) {
                this.f2782q.f2753b.mo41356a(bVar2);
            }
            this.f2777l[i] = null;
            i++;
        }
    }

    /* renamed from: b */
    public void m41392b() {
        for (int i = 0; i < this.f2782q.f2755d.length; i++) {
            SolverVariable solverVariable = this.f2782q.f2755d[i];
            if (solverVariable != null) {
                solverVariable.m41448d();
            }
        }
        this.f2782q.f2754c.mo41355a(this.f2772C, this.f2773D);
        this.f2773D = 0;
        Arrays.fill(this.f2782q.f2755d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f2783w;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f2776k = 0;
        this.f2784x.mo41346g();
        this.f2780o = 1;
        for (int i2 = 0; i2 < this.f2781p; i2++) {
            ArrayRow[] bVarArr = this.f2777l;
            if (bVarArr[i2] != null) {
                bVarArr[i2].f2748c = false;
            }
        }
        m41366q();
        this.f2781p = 0;
        if (f2764i) {
            this.f2774E = new C0382b(this.f2782q);
        } else {
            this.f2774E = new ArrayRow(this.f2782q);
        }
    }

    /* renamed from: a */
    public SolverVariable m41395a(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f2780o + 1 >= this.f2786z) {
            m41367p();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.m41160g();
            if (solverVariable == null) {
                constraintAnchor.m41176a(this.f2782q);
                solverVariable = constraintAnchor.m41160g();
            }
            if (solverVariable.f2712k == -1 || solverVariable.f2712k > this.f2776k || this.f2782q.f2755d[solverVariable.f2712k] == null) {
                if (solverVariable.f2712k != -1) {
                    solverVariable.m41448d();
                }
                this.f2776k++;
                this.f2780o++;
                solverVariable.f2712k = this.f2776k;
                solverVariable.f2719s = SolverVariable.Type.UNRESTRICTED;
                this.f2782q.f2755d[this.f2776k] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: c */
    public ArrayRow m41384c() {
        ArrayRow bVar;
        if (f2764i) {
            bVar = this.f2782q.f2752a.mo41357a();
            if (bVar == null) {
                bVar = new C0382b(this.f2782q);
                f2767t++;
            } else {
                bVar.m41418c();
            }
        } else {
            bVar = this.f2782q.f2753b.mo41357a();
            if (bVar == null) {
                bVar = new ArrayRow(this.f2782q);
                f2766s++;
            } else {
                bVar.m41418c();
            }
        }
        SolverVariable.m41459a();
        return bVar;
    }

    /* renamed from: d */
    public SolverVariable m41380d() {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2822r++;
        }
        if (this.f2780o + 1 >= this.f2786z) {
            m41367p();
        }
        SolverVariable a = m41410a(SolverVariable.Type.SLACK, (String) null);
        this.f2776k++;
        this.f2780o++;
        a.f2712k = this.f2776k;
        this.f2782q.f2755d[this.f2776k] = a;
        return a;
    }

    /* renamed from: e */
    public SolverVariable m41378e() {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2823s++;
        }
        if (this.f2780o + 1 >= this.f2786z) {
            m41367p();
        }
        SolverVariable a = m41410a(SolverVariable.Type.SLACK, (String) null);
        this.f2776k++;
        this.f2780o++;
        a.f2712k = this.f2776k;
        this.f2782q.f2755d[this.f2776k] = a;
        return a;
    }

    /* renamed from: c */
    private void m41381c(ArrayRow bVar) {
        bVar.m41427a(this, 0);
    }

    /* renamed from: a */
    private void m41402a(ArrayRow bVar, int i) {
        m41401a(bVar, i, 0);
    }

    /* renamed from: a */
    void m41401a(ArrayRow bVar, int i, int i2) {
        bVar.m41416c(m41411a(i2, (String) null), i);
    }

    /* renamed from: b */
    private SolverVariable m41385b(String str, SolverVariable.Type type) {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2820p++;
        }
        if (this.f2780o + 1 >= this.f2786z) {
            m41367p();
        }
        SolverVariable a = m41410a(type, (String) null);
        a.m41453a(str);
        this.f2776k++;
        this.f2780o++;
        a.f2712k = this.f2776k;
        if (this.f2783w == null) {
            this.f2783w = new HashMap<>();
        }
        this.f2783w.put(str, a);
        this.f2782q.f2755d[this.f2776k] = a;
        return a;
    }

    /* renamed from: a */
    public SolverVariable m41411a(int i, String str) {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2821q++;
        }
        if (this.f2780o + 1 >= this.f2786z) {
            m41367p();
        }
        SolverVariable a = m41410a(SolverVariable.Type.ERROR, str);
        this.f2776k++;
        this.f2780o++;
        a.f2712k = this.f2776k;
        a.f2714m = i;
        this.f2782q.f2755d[this.f2776k] = a;
        this.f2784x.mo41350d(a);
        return a;
    }

    /* renamed from: a */
    private SolverVariable m41410a(SolverVariable.Type type, String str) {
        SolverVariable a = this.f2782q.f2754c.mo41357a();
        if (a == null) {
            a = new SolverVariable(type, str);
            a.m41458a(type, str);
        } else {
            a.m41448d();
            a.m41458a(type, str);
        }
        int i = this.f2773D;
        int i2 = f2769v;
        if (i >= i2) {
            f2769v = i2 * 2;
            this.f2772C = (SolverVariable[]) Arrays.copyOf(this.f2772C, f2769v);
        }
        SolverVariable[] solverVariableArr = this.f2772C;
        int i3 = this.f2773D;
        this.f2773D = i3 + 1;
        solverVariableArr[i3] = a;
        return a;
    }

    /* renamed from: f */
    AbstractC0381a m41377f() {
        return this.f2784x;
    }

    /* renamed from: a */
    ArrayRow m41412a(int i) {
        return this.f2777l[i];
    }

    /* renamed from: a */
    float m41394a(String str) {
        SolverVariable a = m41393a(str, SolverVariable.Type.UNRESTRICTED);
        if (a == null) {
            return 0.0f;
        }
        return a.f2715n;
    }

    /* renamed from: b */
    public int m41386b(Object obj) {
        SolverVariable g = ((ConstraintAnchor) obj).m41160g();
        if (g != null) {
            return (int) (g.f2715n + 0.5f);
        }
        return 0;
    }

    /* renamed from: a */
    SolverVariable m41393a(String str, SolverVariable.Type type) {
        if (this.f2783w == null) {
            this.f2783w = new HashMap<>();
        }
        SolverVariable solverVariable = this.f2783w.get(str);
        return solverVariable == null ? m41385b(str, type) : solverVariable;
    }

    /* renamed from: g */
    public void m41376g() throws Exception {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2813i++;
        }
        if (this.f2784x.mo41348f()) {
            m41365r();
        } else if (this.f2778m || this.f2779n) {
            Metrics fVar2 = f2765r;
            if (fVar2 != null) {
                fVar2.f2826v++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f2781p) {
                    z = true;
                    break;
                } else if (!this.f2777l[i].f2751f) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m41400a(this.f2784x);
                return;
            }
            Metrics fVar3 = f2765r;
            if (fVar3 != null) {
                fVar3.f2825u++;
            }
            m41365r();
        } else {
            m41400a(this.f2784x);
        }
    }

    /* renamed from: a */
    void m41400a(AbstractC0381a aVar) throws Exception {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2830z++;
            Metrics fVar2 = f2765r;
            fVar2.f2788A = Math.max(fVar2.f2788A, this.f2780o);
            Metrics fVar3 = f2765r;
            fVar3.f2789B = Math.max(fVar3.f2789B, this.f2781p);
        }
        m41387b(aVar);
        m41399a(aVar, false);
        m41365r();
    }

    /* renamed from: h */
    final void m41375h() {
        int i;
        int i2 = 0;
        while (i2 < this.f2781p) {
            ArrayRow bVar = this.f2777l[i2];
            if (bVar.f2750e.mo41320e() == 0) {
                bVar.f2751f = true;
            }
            if (bVar.f2751f) {
                bVar.f2746a.f2715n = bVar.f2747b;
                bVar.f2746a.m41450b(bVar);
                int i3 = i2;
                while (true) {
                    i = this.f2781p;
                    if (i3 >= i - 1) {
                        break;
                    }
                    ArrayRow[] bVarArr = this.f2777l;
                    int i4 = i3 + 1;
                    bVarArr[i3] = bVarArr[i4];
                    i3 = i4;
                }
                this.f2777l[i - 1] = null;
                this.f2781p = i - 1;
                i2--;
                if (f2764i) {
                    this.f2782q.f2752a.mo41356a(bVar);
                } else {
                    this.f2782q.f2753b.mo41356a(bVar);
                }
            }
            i2++;
        }
    }

    /* renamed from: a */
    public void m41403a(ArrayRow bVar) {
        SolverVariable c;
        if (bVar != null) {
            Metrics fVar = f2765r;
            if (fVar != null) {
                fVar.f2814j++;
                if (bVar.f2751f) {
                    f2765r.f2815k++;
                }
            }
            if (this.f2781p + 1 >= this.f2771B || this.f2780o + 1 >= this.f2786z) {
                m41367p();
            }
            boolean z = false;
            if (!bVar.f2751f) {
                bVar.mo41360c(this);
                if (!bVar.mo41348f()) {
                    bVar.m41414e();
                    if (bVar.m41428a(this)) {
                        SolverVariable e = m41378e();
                        bVar.f2746a = e;
                        int i = this.f2781p;
                        m41379d(bVar);
                        if (this.f2781p == i + 1) {
                            this.f2774E.mo41362a(bVar);
                            m41399a(this.f2774E, true);
                            if (e.f2713l == -1) {
                                if (bVar.f2746a == e && (c = bVar.m41417c(e)) != null) {
                                    Metrics fVar2 = f2765r;
                                    if (fVar2 != null) {
                                        fVar2.f2818n++;
                                    }
                                    bVar.m41424b(c);
                                }
                                if (!bVar.f2751f) {
                                    bVar.f2746a.m41454a(this, bVar);
                                }
                                if (f2764i) {
                                    this.f2782q.f2752a.mo41356a(bVar);
                                } else {
                                    this.f2782q.f2753b.mo41356a(bVar);
                                }
                                this.f2781p--;
                            }
                            z = true;
                        }
                    }
                    if (!bVar.m41440a()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m41379d(bVar);
            }
        }
    }

    /* renamed from: d */
    private final void m41379d(ArrayRow bVar) {
        int i;
        if (!f2761f || !bVar.f2751f) {
            this.f2777l[this.f2781p] = bVar;
            SolverVariable solverVariable = bVar.f2746a;
            int i2 = this.f2781p;
            solverVariable.f2713l = i2;
            this.f2781p = i2 + 1;
            bVar.f2746a.m41454a(this, bVar);
        } else {
            bVar.f2746a.m41456a(this, bVar.f2747b);
        }
        if (f2761f && this.f2775j) {
            int i3 = 0;
            while (i3 < this.f2781p) {
                if (this.f2777l[i3] == null) {
                    System.out.println("WTF");
                }
                ArrayRow[] bVarArr = this.f2777l;
                if (bVarArr[i3] != null && bVarArr[i3].f2751f) {
                    ArrayRow bVar2 = this.f2777l[i3];
                    bVar2.f2746a.m41456a(this, bVar2.f2747b);
                    if (f2764i) {
                        this.f2782q.f2752a.mo41356a(bVar2);
                    } else {
                        this.f2782q.f2753b.mo41356a(bVar2);
                    }
                    this.f2777l[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f2781p;
                        if (i4 >= i) {
                            break;
                        }
                        ArrayRow[] bVarArr2 = this.f2777l;
                        int i6 = i4 - 1;
                        bVarArr2[i6] = bVarArr2[i4];
                        if (bVarArr2[i6].f2746a.f2713l == i4) {
                            this.f2777l[i6].f2746a.f2713l = i6;
                        }
                        i4++;
                        i5 = i4;
                    }
                    if (i5 < i) {
                        this.f2777l[i5] = null;
                    }
                    this.f2781p--;
                    i3--;
                }
                i3++;
            }
            this.f2775j = false;
        }
    }

    /* renamed from: b */
    public void m41388b(ArrayRow bVar) {
        int i;
        if (bVar.f2751f && bVar.f2746a != null) {
            if (bVar.f2746a.f2713l != -1) {
                int i2 = bVar.f2746a.f2713l;
                while (true) {
                    i = this.f2781p;
                    if (i2 >= i - 1) {
                        break;
                    }
                    int i3 = i2 + 1;
                    SolverVariable solverVariable = this.f2777l[i3].f2746a;
                    if (solverVariable.f2713l == i3) {
                        solverVariable.f2713l = i2;
                    }
                    ArrayRow[] bVarArr = this.f2777l;
                    bVarArr[i2] = bVarArr[i3];
                    i2 = i3;
                }
                this.f2781p = i - 1;
            }
            if (!bVar.f2746a.f2716o) {
                bVar.f2746a.m41456a(this, bVar.f2747b);
            }
            if (f2764i) {
                this.f2782q.f2752a.mo41356a(bVar);
            } else {
                this.f2782q.f2753b.mo41356a(bVar);
            }
        }
    }

    /* renamed from: a */
    private final int m41399a(AbstractC0381a aVar, boolean z) {
        Metrics fVar = f2765r;
        if (fVar != null) {
            fVar.f2816l++;
        }
        for (int i = 0; i < this.f2780o; i++) {
            this.f2770A[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics fVar2 = f2765r;
            if (fVar2 != null) {
                fVar2.f2817m++;
            }
            i2++;
            if (i2 >= this.f2780o * 2) {
                return i2;
            }
            if (aVar.mo41359h() != null) {
                this.f2770A[aVar.mo41359h().f2712k] = true;
            }
            SolverVariable a = aVar.mo41352a(this, this.f2770A);
            if (a != null) {
                if (this.f2770A[a.f2712k]) {
                    return i2;
                }
                this.f2770A[a.f2712k] = true;
            }
            if (a != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.f2781p; i4++) {
                    ArrayRow bVar = this.f2777l[i4];
                    if (bVar.f2746a.f2719s != SolverVariable.Type.UNRESTRICTED && !bVar.f2751f && bVar.m41437a(a)) {
                        float c = bVar.f2750e.mo41324c(a);
                        if (c < 0.0f) {
                            float f2 = (-bVar.f2747b) / c;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    ArrayRow bVar2 = this.f2777l[i3];
                    bVar2.f2746a.f2713l = -1;
                    Metrics fVar3 = f2765r;
                    if (fVar3 != null) {
                        fVar3.f2818n++;
                    }
                    bVar2.m41424b(a);
                    bVar2.f2746a.f2713l = i3;
                    bVar2.f2746a.m41454a(this, bVar2);
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: b */
    private int m41387b(AbstractC0381a aVar) throws Exception {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f2781p) {
                z = false;
                break;
            } else if (this.f2777l[i].f2746a.f2719s != SolverVariable.Type.UNRESTRICTED && this.f2777l[i].f2747b < 0.0f) {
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
            Metrics fVar = f2765r;
            if (fVar != null) {
                fVar.f2819o++;
            }
            i2++;
            int i3 = -1;
            int i4 = -1;
            float f = Float.MAX_VALUE;
            int i5 = 0;
            for (int i6 = 0; i6 < this.f2781p; i6++) {
                ArrayRow bVar = this.f2777l[i6];
                if (bVar.f2746a.f2719s != SolverVariable.Type.UNRESTRICTED && !bVar.f2751f && bVar.f2747b < 0.0f) {
                    int i7 = 9;
                    if (f2763h) {
                        int e = bVar.f2750e.mo41320e();
                        int i8 = i5;
                        float f2 = f;
                        int i9 = i4;
                        int i10 = i3;
                        int i11 = 0;
                        while (i11 < e) {
                            SolverVariable d = bVar.f2750e.mo41322d(i11);
                            float c = bVar.f2750e.mo41324c(d);
                            if (c > 0.0f) {
                                int i12 = i8;
                                int i13 = 0;
                                while (i13 < i7) {
                                    float f3 = d.f2717q[i13] / c;
                                    if ((f3 < f2 && i13 == i12) || i13 > i12) {
                                        i10 = i6;
                                        i9 = d.f2712k;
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
                        for (int i14 = 1; i14 < this.f2780o; i14++) {
                            SolverVariable solverVariable = this.f2782q.f2755d[i14];
                            float c2 = bVar.f2750e.mo41324c(solverVariable);
                            if (c2 > 0.0f) {
                                for (int i15 = 0; i15 < 9; i15++) {
                                    float f4 = solverVariable.f2717q[i15] / c2;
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
                ArrayRow bVar2 = this.f2777l[i3];
                bVar2.f2746a.f2713l = -1;
                Metrics fVar2 = f2765r;
                if (fVar2 != null) {
                    fVar2.f2818n++;
                }
                bVar2.m41424b(this.f2782q.f2755d[i4]);
                bVar2.f2746a.f2713l = i3;
                bVar2.f2746a.m41454a(this, bVar2);
            } else {
                z2 = true;
            }
            if (i2 > this.f2780o / 2) {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: r */
    private void m41365r() {
        for (int i = 0; i < this.f2781p; i++) {
            ArrayRow bVar = this.f2777l[i];
            bVar.f2746a.f2715n = bVar.f2747b;
        }
    }

    /* renamed from: s */
    private void m41364s() {
        m41363t();
        String str = "";
        for (int i = 0; i < this.f2781p; i++) {
            str = (str + this.f2777l[i]) + "\n";
        }
        System.out.println(str + this.f2784x + "\n");
    }

    /* renamed from: i */
    public void m41374i() {
        m41363t();
        String str = " num vars " + this.f2776k + "\n";
        for (int i = 0; i < this.f2776k + 1; i++) {
            SolverVariable solverVariable = this.f2782q.f2755d[i];
            if (solverVariable != null && solverVariable.f2716o) {
                str = str + " $[" + i + "] => " + solverVariable + " = " + solverVariable.f2715n + "\n";
            }
        }
        String str2 = str + "\n";
        for (int i2 = 0; i2 < this.f2776k + 1; i2++) {
            SolverVariable solverVariable2 = this.f2782q.f2755d[i2];
            if (solverVariable2 != null && solverVariable2.f2723w) {
                str2 = str2 + " ~[" + i2 + "] => " + solverVariable2 + " = " + this.f2782q.f2755d[solverVariable2.f2724x] + " + " + solverVariable2.f2725y + "\n";
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i3 = 0; i3 < this.f2781p; i3++) {
            str3 = (str3 + this.f2777l[i3].m41425b()) + "\n #  ";
        }
        if (this.f2784x != null) {
            str3 = str3 + "Goal: " + this.f2784x + "\n";
        }
        System.out.println(str3);
    }

    /* renamed from: j */
    public void m41373j() {
        m41363t();
        String str = "";
        for (int i = 0; i < this.f2781p; i++) {
            if (this.f2777l[i].f2746a.f2719s == SolverVariable.Type.UNRESTRICTED) {
                str = (str + this.f2777l[i].m41425b()) + "\n";
            }
        }
        System.out.println(str + this.f2784x + "\n");
    }

    /* renamed from: k */
    public int m41372k() {
        int i = 0;
        for (int i2 = 0; i2 < this.f2781p; i2++) {
            ArrayRow[] bVarArr = this.f2777l;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m41415d();
            }
        }
        return i;
    }

    /* renamed from: l */
    public int m41371l() {
        return this.f2781p;
    }

    /* renamed from: m */
    public int m41370m() {
        return this.f2776k;
    }

    /* renamed from: n */
    void m41369n() {
        int i = 0;
        for (int i2 = 0; i2 < this.f2785y; i2++) {
            ArrayRow[] bVarArr = this.f2777l;
            if (bVarArr[i2] != null) {
                i += bVarArr[i2].m41415d();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f2781p; i4++) {
            ArrayRow[] bVarArr2 = this.f2777l;
            if (bVarArr2[i4] != null) {
                i3 += bVarArr2[i4].m41415d();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.f2785y);
        sb.append(" (");
        int i5 = this.f2785y;
        sb.append(m41391b(i5 * i5));
        sb.append(") -- row sizes: ");
        sb.append(m41391b(i));
        sb.append(", actual size: ");
        sb.append(m41391b(i3));
        sb.append(" rows: ");
        sb.append(this.f2781p);
        sb.append("/");
        sb.append(this.f2771B);
        sb.append(" cols: ");
        sb.append(this.f2780o);
        sb.append("/");
        sb.append(this.f2786z);
        sb.append(" ");
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(m41391b(0));
        printStream.println(sb.toString());
    }

    /* renamed from: t */
    private void m41363t() {
        System.out.println("Display Rows (" + this.f2781p + "x" + this.f2780o + ")\n");
    }

    /* renamed from: b */
    private String m41391b(int i) {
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

    /* renamed from: o */
    public Cache m41368o() {
        return this.f2782q;
    }

    /* renamed from: a */
    public void m41406a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m41384c();
        SolverVariable d = m41380d();
        d.f2714m = 0;
        c.m41431a(solverVariable, solverVariable2, d, i);
        if (i2 != 8) {
            m41401a(c, (int) (c.f2750e.mo41324c(d) * (-1.0f)), i2);
        }
        m41403a(c);
    }

    /* renamed from: a */
    public void m41405a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow c = m41384c();
        SolverVariable d = m41380d();
        d.f2714m = 0;
        c.m41431a(solverVariable, solverVariable2, d, i);
        m41403a(c);
    }

    /* renamed from: b */
    public void m41390b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow c = m41384c();
        SolverVariable d = m41380d();
        d.f2714m = 0;
        c.m41422b(solverVariable, solverVariable2, d, i);
        if (i2 != 8) {
            m41401a(c, (int) (c.f2750e.mo41324c(d) * (-1.0f)), i2);
        }
        m41403a(c);
    }

    /* renamed from: b */
    public void m41389b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow c = m41384c();
        SolverVariable d = m41380d();
        d.f2714m = 0;
        c.m41422b(solverVariable, solverVariable2, d, i);
        m41403a(c);
    }

    /* renamed from: a */
    public void m41407a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow c = m41384c();
        c.m41432a(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 8) {
            c.m41427a(this, i3);
        }
        m41403a(c);
    }

    /* renamed from: a */
    public void m41404a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        ArrayRow c = m41384c();
        c.m41430a(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 8) {
            c.m41427a(this, i);
        }
        m41403a(c);
    }

    /* renamed from: a */
    public void m41408a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        if (solverVariable.f2713l == -1 && i == 0) {
            if (solverVariable2.f2723w) {
                float f = solverVariable2.f2725y;
                solverVariable2 = this.f2782q.f2755d[solverVariable2.f2724x];
            }
            if (solverVariable.f2723w) {
                float f2 = solverVariable.f2725y;
                SolverVariable solverVariable3 = this.f2782q.f2755d[solverVariable.f2724x];
                return;
            }
            solverVariable.m41455a(this, solverVariable2, 0.0f);
            return;
        }
        m41382c(solverVariable, solverVariable2, i, 8);
    }

    /* renamed from: c */
    public ArrayRow m41382c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (!f2760e || i2 != 8 || !solverVariable2.f2716o || solverVariable.f2713l != -1) {
            ArrayRow c = m41384c();
            c.m41433a(solverVariable, solverVariable2, i);
            if (i2 != 8) {
                c.m41427a(this, i2);
            }
            m41403a(c);
            return c;
        }
        solverVariable.m41456a(this, solverVariable2.f2715n + i);
        return null;
    }

    /* renamed from: a */
    public void m41409a(SolverVariable solverVariable, int i) {
        if (!f2760e || solverVariable.f2713l != -1) {
            int i2 = solverVariable.f2713l;
            if (solverVariable.f2713l != -1) {
                ArrayRow bVar = this.f2777l[i2];
                if (bVar.f2751f) {
                    bVar.f2747b = i;
                } else if (bVar.f2750e.mo41320e() == 0) {
                    bVar.f2751f = true;
                    bVar.f2747b = i;
                } else {
                    ArrayRow c = m41384c();
                    c.m41423b(solverVariable, i);
                    m41403a(c);
                }
            } else {
                ArrayRow c2 = m41384c();
                c2.m41436a(solverVariable, i);
                m41403a(c2);
            }
        } else {
            float f = i;
            solverVariable.m41456a(this, f);
            for (int i3 = 0; i3 < this.f2776k + 1; i3++) {
                SolverVariable solverVariable2 = this.f2782q.f2755d[i3];
                if (solverVariable2 != null && solverVariable2.f2723w && solverVariable2.f2724x == solverVariable.f2712k) {
                    solverVariable2.m41456a(this, solverVariable2.f2725y + f);
                }
            }
        }
    }

    /* renamed from: a */
    public static ArrayRow m41398a(LinearSystem eVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        return eVar.m41384c().m41434a(solverVariable, solverVariable2, f);
    }

    /* renamed from: a */
    public void m41396a(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        SolverVariable a = m41395a(constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT));
        SolverVariable a2 = m41395a(constraintWidget.mo40804a(ConstraintAnchor.Type.TOP));
        SolverVariable a3 = m41395a(constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a4 = m41395a(constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM));
        SolverVariable a5 = m41395a(constraintWidget2.mo40804a(ConstraintAnchor.Type.LEFT));
        SolverVariable a6 = m41395a(constraintWidget2.mo40804a(ConstraintAnchor.Type.TOP));
        SolverVariable a7 = m41395a(constraintWidget2.mo40804a(ConstraintAnchor.Type.RIGHT));
        SolverVariable a8 = m41395a(constraintWidget2.mo40804a(ConstraintAnchor.Type.BOTTOM));
        ArrayRow c = m41384c();
        double d = f;
        double d2 = i;
        c.m41421b(a2, a4, a6, a8, (float) (Math.sin(d) * d2));
        m41403a(c);
        ArrayRow c2 = m41384c();
        c2.m41421b(a, a3, a5, a7, (float) (Math.cos(d) * d2));
        m41403a(c2);
    }
}
