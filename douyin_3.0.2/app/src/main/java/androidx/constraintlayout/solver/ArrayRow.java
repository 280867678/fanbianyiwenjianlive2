package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;

/* renamed from: androidx.constraintlayout.solver.b */
/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.AbstractC0302a {

    /* renamed from: f */
    private static final boolean f1952f = false;

    /* renamed from: g */
    private static final float f1953g = 0.001f;

    /* renamed from: d */
    public final ArrayLinkedVariables f1957d;

    /* renamed from: a */
    SolverVariable f1954a = null;

    /* renamed from: b */
    float f1955b = 0.0f;

    /* renamed from: c */
    boolean f1956c = false;

    /* renamed from: e */
    boolean f1958e = false;

    public ArrayRow(Cache cVar) {
        this.f1957d = new ArrayLinkedVariables(this, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37134a() {
        SolverVariable solverVariable = this.f1954a;
        return solverVariable != null && (solverVariable.f1931o == SolverVariable.Type.UNRESTRICTED || this.f1955b >= 0.0f);
    }

    public String toString() {
        return m37121b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m37121b() {
        boolean z;
        float b;
        int i;
        String str = (this.f1954a == null ? "0" : "" + this.f1954a) + " = ";
        if (this.f1955b != 0.0f) {
            str = str + this.f1955b;
            z = true;
        } else {
            z = false;
        }
        int i2 = this.f1957d.f1941a;
        for (int i3 = 0; i3 < i2; i3++) {
            SolverVariable a = this.f1957d.m37151a(i3);
            if (!(a == null || (b = this.f1957d.m37140b(i3)) == 0.0f)) {
                String solverVariable = a.toString();
                if (!z) {
                    if (b < 0.0f) {
                        str = str + "- ";
                        b *= -1.0f;
                    }
                } else if (i > 0) {
                    str = str + " + ";
                } else {
                    str = str + " - ";
                    b *= -1.0f;
                }
                str = b == 1.0f ? str + solverVariable : str + b + " " + solverVariable;
                z = true;
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    /* renamed from: c */
    public void m37116c() {
        this.f1954a = null;
        this.f1957d.m37153a();
        this.f1955b = 0.0f;
        this.f1958e = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37131a(SolverVariable solverVariable) {
        return this.f1957d.m37150a(solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m37130a(SolverVariable solverVariable, int i) {
        this.f1954a = solverVariable;
        float f = i;
        solverVariable.f1929l = f;
        this.f1955b = f;
        this.f1958e = true;
        return this;
    }

    /* renamed from: b */
    public ArrayRow m37119b(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f1955b = i * (-1);
            this.f1957d.m37149a(solverVariable, 1.0f);
        } else {
            this.f1955b = i;
            this.f1957d.m37149a(solverVariable, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37128a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f1955b = i;
        }
        if (!z) {
            this.f1957d.m37149a(solverVariable, -1.0f);
            this.f1957d.m37149a(solverVariable2, 1.0f);
        } else {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ArrayRow m37114c(SolverVariable solverVariable, int i) {
        this.f1957d.m37149a(solverVariable, i);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37125a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f1955b = i;
        }
        if (!z) {
            this.f1957d.m37149a(solverVariable, -1.0f);
            this.f1957d.m37149a(solverVariable2, 1.0f);
            this.f1957d.m37149a(solverVariable3, 1.0f);
        } else {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37129a(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.f1955b = i;
        this.f1957d.m37149a(solverVariable, -1.0f);
        return this;
    }

    /* renamed from: b */
    public ArrayRow m37118b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f1955b = i;
        }
        if (!z) {
            this.f1957d.m37149a(solverVariable, -1.0f);
            this.f1957d.m37149a(solverVariable2, 1.0f);
            this.f1957d.m37149a(solverVariable3, -1.0f);
        } else {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37132a(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f1955b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable4, 1.0f);
            this.f1957d.m37149a(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f1957d.m37149a(solverVariable3, 1.0f);
            this.f1957d.m37149a(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable4, f4);
            this.f1957d.m37149a(solverVariable3, -f4);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37133a(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.f1955b = ((-i) - i2) + i3 + i4;
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable4, 1.0f);
            this.f1957d.m37149a(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f1955b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable4, f4);
            this.f1957d.m37149a(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m37127a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable4, 1.0f);
            this.f1957d.m37149a(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f1957d.m37149a(solverVariable, 1.0f);
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1957d.m37149a(solverVariable3, -1.0f);
            this.f1957d.m37149a(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f1955b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f1957d.m37149a(solverVariable, -1.0f);
            this.f1957d.m37149a(solverVariable2, 1.0f);
            this.f1955b = i;
        } else if (f >= 1.0f) {
            this.f1957d.m37149a(solverVariable3, -1.0f);
            this.f1957d.m37149a(solverVariable4, 1.0f);
            this.f1955b = i2;
        } else {
            float f2 = 1.0f - f;
            this.f1957d.m37149a(solverVariable, f2 * 1.0f);
            this.f1957d.m37149a(solverVariable2, f2 * (-1.0f));
            this.f1957d.m37149a(solverVariable3, (-1.0f) * f);
            this.f1957d.m37149a(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f1955b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37122a(LinearSystem eVar, int i) {
        this.f1957d.m37149a(eVar.m37109a(i, "ep"), 1.0f);
        this.f1957d.m37149a(eVar.m37109a(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m37126a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f) {
        this.f1957d.m37149a(solverVariable, -1.0f);
        this.f1957d.m37149a(solverVariable2, 1.0f - f);
        this.f1957d.m37149a(solverVariable3, f);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m37124a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f1957d.m37149a(solverVariable, -1.0f);
        this.f1957d.m37149a(solverVariable2, 1.0f);
        this.f1957d.m37149a(solverVariable3, f);
        this.f1957d.m37149a(solverVariable4, -f);
        return this;
    }

    /* renamed from: b */
    public ArrayRow m37117b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f1957d.m37149a(solverVariable3, 0.5f);
        this.f1957d.m37149a(solverVariable4, 0.5f);
        this.f1957d.m37149a(solverVariable, -0.5f);
        this.f1957d.m37149a(solverVariable2, -0.5f);
        this.f1955b = -f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m37113d() {
        return (this.f1954a != null ? 4 : 0) + 4 + 4 + this.f1957d.m37136e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m37112e() {
        float f = this.f1955b;
        if (f < 0.0f) {
            this.f1955b = f * (-1.0f);
            this.f1957d.m37138c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37123a(LinearSystem eVar) {
        boolean z;
        SolverVariable a = this.f1957d.m37143a(eVar);
        if (a == null) {
            z = true;
        } else {
            m37115c(a);
            z = false;
        }
        if (this.f1957d.f1941a == 0) {
            this.f1958e = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public SolverVariable m37120b(SolverVariable solverVariable) {
        return this.f1957d.m37142a((boolean[]) null, solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m37115c(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f1954a;
        if (solverVariable2 != null) {
            this.f1957d.m37149a(solverVariable2, -1.0f);
            this.f1954a = null;
        }
        float a = this.f1957d.m37146a(solverVariable, true) * (-1.0f);
        this.f1954a = solverVariable;
        if (a != 1.0f) {
            this.f1955b /= a;
            this.f1957d.m37152a(a);
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: f */
    public boolean mo37053f() {
        return this.f1954a == null && this.f1955b == 0.0f && this.f1957d.f1941a == 0;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: a */
    public SolverVariable mo37055a(LinearSystem eVar, boolean[] zArr) {
        return this.f1957d.m37142a(zArr, (SolverVariable) null);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: g */
    public void mo37052g() {
        this.f1957d.m37153a();
        this.f1954a = null;
        this.f1955b = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: a */
    public void mo37056a(LinearSystem.AbstractC0302a aVar) {
        if (aVar instanceof ArrayRow) {
            ArrayRow bVar = (ArrayRow) aVar;
            this.f1954a = null;
            this.f1957d.m37153a();
            for (int i = 0; i < bVar.f1957d.f1941a; i++) {
                this.f1957d.m37148a(bVar.f1957d.m37151a(i), bVar.f1957d.m37140b(i), true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: d */
    public void mo37054d(SolverVariable solverVariable) {
        float f = 1.0f;
        if (solverVariable.f1928k != 1) {
            if (solverVariable.f1928k == 2) {
                f = 1000.0f;
            } else if (solverVariable.f1928k == 3) {
                f = 1000000.0f;
            } else if (solverVariable.f1928k == 4) {
                f = 1.0E9f;
            } else if (solverVariable.f1928k == 5) {
                f = 1.0E12f;
            }
        }
        this.f1957d.m37149a(solverVariable, f);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.AbstractC0302a
    /* renamed from: h */
    public SolverVariable mo37051h() {
        return this.f1954a;
    }
}
