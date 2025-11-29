package cd;

import android.support.constraint.solver.SolverVariable;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22859 implements AbstractC22869 {
    private static final boolean DEBUG = false;

    /* renamed from: ̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    private static final float f69346 = 0.001f;

    /* renamed from: ̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    public final C22838 f69347;

    /* renamed from: ̙̗̙̗̖  reason: not valid java name and contains not printable characters */
    SolverVariable f69351 = null;

    /* renamed from: ̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    float f69348 = 0.0f;

    /* renamed from: ̙̗̗̗̖  reason: not valid java name and contains not printable characters */
    boolean f69349 = false;

    /* renamed from: ̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    boolean f69350 = false;

    public C22859(C22855 r2) {
        this.f69347 = new C22838(this, r2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̗̖  reason: not valid java name and contains not printable characters */
    public boolean m73301() {
        SolverVariable solverVariable = this.f69351;
        return solverVariable != null && (solverVariable.̗̙̙̗̖̖ == SolverVariable.Type.UNRESTRICTED || this.f69348 >= 0.0f);
    }

    public String toString() {
        return m73300();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗̙̙  reason: not valid java name and contains not printable characters */
    public String m73300() {
        boolean z;
        String str = (this.f69351 == null ? "" + CryptoBox.decrypt("16ABC304991985C4") : "" + this.f69351) + CryptoBox.decrypt("3890A8545E262A01");
        if (this.f69348 != 0.0f) {
            str = str + this.f69348;
            z = true;
        } else {
            z = false;
        }
        int i = this.f69347.f69293;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariable = this.f69347.m68955(i2);
            if (solverVariable != null) {
                float f = this.f69347.m68966(i2);
                if (f != 0.0f) {
                    String solverVariable2 = solverVariable.toString();
                    if (!z) {
                        if (f < 0.0f) {
                            str = str + CryptoBox.decrypt("F78A93E95652EB65");
                            f *= -1.0f;
                        }
                    } else if (f > 0.0f) {
                        str = str + CryptoBox.decrypt("455FE5BA201E3ACE");
                    } else {
                        str = str + CryptoBox.decrypt("ADD926B94D4FE1D3");
                        f *= -1.0f;
                    }
                    str = f == 1.0f ? str + solverVariable2 : str + f + CryptoBox.decrypt("9E98F6E3B41B05D2") + solverVariable2;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + CryptoBox.decrypt("73AA5CC32866C9B3");
    }

    public void reset() {
        this.f69351 = null;
        this.f69347.clear();
        this.f69348 = 0.0f;
        this.f69350 = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public boolean m68909(SolverVariable solverVariable) {
        return this.f69347.m68964(solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public C22859 m68919(SolverVariable solverVariable, int i) {
        this.f69351 = solverVariable;
        float f = i;
        solverVariable.̗̙̙̗̖̙ = f;
        this.f69348 = f;
        this.f69350 = true;
        return this;
    }

    /* renamed from: ̖ */
    public C22859 m68925(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f69348 = i * (-1);
            this.f69347.m68963(solverVariable, 1.0f);
        } else {
            this.f69348 = i;
            this.f69347.m68963(solverVariable, -1.0f);
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68917(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f69348 = i;
        }
        if (!z) {
            this.f69347.m68963(solverVariable, -1.0f);
            this.f69347.m68963(solverVariable2, 1.0f);
        } else {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public C22859 m68908(SolverVariable solverVariable, int i) {
        this.f69347.m68963(solverVariable, i);
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68914(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f69348 = i;
        }
        if (!z) {
            this.f69347.m68963(solverVariable, -1.0f);
            this.f69347.m68963(solverVariable2, 1.0f);
            this.f69347.m68963(solverVariable3, 1.0f);
        } else {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable3, -1.0f);
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68918(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.f69348 = i;
        this.f69347.m68963(solverVariable, -1.0f);
        return this;
    }

    /* renamed from: ̖ */
    public C22859 m68924(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f69348 = i;
        }
        if (!z) {
            this.f69347.m68963(solverVariable, -1.0f);
            this.f69347.m68963(solverVariable2, 1.0f);
            this.f69347.m68963(solverVariable3, -1.0f);
        } else {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable3, 1.0f);
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68920(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f69348 = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable4, 1.0f);
            this.f69347.m68963(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f69347.m68963(solverVariable3, 1.0f);
            this.f69347.m68963(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable4, f4);
            this.f69347.m68963(solverVariable3, -f4);
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68921(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.f69348 = ((-i) - i2) + i3 + i4;
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable4, 1.0f);
            this.f69347.m68963(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f69348 = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable4, f4);
            this.f69347.m68963(solverVariable3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public C22859 m68916(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable4, 1.0f);
            this.f69347.m68963(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f69347.m68963(solverVariable, 1.0f);
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69347.m68963(solverVariable3, -1.0f);
            this.f69347.m68963(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f69348 = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f69347.m68963(solverVariable, -1.0f);
            this.f69347.m68963(solverVariable2, 1.0f);
            this.f69348 = i;
        } else if (f >= 1.0f) {
            this.f69347.m68963(solverVariable3, -1.0f);
            this.f69347.m68963(solverVariable4, 1.0f);
            this.f69348 = i2;
        } else {
            float f2 = 1.0f - f;
            this.f69347.m68963(solverVariable, f2 * 1.0f);
            this.f69347.m68963(solverVariable2, f2 * (-1.0f));
            this.f69347.m68963(solverVariable3, (-1.0f) * f);
            this.f69347.m68963(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f69348 = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68912(C22873 r4, int i) {
        this.f69347.m68963(r4.m68875(i, CryptoBox.decrypt("DD38EACC62FF1157")), 1.0f);
        this.f69347.m68963(r4.m68875(i, CryptoBox.decrypt("A90AA11962783CBE")), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public C22859 m68915(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, float f) {
        this.f69347.m68963(solverVariable, -1.0f);
        this.f69347.m68963(solverVariable2, 1.0f - f);
        this.f69347.m68963(solverVariable3, f);
        return this;
    }

    /* renamed from: ̗ */
    public C22859 m68913(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f69347.m68963(solverVariable, -1.0f);
        this.f69347.m68963(solverVariable2, 1.0f);
        this.f69347.m68963(solverVariable3, f);
        this.f69347.m68963(solverVariable4, -f);
        return this;
    }

    /* renamed from: ̖ */
    public C22859 m68923(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f69347.m68963(solverVariable3, 0.5f);
        this.f69347.m68963(solverVariable4, 0.5f);
        this.f69347.m68963(solverVariable, -0.5f);
        this.f69347.m68963(solverVariable2, -0.5f);
        this.f69348 = -f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̗̖  reason: not valid java name and contains not printable characters */
    public int m73298() {
        return (this.f69351 != null ? 4 : 0) + 4 + 4 + this.f69347.m73272();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73302() {
        float f = this.f69348;
        if (f < 0.0f) {
            this.f69348 = f * (-1.0f);
            this.f69347.m73273();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public boolean m68922(C22873 r3) {
        boolean z;
        SolverVariable solverVariable = this.f69347.m68957(r3);
        if (solverVariable == null) {
            z = true;
        } else {
            m68911(solverVariable);
            z = false;
        }
        if (this.f69347.f69293 == 0) {
            this.f69350 = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗ */
    public SolverVariable m68910(SolverVariable solverVariable) {
        return this.f69347.m68956((boolean[]) null, solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖ */
    public void m68911(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f69351;
        if (solverVariable2 != null) {
            this.f69347.m68963(solverVariable2, -1.0f);
            this.f69351 = null;
        }
        float f = this.f69347.m68960(solverVariable, true) * (-1.0f);
        this.f69351 = solverVariable;
        if (f != 1.0f) {
            this.f69348 /= f;
            this.f69347.m68965(f);
        }
    }

    @Override // cd.AbstractC22869
    public boolean isEmpty() {
        return this.f69351 == null && this.f69348 == 0.0f && this.f69347.f69293 == 0;
    }

    @Override // cd.AbstractC22869
    /* renamed from: ̗ */
    public SolverVariable mo68893(C22873 r2, boolean[] zArr) {
        return this.f69347.m68956(zArr, (SolverVariable) null);
    }

    @Override // cd.AbstractC22869
    public void clear() {
        this.f69347.clear();
        this.f69351 = null;
        this.f69348 = 0.0f;
    }

    @Override // cd.AbstractC22869
    /* renamed from: ̗ */
    public void mo68894(AbstractC22869 r6) {
        if (r6 instanceof C22859) {
            C22859 r62 = (C22859) r6;
            this.f69351 = null;
            this.f69347.clear();
            for (int i = 0; i < r62.f69347.f69293; i++) {
                this.f69347.m68962(r62.f69347.m68955(i), r62.f69347.m68966(i), true);
            }
        }
    }

    @Override // cd.AbstractC22869
    /* renamed from: ̖̙ */
    public void mo68895(SolverVariable solverVariable) {
        float f = 1.0f;
        if (solverVariable.̗̙̖̙̗̗ != 1) {
            if (solverVariable.̗̙̖̙̗̗ == 2) {
                f = 1000.0f;
            } else if (solverVariable.̗̙̖̙̗̗ == 3) {
                f = 1000000.0f;
            } else if (solverVariable.̗̙̖̙̗̗ == 4) {
                f = 1.0E9f;
            } else if (solverVariable.̗̙̖̙̗̗ == 5) {
                f = 1.0E12f;
            }
        }
        this.f69347.m68963(solverVariable, f);
    }

    @Override // cd.AbstractC22869
    /* renamed from: ̗̗̙̗  reason: not valid java name and contains not printable characters */
    public SolverVariable mo73299() {
        return this.f69351;
    }
}
