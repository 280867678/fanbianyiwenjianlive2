package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.e;
import java.util.ArrayList;

/* compiled from: ArrayRow.java */
/* loaded from: classes.dex */
public class b implements e.a {
    private static final boolean g = false;
    private static final boolean h = false;
    public a e;

    /* renamed from: a  reason: collision with root package name */
    SolverVariable f433a = null;

    /* renamed from: b  reason: collision with root package name */
    float f434b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f435c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<SolverVariable> f436d = new ArrayList<>();
    boolean f = false;

    /* compiled from: ArrayRow.java */
    /* loaded from: classes.dex */
    public interface a {
        float a(SolverVariable solverVariable);

        float a(SolverVariable solverVariable, boolean z);

        float a(b bVar, boolean z);

        SolverVariable a(int i);

        void a(float f);

        void a(SolverVariable solverVariable, float f);

        void a(SolverVariable solverVariable, float f, boolean z);

        float b(int i);

        int b();

        boolean b(SolverVariable solverVariable);

        int c(SolverVariable solverVariable);

        void c();

        void clear();

        void d();

        int e();
    }

    public b() {
    }

    public b a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f434b = i;
        }
        if (!z) {
            this.e.a(solverVariable, -1.0f);
            this.e.a(solverVariable2, 1.0f);
        } else {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        SolverVariable solverVariable = this.f433a;
        return solverVariable != null && (solverVariable.j == SolverVariable.Type.UNRESTRICTED || this.f434b >= 0.0f);
    }

    public void c() {
        this.f433a = null;
        this.e.clear();
        this.f434b = 0.0f;
        this.f = false;
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void clear() {
        this.e.clear();
        this.f433a = null;
        this.f434b = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return (this.f433a != null ? 4 : 0) + 4 + 4 + this.e.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String e() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.b.e():java.lang.String");
    }

    @Override // androidx.constraintlayout.solver.e.a
    public SolverVariable getKey() {
        return this.f433a;
    }

    @Override // androidx.constraintlayout.solver.e.a
    public boolean isEmpty() {
        return this.f433a == null && this.f434b == 0.0f && this.e.b() == 0;
    }

    public String toString() {
        return e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(SolverVariable solverVariable) {
        return this.e.b(solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b(SolverVariable solverVariable, int i) {
        this.f433a = solverVariable;
        float f = i;
        solverVariable.f = f;
        this.f434b = f;
        this.f = true;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f433a;
        if (solverVariable2 != null) {
            this.e.a(solverVariable2, -1.0f);
            this.f433a.f427d = -1;
            this.f433a = null;
        }
        float a2 = this.e.a(solverVariable, true) * (-1.0f);
        this.f433a = solverVariable;
        if (a2 != 1.0f) {
            this.f434b /= a2;
            this.e.a(a2);
        }
    }

    public b c(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f434b = i * (-1);
            this.e.a(solverVariable, 1.0f);
        } else {
            this.f434b = i;
            this.e.a(solverVariable, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a(SolverVariable solverVariable, int i) {
        this.e.a(solverVariable, i);
        return this;
    }

    public b(c cVar) {
        this.e = new androidx.constraintlayout.solver.a(this, cVar);
    }

    public b a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f434b = i;
        }
        if (!z) {
            this.e.a(solverVariable, -1.0f);
            this.e.a(solverVariable2, 1.0f);
            this.e.a(solverVariable3, 1.0f);
        } else {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable3, -1.0f);
        }
        return this;
    }

    public b b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f434b = i;
        }
        if (!z) {
            this.e.a(solverVariable, -1.0f);
            this.e.a(solverVariable2, 1.0f);
            this.e.a(solverVariable3, -1.0f);
        } else {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable3, 1.0f);
        }
        return this;
    }

    SolverVariable c(e eVar) {
        int b2 = this.e.b();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        for (int i = 0; i < b2; i++) {
            float b3 = this.e.b(i);
            SolverVariable a2 = this.e.a(i);
            if (a2.j == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null) {
                    z = a(a2, eVar);
                } else if (f > b3) {
                    z = a(a2, eVar);
                } else if (!z && a(a2, eVar)) {
                    f = b3;
                    solverVariable = a2;
                    z = true;
                }
                f = b3;
                solverVariable = a2;
            } else if (solverVariable == null && b3 < 0.0f) {
                if (solverVariable2 == null) {
                    z2 = a(a2, eVar);
                } else if (f2 > b3) {
                    z2 = a(a2, eVar);
                } else if (!z2 && a(a2, eVar)) {
                    f2 = b3;
                    solverVariable2 = a2;
                    z2 = true;
                }
                f2 = b3;
                solverVariable2 = a2;
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    public b a(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.f434b = i;
        this.e.a(solverVariable, -1.0f);
        return this;
    }

    public b b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.e.a(solverVariable3, 0.5f);
        this.e.a(solverVariable4, 0.5f);
        this.e.a(solverVariable, -0.5f);
        this.e.a(solverVariable2, -0.5f);
        this.f434b = -f;
        return this;
    }

    public b a(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f434b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable4, 1.0f);
            this.e.a(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.e.a(solverVariable3, 1.0f);
            this.e.a(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable4, f4);
            this.e.a(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(e eVar) {
        boolean z;
        SolverVariable c2 = c(eVar);
        if (c2 == null) {
            z = true;
        } else {
            d(c2);
            z = false;
        }
        if (this.e.b() == 0) {
            this.f = true;
        }
        return z;
    }

    public SolverVariable c(SolverVariable solverVariable) {
        return a((boolean[]) null, solverVariable);
    }

    public void b(e eVar, SolverVariable solverVariable, boolean z) {
        if (solverVariable.n) {
            float a2 = this.e.a(solverVariable);
            this.f434b += solverVariable.p * a2;
            this.e.a(solverVariable, z);
            if (z) {
                solverVariable.b(this);
            }
            this.e.a(eVar.n.f440d[solverVariable.o], a2, z);
            if (e.x && solverVariable != null && this.e.b() == 0) {
                this.f = true;
                eVar.f441a = true;
            }
        }
    }

    public b a(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.f434b = ((-i) - i2) + i3 + i4;
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable4, 1.0f);
            this.e.a(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f434b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable4, f4);
            this.e.a(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable4, 1.0f);
            this.e.a(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.a(solverVariable, 1.0f);
            this.e.a(solverVariable2, -1.0f);
            this.e.a(solverVariable3, -1.0f);
            this.e.a(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f434b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.e.a(solverVariable, -1.0f);
            this.e.a(solverVariable2, 1.0f);
            this.f434b = i;
        } else if (f >= 1.0f) {
            this.e.a(solverVariable4, -1.0f);
            this.e.a(solverVariable3, 1.0f);
            this.f434b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.e.a(solverVariable, f2 * 1.0f);
            this.e.a(solverVariable2, f2 * (-1.0f));
            this.e.a(solverVariable3, (-1.0f) * f);
            this.e.a(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f434b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    public b a(e eVar, int i) {
        this.e.a(eVar.a(i, "ep"), 1.0f);
        this.e.a(eVar.a(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a(SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        this.e.a(solverVariable, -1.0f);
        this.e.a(solverVariable2, f);
        return this;
    }

    public b a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.e.a(solverVariable, -1.0f);
        this.e.a(solverVariable2, 1.0f);
        this.e.a(solverVariable3, f);
        this.e.a(solverVariable4, -f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        float f = this.f434b;
        if (f < 0.0f) {
            this.f434b = f * (-1.0f);
            this.e.d();
        }
    }

    private boolean a(SolverVariable solverVariable, e eVar) {
        return solverVariable.m <= 1;
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void a(e eVar, b bVar, boolean z) {
        this.f434b += bVar.f434b * this.e.a(bVar, z);
        if (z) {
            bVar.f433a.b(this);
        }
        if (e.x && this.f433a != null && this.e.b() == 0) {
            this.f = true;
            eVar.f441a = true;
        }
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void a(e eVar, SolverVariable solverVariable, boolean z) {
        if (solverVariable.g) {
            this.f434b += solverVariable.f * this.e.a(solverVariable);
            this.e.a(solverVariable, z);
            if (z) {
                solverVariable.b(this);
            }
            if (e.x && solverVariable != null && this.e.b() == 0) {
                this.f = true;
                eVar.f441a = true;
            }
        }
    }

    private SolverVariable a(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int b2 = this.e.b();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < b2; i++) {
            float b3 = this.e.b(i);
            if (b3 < 0.0f) {
                SolverVariable a2 = this.e.a(i);
                if ((zArr == null || !zArr[a2.f426c]) && a2 != solverVariable && (((type = a2.j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && b3 < f)) {
                    f = b3;
                    solverVariable2 = a2;
                }
            }
        }
        return solverVariable2;
    }

    @Override // androidx.constraintlayout.solver.e.a
    public SolverVariable a(e eVar, boolean[] zArr) {
        return a(zArr, (SolverVariable) null);
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void a(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f433a = null;
            this.e.clear();
            for (int i = 0; i < bVar.e.b(); i++) {
                this.e.a(bVar.e.a(i), bVar.e.b(i), true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void a(SolverVariable solverVariable) {
        int i = solverVariable.e;
        float f = 1.0f;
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
        }
        this.e.a(solverVariable, f);
    }

    @Override // androidx.constraintlayout.solver.e.a
    public void a(e eVar) {
        if (eVar.g.length != 0) {
            boolean z = false;
            while (!z) {
                int b2 = this.e.b();
                for (int i = 0; i < b2; i++) {
                    SolverVariable a2 = this.e.a(i);
                    if (a2.f427d != -1 || a2.g || a2.n) {
                        this.f436d.add(a2);
                    }
                }
                int size = this.f436d.size();
                if (size > 0) {
                    for (int i2 = 0; i2 < size; i2++) {
                        SolverVariable solverVariable = this.f436d.get(i2);
                        if (solverVariable.g) {
                            a(eVar, solverVariable, true);
                        } else if (solverVariable.n) {
                            b(eVar, solverVariable, true);
                        } else {
                            a(eVar, eVar.g[solverVariable.f427d], true);
                        }
                    }
                    this.f436d.clear();
                } else {
                    z = true;
                }
            }
            if (e.x && this.f433a != null && this.e.b() == 0) {
                this.f = true;
                eVar.f441a = true;
            }
        }
    }
}
