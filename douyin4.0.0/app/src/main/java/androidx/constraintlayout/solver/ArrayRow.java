package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.b */
/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.AbstractC0381a {

    /* renamed from: g */
    private static final boolean f2744g = false;

    /* renamed from: h */
    private static final boolean f2745h = false;

    /* renamed from: e */
    public AbstractC0380a f2750e;

    /* renamed from: a */
    SolverVariable f2746a = null;

    /* renamed from: b */
    float f2747b = 0.0f;

    /* renamed from: c */
    boolean f2748c = false;

    /* renamed from: d */
    ArrayList<SolverVariable> f2749d = new ArrayList<>();

    /* renamed from: f */
    boolean f2751f = false;

    /* compiled from: ArrayRow.java */
    /* renamed from: androidx.constraintlayout.solver.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0380a {
        /* renamed from: a */
        float mo41330a(SolverVariable solverVariable, boolean z);

        /* renamed from: a */
        float mo41329a(ArrayRow bVar, boolean z);

        /* renamed from: a */
        void mo41337a();

        /* renamed from: a */
        void mo41336a(float f);

        /* renamed from: a */
        void mo41333a(SolverVariable solverVariable, float f);

        /* renamed from: a */
        void mo41332a(SolverVariable solverVariable, float f, boolean z);

        /* renamed from: a */
        boolean mo41334a(SolverVariable solverVariable);

        /* renamed from: b */
        int mo41326b(SolverVariable solverVariable);

        /* renamed from: c */
        float mo41324c(SolverVariable solverVariable);

        /* renamed from: c */
        void mo41325c();

        /* renamed from: d */
        SolverVariable mo41322d(int i);

        /* renamed from: e */
        float mo41319e(int i);

        /* renamed from: e */
        int mo41320e();

        /* renamed from: g */
        int mo41317g();

        /* renamed from: h */
        void mo41316h();
    }

    public ArrayRow() {
    }

    public ArrayRow(Cache cVar) {
        this.f2750e = new ArrayLinkedVariables(this, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41440a() {
        SolverVariable solverVariable = this.f2746a;
        return solverVariable != null && (solverVariable.f2719s == SolverVariable.Type.UNRESTRICTED || this.f2747b >= 0.0f);
    }

    public String toString() {
        return m41425b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m41425b() {
        boolean z;
        float e;
        int i;
        String str = (this.f2746a == null ? "0" : "" + this.f2746a) + " = ";
        if (this.f2747b != 0.0f) {
            str = str + this.f2747b;
            z = true;
        } else {
            z = false;
        }
        int e2 = this.f2750e.mo41320e();
        for (int i2 = 0; i2 < e2; i2++) {
            SolverVariable d = this.f2750e.mo41322d(i2);
            if (!(d == null || (e = this.f2750e.mo41319e(i2)) == 0.0f)) {
                String solverVariable = d.toString();
                if (!z) {
                    if (e < 0.0f) {
                        str = str + "- ";
                        e *= -1.0f;
                    }
                } else if (i > 0) {
                    str = str + " + ";
                } else {
                    str = str + " - ";
                    e *= -1.0f;
                }
                str = e == 1.0f ? str + solverVariable : str + e + " " + solverVariable;
                z = true;
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    /* renamed from: c */
    public void m41418c() {
        this.f2746a = null;
        this.f2750e.mo41337a();
        this.f2747b = 0.0f;
        this.f2751f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41437a(SolverVariable solverVariable) {
        return this.f2750e.mo41334a(solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m41436a(SolverVariable solverVariable, int i) {
        this.f2746a = solverVariable;
        float f = i;
        solverVariable.f2715n = f;
        this.f2747b = f;
        this.f2751f = true;
        return this;
    }

    /* renamed from: b */
    public ArrayRow m41423b(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f2747b = i * (-1);
            this.f2750e.mo41333a(solverVariable, 1.0f);
        } else {
            this.f2747b = i;
            this.f2750e.mo41333a(solverVariable, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41433a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2747b = i;
        }
        if (!z) {
            this.f2750e.mo41333a(solverVariable, -1.0f);
            this.f2750e.mo41333a(solverVariable2, 1.0f);
        } else {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ArrayRow m41416c(SolverVariable solverVariable, int i) {
        this.f2750e.mo41333a(solverVariable, i);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41431a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2747b = i;
        }
        if (!z) {
            this.f2750e.mo41333a(solverVariable, -1.0f);
            this.f2750e.mo41333a(solverVariable2, 1.0f);
            this.f2750e.mo41333a(solverVariable3, 1.0f);
        } else {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41435a(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.f2747b = i;
        this.f2750e.mo41333a(solverVariable, -1.0f);
        return this;
    }

    /* renamed from: b */
    public ArrayRow m41422b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2747b = i;
        }
        if (!z) {
            this.f2750e.mo41333a(solverVariable, -1.0f);
            this.f2750e.mo41333a(solverVariable2, 1.0f);
            this.f2750e.mo41333a(solverVariable3, -1.0f);
        } else {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41438a(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f2747b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable4, 1.0f);
            this.f2750e.mo41333a(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f2750e.mo41333a(solverVariable3, 1.0f);
            this.f2750e.mo41333a(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable4, f4);
            this.f2750e.mo41333a(solverVariable3, -f4);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41439a(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.f2747b = ((-i) - i2) + i3 + i4;
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable4, 1.0f);
            this.f2750e.mo41333a(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f2747b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable4, f4);
            this.f2750e.mo41333a(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m41432a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable4, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f2750e.mo41333a(solverVariable, 1.0f);
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2750e.mo41333a(solverVariable3, -1.0f);
            this.f2750e.mo41333a(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f2747b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f2750e.mo41333a(solverVariable, -1.0f);
            this.f2750e.mo41333a(solverVariable2, 1.0f);
            this.f2747b = i;
        } else if (f >= 1.0f) {
            this.f2750e.mo41333a(solverVariable4, -1.0f);
            this.f2750e.mo41333a(solverVariable3, 1.0f);
            this.f2747b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.f2750e.mo41333a(solverVariable, f2 * 1.0f);
            this.f2750e.mo41333a(solverVariable2, f2 * (-1.0f));
            this.f2750e.mo41333a(solverVariable3, (-1.0f) * f);
            this.f2750e.mo41333a(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f2747b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41427a(LinearSystem eVar, int i) {
        this.f2750e.mo41333a(eVar.m41411a(i, "ep"), 1.0f);
        this.f2750e.mo41333a(eVar.m41411a(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m41434a(SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        this.f2750e.mo41333a(solverVariable, -1.0f);
        this.f2750e.mo41333a(solverVariable2, f);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m41430a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2750e.mo41333a(solverVariable, -1.0f);
        this.f2750e.mo41333a(solverVariable2, 1.0f);
        this.f2750e.mo41333a(solverVariable3, f);
        this.f2750e.mo41333a(solverVariable4, -f);
        return this;
    }

    /* renamed from: b */
    public ArrayRow m41421b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2750e.mo41333a(solverVariable3, 0.5f);
        this.f2750e.mo41333a(solverVariable4, 0.5f);
        this.f2750e.mo41333a(solverVariable, -0.5f);
        this.f2750e.mo41333a(solverVariable2, -0.5f);
        this.f2747b = -f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m41415d() {
        return (this.f2746a != null ? 4 : 0) + 4 + 4 + this.f2750e.mo41317g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m41414e() {
        float f = this.f2747b;
        if (f < 0.0f) {
            this.f2747b = f * (-1.0f);
            this.f2750e.mo41325c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41428a(LinearSystem eVar) {
        boolean z;
        SolverVariable b = m41420b(eVar);
        if (b == null) {
            z = true;
        } else {
            m41424b(b);
            z = false;
        }
        if (this.f2750e.mo41320e() == 0) {
            this.f2751f = true;
        }
        return z;
    }

    /* renamed from: b */
    SolverVariable m41420b(LinearSystem eVar) {
        int e = this.f2750e.mo41320e();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i = 0; i < e; i++) {
            float e2 = this.f2750e.mo41319e(i);
            SolverVariable d = this.f2750e.mo41322d(i);
            if (d.f2719s == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null) {
                    z = m41429a(d, eVar);
                    f = e2;
                    solverVariable = d;
                } else if (f > e2) {
                    z = m41429a(d, eVar);
                    f = e2;
                    solverVariable = d;
                } else if (!z && m41429a(d, eVar)) {
                    f = e2;
                    solverVariable = d;
                    z = true;
                }
            } else if (solverVariable == null && e2 < 0.0f) {
                if (solverVariable2 == null) {
                    z2 = m41429a(d, eVar);
                    f2 = e2;
                    solverVariable2 = d;
                } else if (f2 > e2) {
                    z2 = m41429a(d, eVar);
                    f2 = e2;
                    solverVariable2 = d;
                } else if (!z2 && m41429a(d, eVar)) {
                    f2 = e2;
                    solverVariable2 = d;
                    z2 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    /* renamed from: a */
    private boolean m41429a(SolverVariable solverVariable, LinearSystem eVar) {
        return solverVariable.f2722v <= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41424b(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f2746a;
        if (solverVariable2 != null) {
            this.f2750e.mo41333a(solverVariable2, -1.0f);
            this.f2746a.f2713l = -1;
            this.f2746a = null;
        }
        float a = this.f2750e.mo41330a(solverVariable, true) * (-1.0f);
        this.f2746a = solverVariable;
        if (a != 1.0f) {
            this.f2747b /= a;
            this.f2750e.mo41336a(a);
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: f */
    public boolean mo41348f() {
        return this.f2746a == null && this.f2747b == 0.0f && this.f2750e.mo41320e() == 0;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public void mo41353a(LinearSystem eVar, ArrayRow bVar, boolean z) {
        this.f2747b += bVar.f2747b * this.f2750e.mo41329a(bVar, z);
        if (z) {
            bVar.f2746a.m41450b(this);
        }
        if (LinearSystem.f2761f && this.f2746a != null && this.f2750e.mo41320e() == 0) {
            this.f2751f = true;
            eVar.f2775j = true;
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public void mo41361a(LinearSystem eVar, SolverVariable solverVariable, boolean z) {
        if (solverVariable.f2716o) {
            this.f2747b += solverVariable.f2715n * this.f2750e.mo41324c(solverVariable);
            this.f2750e.mo41330a(solverVariable, z);
            if (z) {
                solverVariable.m41450b(this);
            }
            if (LinearSystem.f2761f && solverVariable != null && this.f2750e.mo41320e() == 0) {
                this.f2751f = true;
                eVar.f2775j = true;
            }
        }
    }

    /* renamed from: b */
    public void m41419b(LinearSystem eVar, SolverVariable solverVariable, boolean z) {
        if (solverVariable.f2723w) {
            float c = this.f2750e.mo41324c(solverVariable);
            this.f2747b += solverVariable.f2725y * c;
            this.f2750e.mo41330a(solverVariable, z);
            if (z) {
                solverVariable.m41450b(this);
            }
            this.f2750e.mo41332a(eVar.f2782q.f2755d[solverVariable.f2724x], c, z);
            if (LinearSystem.f2761f && solverVariable != null && this.f2750e.mo41320e() == 0) {
                this.f2751f = true;
                eVar.f2775j = true;
            }
        }
    }

    /* renamed from: a */
    private SolverVariable m41426a(boolean[] zArr, SolverVariable solverVariable) {
        int e = this.f2750e.mo41320e();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < e; i++) {
            float e2 = this.f2750e.mo41319e(i);
            if (e2 < 0.0f) {
                SolverVariable d = this.f2750e.mo41322d(i);
                if ((zArr == null || !zArr[d.f2712k]) && d != solverVariable && ((d.f2719s == SolverVariable.Type.SLACK || d.f2719s == SolverVariable.Type.ERROR) && e2 < f)) {
                    f = e2;
                    solverVariable2 = d;
                }
            }
        }
        return solverVariable2;
    }

    /* renamed from: c */
    public SolverVariable m41417c(SolverVariable solverVariable) {
        return m41426a((boolean[]) null, solverVariable);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public SolverVariable mo41352a(LinearSystem eVar, boolean[] zArr) {
        return m41426a(zArr, (SolverVariable) null);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: g */
    public void mo41346g() {
        this.f2750e.mo41337a();
        this.f2746a = null;
        this.f2747b = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: a */
    public void mo41362a(LinearSystem.AbstractC0381a aVar) {
        if (aVar instanceof ArrayRow) {
            ArrayRow bVar = (ArrayRow) aVar;
            this.f2746a = null;
            this.f2750e.mo41337a();
            for (int i = 0; i < bVar.f2750e.mo41320e(); i++) {
                this.f2750e.mo41332a(bVar.f2750e.mo41322d(i), bVar.f2750e.mo41319e(i), true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: d */
    public void mo41350d(SolverVariable solverVariable) {
        float f = 1.0f;
        if (solverVariable.f2714m != 1) {
            if (solverVariable.f2714m == 2) {
                f = 1000.0f;
            } else if (solverVariable.f2714m == 3) {
                f = 1000000.0f;
            } else if (solverVariable.f2714m == 4) {
                f = 1.0E9f;
            } else if (solverVariable.f2714m == 5) {
                f = 1.0E12f;
            }
        }
        this.f2750e.mo41333a(solverVariable, f);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: h */
    public SolverVariable mo41359h() {
        return this.f2746a;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0381a
    /* renamed from: c */
    public void mo41360c(LinearSystem eVar) {
        if (eVar.f2777l.length != 0) {
            boolean z = false;
            while (!z) {
                int e = this.f2750e.mo41320e();
                for (int i = 0; i < e; i++) {
                    SolverVariable d = this.f2750e.mo41322d(i);
                    if (d.f2713l != -1 || d.f2716o || d.f2723w) {
                        this.f2749d.add(d);
                    }
                }
                int size = this.f2749d.size();
                if (size > 0) {
                    for (int i2 = 0; i2 < size; i2++) {
                        SolverVariable solverVariable = this.f2749d.get(i2);
                        if (solverVariable.f2716o) {
                            mo41361a(eVar, solverVariable, true);
                        } else if (solverVariable.f2723w) {
                            m41419b(eVar, solverVariable, true);
                        } else {
                            mo41353a(eVar, eVar.f2777l[solverVariable.f2713l], true);
                        }
                    }
                    this.f2749d.clear();
                } else {
                    z = true;
                }
            }
            if (LinearSystem.f2761f && this.f2746a != null && this.f2750e.mo41320e() == 0) {
                this.f2751f = true;
                eVar.f2775j = true;
            }
        }
    }
}
