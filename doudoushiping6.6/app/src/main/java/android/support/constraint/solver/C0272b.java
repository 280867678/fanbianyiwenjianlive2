package android.support.constraint.solver;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.SolverVariable;

/* renamed from: android.support.constraint.solver.b */
/* loaded from: classes2.dex */
public class C0272b implements C0275e.AbstractC0276a {

    /* renamed from: f */
    private static final boolean f638f = false;

    /* renamed from: g */
    private static final float f639g = 0.001f;

    /* renamed from: d */
    public final C0271a f643d;

    /* renamed from: a */
    SolverVariable f640a = null;

    /* renamed from: b */
    float f641b = 0.0f;

    /* renamed from: c */
    boolean f642c = false;

    /* renamed from: e */
    boolean f644e = false;

    public C0272b(C0273c cVar) {
        this.f643d = new C0271a(this, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m72060a() {
        SolverVariable solverVariable = this.f640a;
        return solverVariable != null && (solverVariable.f617o == SolverVariable.Type.UNRESTRICTED || this.f641b >= 0.0f);
    }

    public String toString() {
        return m72047b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m72047b() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.C0272b.m72047b():java.lang.String");
    }

    /* renamed from: c */
    public void m72042c() {
        this.f640a = null;
        this.f643d.m72079a();
        this.f641b = 0.0f;
        this.f644e = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m72057a(SolverVariable solverVariable) {
        return this.f643d.m72076a(solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0272b m72056a(SolverVariable solverVariable, int i) {
        this.f640a = solverVariable;
        float f = i;
        solverVariable.f615l = f;
        this.f641b = f;
        this.f644e = true;
        return this;
    }

    /* renamed from: b */
    public C0272b m72045b(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f641b = i * (-1);
            this.f643d.m72075a(solverVariable, 1.0f);
        } else {
            this.f641b = i;
            this.f643d.m72075a(solverVariable, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public C0272b m72054a(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f641b = i;
        }
        if (!z) {
            this.f643d.m72075a(solverVariable, -1.0f);
            this.f643d.m72075a(solverVariable2, 1.0f);
        } else {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C0272b m72040c(SolverVariable solverVariable, int i) {
        this.f643d.m72075a(solverVariable, i);
        return this;
    }

    /* renamed from: a */
    public C0272b m72051a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f641b = i;
        }
        if (!z) {
            this.f643d.m72075a(solverVariable, -1.0f);
            this.f643d.m72075a(solverVariable2, 1.0f);
            this.f643d.m72075a(solverVariable3, 1.0f);
        } else {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public C0272b m72055a(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.f641b = i;
        this.f643d.m72075a(solverVariable, -1.0f);
        return this;
    }

    /* renamed from: b */
    public C0272b m72044b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f641b = i;
        }
        if (!z) {
            this.f643d.m72075a(solverVariable, -1.0f);
            this.f643d.m72075a(solverVariable2, 1.0f);
            this.f643d.m72075a(solverVariable3, -1.0f);
        } else {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public C0272b m72058a(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f641b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable4, 1.0f);
            this.f643d.m72075a(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f643d.m72075a(solverVariable3, 1.0f);
            this.f643d.m72075a(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable4, f4);
            this.f643d.m72075a(solverVariable3, -f4);
        }
        return this;
    }

    /* renamed from: a */
    public C0272b m72059a(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.f641b = ((-i) - i2) + i3 + i4;
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable4, 1.0f);
            this.f643d.m72075a(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f641b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable4, f4);
            this.f643d.m72075a(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0272b m72053a(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable4, 1.0f);
            this.f643d.m72075a(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f643d.m72075a(solverVariable, 1.0f);
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f643d.m72075a(solverVariable3, -1.0f);
            this.f643d.m72075a(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f641b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f643d.m72075a(solverVariable, -1.0f);
            this.f643d.m72075a(solverVariable2, 1.0f);
            this.f641b = i;
        } else if (f >= 1.0f) {
            this.f643d.m72075a(solverVariable3, -1.0f);
            this.f643d.m72075a(solverVariable4, 1.0f);
            this.f641b = i2;
        } else {
            float f2 = 1.0f - f;
            this.f643d.m72075a(solverVariable, f2 * 1.0f);
            this.f643d.m72075a(solverVariable2, f2 * (-1.0f));
            this.f643d.m72075a(solverVariable3, (-1.0f) * f);
            this.f643d.m72075a(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f641b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C0272b m72048a(C0275e eVar, int i) {
        this.f643d.m72075a(eVar.m72035a(i, "ep"), 1.0f);
        this.f643d.m72075a(eVar.m72035a(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0272b m72052a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f) {
        this.f643d.m72075a(solverVariable, -1.0f);
        this.f643d.m72075a(solverVariable2, 1.0f - f);
        this.f643d.m72075a(solverVariable3, f);
        return this;
    }

    /* renamed from: a */
    public C0272b m72050a(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f643d.m72075a(solverVariable, -1.0f);
        this.f643d.m72075a(solverVariable2, 1.0f);
        this.f643d.m72075a(solverVariable3, f);
        this.f643d.m72075a(solverVariable4, -f);
        return this;
    }

    /* renamed from: b */
    public C0272b m72043b(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f643d.m72075a(solverVariable3, 0.5f);
        this.f643d.m72075a(solverVariable4, 0.5f);
        this.f643d.m72075a(solverVariable, -0.5f);
        this.f643d.m72075a(solverVariable2, -0.5f);
        this.f641b = -f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m72039d() {
        return (this.f640a != null ? 4 : 0) + 4 + 4 + this.f643d.m72062e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m72038e() {
        float f = this.f641b;
        if (f < 0.0f) {
            this.f641b = f * (-1.0f);
            this.f643d.m72064c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m72049a(C0275e eVar) {
        boolean z;
        SolverVariable a = this.f643d.m72069a(eVar);
        if (a == null) {
            z = true;
        } else {
            m72041c(a);
            z = false;
        }
        if (this.f643d.f627a == 0) {
            this.f644e = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public SolverVariable m72046b(SolverVariable solverVariable) {
        return this.f643d.m72068a((boolean[]) null, solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m72041c(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f640a;
        if (solverVariable2 != null) {
            this.f643d.m72075a(solverVariable2, -1.0f);
            this.f640a = null;
        }
        float a = this.f643d.m72072a(solverVariable, true) * (-1.0f);
        this.f640a = solverVariable;
        if (a != 1.0f) {
            this.f641b /= a;
            this.f643d.m72078a(a);
        }
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: f */
    public boolean mo71979f() {
        return this.f640a == null && this.f641b == 0.0f && this.f643d.f627a == 0;
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: a */
    public SolverVariable mo71981a(C0275e eVar, boolean[] zArr) {
        return this.f643d.m72068a(zArr, (SolverVariable) null);
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: g */
    public void mo71978g() {
        this.f643d.m72079a();
        this.f640a = null;
        this.f641b = 0.0f;
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: a */
    public void mo71982a(C0275e.AbstractC0276a aVar) {
        if (aVar instanceof C0272b) {
            C0272b bVar = (C0272b) aVar;
            this.f640a = null;
            this.f643d.m72079a();
            for (int i = 0; i < bVar.f643d.f627a; i++) {
                this.f643d.m72074a(bVar.f643d.m72077a(i), bVar.f643d.m72066b(i), true);
            }
        }
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: d */
    public void mo71980d(SolverVariable solverVariable) {
        float f = 1.0f;
        if (solverVariable.f614k != 1) {
            if (solverVariable.f614k == 2) {
                f = 1000.0f;
            } else if (solverVariable.f614k == 3) {
                f = 1000000.0f;
            } else if (solverVariable.f614k == 4) {
                f = 1.0E9f;
            } else if (solverVariable.f614k == 5) {
                f = 1.0E12f;
            }
        }
        this.f643d.m72075a(solverVariable, f);
    }

    @Override // android.support.constraint.solver.C0275e.AbstractC0276a
    /* renamed from: h */
    public SolverVariable mo71977h() {
        return this.f640a;
    }
}
