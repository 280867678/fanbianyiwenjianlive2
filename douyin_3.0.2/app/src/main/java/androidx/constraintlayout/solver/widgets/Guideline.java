package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.h */
/* loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* renamed from: a */
    public static final int f2231a = 0;

    /* renamed from: aR */
    public static final int f2232aR = 2;

    /* renamed from: aS */
    public static final int f2233aS = -1;

    /* renamed from: b */
    public static final int f2234b = 1;

    /* renamed from: c */
    public static final int f2235c = 0;

    /* renamed from: d */
    public static final int f2236d = 1;

    /* renamed from: aT */
    protected float f2237aT = -1.0f;

    /* renamed from: aU */
    protected int f2238aU = -1;

    /* renamed from: aV */
    protected int f2239aV = -1;

    /* renamed from: aW */
    private ConstraintAnchor f2240aW = this.f2075N;

    /* renamed from: aX */
    private int f2241aX = 0;

    /* renamed from: aY */
    private boolean f2242aY = false;

    /* renamed from: aZ */
    private int f2243aZ = 0;

    /* renamed from: ba */
    private Rectangle f2244ba = new Rectangle();

    /* renamed from: bb */
    private int f2245bb = 8;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo36800a() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c_ */
    public String mo36790c_() {
        return "Guideline";
    }

    public Guideline() {
        this.f2109aa.clear();
        this.f2109aa.add(this.f2240aW);
        int length = this.f2082Z.length;
        for (int i = 0; i < length; i++) {
            this.f2082Z[i] = this.f2240aW;
        }
    }

    /* renamed from: e */
    public int m36787e() {
        if (this.f2237aT != -1.0f) {
            return 0;
        }
        if (this.f2238aU != -1) {
            return 1;
        }
        return this.f2239aV != -1 ? 2 : -1;
    }

    /* renamed from: f */
    public Rectangle m36784f() {
        Rectangle kVar = this.f2244ba;
        int S = m36991S() - this.f2245bb;
        int T = m36990T();
        int i = this.f2245bb;
        kVar.m36765a(S, T - (i * 2), i * 2, i * 2);
        if (m36781h() == 0) {
            Rectangle kVar2 = this.f2244ba;
            int S2 = m36991S() - (this.f2245bb * 2);
            int T2 = m36990T();
            int i2 = this.f2245bb;
            kVar2.m36765a(S2, T2 - i2, i2 * 2, i2 * 2);
        }
        return this.f2244ba;
    }

    /* renamed from: a */
    public void m36799a(int i) {
        if (this.f2241aX != i) {
            this.f2241aX = i;
            this.f2109aa.clear();
            if (this.f2241aX == 1) {
                this.f2240aW = this.f2074M;
            } else {
                this.f2240aW = this.f2075N;
            }
            this.f2109aa.add(this.f2240aW);
            int length = this.f2082Z.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f2082Z[i2] = this.f2240aW;
            }
        }
    }

    /* renamed from: g */
    public ConstraintAnchor m36782g() {
        return this.f2240aW;
    }

    /* renamed from: h */
    public int m36781h() {
        return this.f2241aX;
    }

    /* renamed from: c */
    public void m36791c(int i) {
        this.f2243aZ = i;
    }

    /* renamed from: a */
    public void m36796a(boolean z) {
        if (this.f2242aY != z) {
            this.f2242aY = z;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public ConstraintAnchor mo36797a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
            case RIGHT:
                if (this.f2241aX == 1) {
                    return this.f2240aW;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f2241aX == 0) {
                    return this.f2240aW;
                }
                break;
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
        }
        throw new AssertionError(type.name());
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: al */
    public ArrayList<ConstraintAnchor> mo36794al() {
        return this.f2109aa;
    }

    /* renamed from: d */
    public void m36789d(int i) {
        m36786e(i / 100.0f);
    }

    /* renamed from: e */
    public void m36786e(float f) {
        if (f > -1.0f) {
            this.f2237aT = f;
            this.f2238aU = -1;
            this.f2239aV = -1;
        }
    }

    /* renamed from: e */
    public void m36785e(int i) {
        if (i > -1) {
            this.f2237aT = -1.0f;
            this.f2238aU = i;
            this.f2239aV = -1;
        }
    }

    /* renamed from: f */
    public void m36783f(int i) {
        if (i > -1) {
            this.f2237aT = -1.0f;
            this.f2238aU = -1;
            this.f2239aV = i;
        }
    }

    /* renamed from: i */
    public float m36780i() {
        return this.f2237aT;
    }

    /* renamed from: j */
    public int m36779j() {
        return this.f2238aU;
    }

    /* renamed from: k */
    public int m36778k() {
        return this.f2239aV;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo36793b(int i) {
        ConstraintWidget B = m37011B();
        if (B != null) {
            if (m36781h() == 1) {
                this.f2075N.m37045a().m36760a(1, B.f2075N.m37045a(), 0);
                this.f2077P.m37045a().m36760a(1, B.f2075N.m37045a(), 0);
                if (this.f2238aU != -1) {
                    this.f2074M.m37045a().m36760a(1, B.f2074M.m37045a(), this.f2238aU);
                    this.f2076O.m37045a().m36760a(1, B.f2074M.m37045a(), this.f2238aU);
                } else if (this.f2239aV != -1) {
                    this.f2074M.m37045a().m36760a(1, B.f2076O.m37045a(), -this.f2239aV);
                    this.f2076O.m37045a().m36760a(1, B.f2076O.m37045a(), -this.f2239aV);
                } else if (this.f2237aT != -1.0f && B.m36941av() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i2 = (int) (B.f2112af * this.f2237aT);
                    this.f2074M.m37045a().m36760a(1, B.f2074M.m37045a(), i2);
                    this.f2076O.m37045a().m36760a(1, B.f2074M.m37045a(), i2);
                }
            } else {
                this.f2074M.m37045a().m36760a(1, B.f2074M.m37045a(), 0);
                this.f2076O.m37045a().m36760a(1, B.f2074M.m37045a(), 0);
                if (this.f2238aU != -1) {
                    this.f2075N.m37045a().m36760a(1, B.f2075N.m37045a(), this.f2238aU);
                    this.f2077P.m37045a().m36760a(1, B.f2075N.m37045a(), this.f2238aU);
                } else if (this.f2239aV != -1) {
                    this.f2075N.m37045a().m36760a(1, B.f2077P.m37045a(), -this.f2239aV);
                    this.f2077P.m37045a().m36760a(1, B.f2077P.m37045a(), -this.f2239aV);
                } else if (this.f2237aT != -1.0f && B.m36940aw() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i3 = (int) (B.f2113ag * this.f2237aT);
                    this.f2075N.m37045a().m36760a(1, B.f2075N.m37045a(), i3);
                    this.f2077P.m37045a().m36760a(1, B.f2075N.m37045a(), i3);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo36798a(LinearSystem eVar) {
        ConstraintWidgetContainer fVar = (ConstraintWidgetContainer) m37011B();
        if (fVar != null) {
            ConstraintAnchor a = fVar.mo36797a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = fVar.mo36797a(ConstraintAnchor.Type.RIGHT);
            boolean z = this.f2111ae != null && this.f2111ae.f2110ad[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.f2241aX == 0) {
                a = fVar.mo36797a(ConstraintAnchor.Type.TOP);
                a2 = fVar.mo36797a(ConstraintAnchor.Type.BOTTOM);
                z = this.f2111ae != null && this.f2111ae.f2110ad[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.f2238aU != -1) {
                SolverVariable a3 = eVar.m37091a(this.f2240aW);
                eVar.m37076c(a3, eVar.m37091a(a), this.f2238aU, 6);
                if (z) {
                    eVar.m37104a(eVar.m37091a(a2), a3, 0, 5);
                }
            } else if (this.f2239aV != -1) {
                SolverVariable a4 = eVar.m37091a(this.f2240aW);
                SolverVariable a5 = eVar.m37091a(a2);
                eVar.m37076c(a4, a5, -this.f2239aV, 6);
                if (z) {
                    eVar.m37104a(a4, eVar.m37091a(a), 0, 5);
                    eVar.m37104a(a5, a4, 0, 5);
                }
            } else if (this.f2237aT != -1.0f) {
                eVar.m37101a(LinearSystem.m37094a(eVar, eVar.m37091a(this.f2240aW), eVar.m37091a(a), eVar.m37091a(a2), this.f2237aT, this.f2242aY));
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo36792b(LinearSystem eVar) {
        if (m37011B() != null) {
            int b = eVar.m37080b(this.f2240aW);
            if (this.f2241aX == 1) {
                m36909l(b);
                m36908m(0);
                m36898s(m37011B().m36993Q());
                m36899r(0);
                return;
            }
            m36909l(0);
            m36908m(b);
            m36899r(m37011B().m36997M());
            m36898s(0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public void mo36788d(int i, int i2) {
        if (this.f2241aX == 1) {
            int i3 = i - this.f2120an;
            if (this.f2238aU != -1) {
                m36785e(i3);
            } else if (this.f2239aV != -1) {
                m36783f(m37011B().m36997M() - i3);
            } else if (this.f2237aT != -1.0f) {
                m36786e(i3 / m37011B().m36997M());
            }
        } else {
            int i4 = i2 - this.f2121ao;
            if (this.f2238aU != -1) {
                m36785e(i4);
            } else if (this.f2239aV != -1) {
                m36783f(m37011B().m36993Q() - i4);
            } else if (this.f2237aT != -1.0f) {
                m36786e(i4 / m37011B().m36993Q());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m36777l() {
        float K = m36999K() / m37011B().m36997M();
        if (this.f2241aX == 0) {
            K = m36998L() / m37011B().m36993Q();
        }
        m36786e(K);
    }

    /* renamed from: m */
    void m36776m() {
        int K = m36999K();
        if (this.f2241aX == 0) {
            K = m36998L();
        }
        m36785e(K);
    }

    /* renamed from: n */
    void m36775n() {
        int M = m37011B().m36997M() - m36999K();
        if (this.f2241aX == 0) {
            M = m37011B().m36993Q() - m36998L();
        }
        m36783f(M);
    }

    /* renamed from: aB */
    public void m36795aB() {
        if (this.f2238aU != -1) {
            m36777l();
        } else if (this.f2237aT != -1.0f) {
            m36775n();
        } else if (this.f2239aV != -1) {
            m36776m();
        }
    }
}
