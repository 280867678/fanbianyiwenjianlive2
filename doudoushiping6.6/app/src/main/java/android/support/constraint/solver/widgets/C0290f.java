package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.f */
/* loaded from: classes3.dex */
public class C0290f extends ConstraintWidget {

    /* renamed from: a */
    public static final int f893a = 0;

    /* renamed from: aL */
    public static final int f894aL = 2;

    /* renamed from: aM */
    public static final int f895aM = -1;

    /* renamed from: b */
    public static final int f896b = 1;

    /* renamed from: c */
    public static final int f897c = 0;

    /* renamed from: d */
    public static final int f898d = 1;

    /* renamed from: aN */
    protected float f899aN = -1.0f;

    /* renamed from: aO */
    protected int f900aO = -1;

    /* renamed from: aP */
    protected int f901aP = -1;

    /* renamed from: aQ */
    private ConstraintAnchor f902aQ = this.f760M;

    /* renamed from: aR */
    private int f903aR = 0;

    /* renamed from: aS */
    private boolean f904aS = false;

    /* renamed from: aT */
    private int f905aT = 0;

    /* renamed from: aU */
    private C0294i f906aU = new C0294i();

    /* renamed from: aV */
    private int f907aV = 8;

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo71755a() {
        return true;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public String mo71745d() {
        return "Guideline";
    }

    public C0290f() {
        this.f768Z.clear();
        this.f768Z.add(this.f902aQ);
        int length = this.f767Y.length;
        for (int i = 0; i < length; i++) {
            this.f767Y[i] = this.f902aQ;
        }
    }

    /* renamed from: e */
    public int m71742e() {
        if (this.f899aN != -1.0f) {
            return 0;
        }
        if (this.f900aO != -1) {
            return 1;
        }
        return this.f901aP != -1 ? 2 : -1;
    }

    /* renamed from: f */
    public C0294i m71739f() {
        C0294i iVar = this.f906aU;
        int S = m71921S() - this.f907aV;
        int T = m71920T();
        int i = this.f907aV;
        iVar.m71721a(S, T - (i * 2), i * 2, i * 2);
        if (m71736h() == 0) {
            C0294i iVar2 = this.f906aU;
            int S2 = m71921S() - (this.f907aV * 2);
            int T2 = m71920T();
            int i2 = this.f907aV;
            iVar2.m71721a(S2, T2 - i2, i2 * 2, i2 * 2);
        }
        return this.f906aU;
    }

    /* renamed from: a */
    public void m71754a(int i) {
        if (this.f903aR != i) {
            this.f903aR = i;
            this.f768Z.clear();
            if (this.f903aR == 1) {
                this.f902aQ = this.f759L;
            } else {
                this.f902aQ = this.f760M;
            }
            this.f768Z.add(this.f902aQ);
            int length = this.f767Y.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f767Y[i2] = this.f902aQ;
            }
        }
    }

    /* renamed from: g */
    public ConstraintAnchor m71737g() {
        return this.f902aQ;
    }

    /* renamed from: h */
    public int m71736h() {
        return this.f903aR;
    }

    /* renamed from: c */
    public void m71746c(int i) {
        this.f905aT = i;
    }

    /* renamed from: a */
    public void m71751a(boolean z) {
        if (this.f904aS != z) {
            this.f904aS = z;
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public ConstraintAnchor mo71752a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
            case RIGHT:
                if (this.f903aR == 1) {
                    return this.f902aQ;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f903aR == 0) {
                    return this.f902aQ;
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

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: al */
    public ArrayList<ConstraintAnchor> mo71749al() {
        return this.f768Z;
    }

    /* renamed from: d */
    public void m71744d(int i) {
        m71741e(i / 100.0f);
    }

    /* renamed from: e */
    public void m71741e(float f) {
        if (f > -1.0f) {
            this.f899aN = f;
            this.f900aO = -1;
            this.f901aP = -1;
        }
    }

    /* renamed from: e */
    public void m71740e(int i) {
        if (i > -1) {
            this.f899aN = -1.0f;
            this.f900aO = i;
            this.f901aP = -1;
        }
    }

    /* renamed from: f */
    public void m71738f(int i) {
        if (i > -1) {
            this.f899aN = -1.0f;
            this.f900aO = -1;
            this.f901aP = i;
        }
    }

    /* renamed from: i */
    public float m71735i() {
        return this.f899aN;
    }

    /* renamed from: j */
    public int m71734j() {
        return this.f900aO;
    }

    /* renamed from: k */
    public int m71733k() {
        return this.f901aP;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71748b(int i) {
        ConstraintWidget B = m71938B();
        if (B != null) {
            if (m71736h() == 1) {
                this.f760M.m71971a().m71716a(1, B.f760M.m71971a(), 0);
                this.f762O.m71971a().m71716a(1, B.f760M.m71971a(), 0);
                if (this.f900aO != -1) {
                    this.f759L.m71971a().m71716a(1, B.f759L.m71971a(), this.f900aO);
                    this.f761N.m71971a().m71716a(1, B.f759L.m71971a(), this.f900aO);
                } else if (this.f901aP != -1) {
                    this.f759L.m71971a().m71716a(1, B.f761N.m71971a(), -this.f901aP);
                    this.f761N.m71971a().m71716a(1, B.f761N.m71971a(), -this.f901aP);
                } else if (this.f899aN != -1.0f && B.m71873av() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i2 = (int) (B.f793ae * this.f899aN);
                    this.f759L.m71971a().m71716a(1, B.f759L.m71971a(), i2);
                    this.f761N.m71971a().m71716a(1, B.f759L.m71971a(), i2);
                }
            } else {
                this.f759L.m71971a().m71716a(1, B.f759L.m71971a(), 0);
                this.f761N.m71971a().m71716a(1, B.f759L.m71971a(), 0);
                if (this.f900aO != -1) {
                    this.f760M.m71971a().m71716a(1, B.f760M.m71971a(), this.f900aO);
                    this.f762O.m71971a().m71716a(1, B.f760M.m71971a(), this.f900aO);
                } else if (this.f901aP != -1) {
                    this.f760M.m71971a().m71716a(1, B.f762O.m71971a(), -this.f901aP);
                    this.f762O.m71971a().m71716a(1, B.f762O.m71971a(), -this.f901aP);
                } else if (this.f899aN != -1.0f && B.m71872aw() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i3 = (int) (B.f794af * this.f899aN);
                    this.f760M.m71971a().m71716a(1, B.f760M.m71971a(), i3);
                    this.f762O.m71971a().m71716a(1, B.f760M.m71971a(), i3);
                }
            }
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo71753a(C0275e eVar) {
        C0289e eVar2 = (C0289e) m71938B();
        if (eVar2 != null) {
            ConstraintAnchor a = eVar2.mo71752a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = eVar2.mo71752a(ConstraintAnchor.Type.RIGHT);
            boolean z = this.f792ad != null && this.f792ad.f791ac[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.f903aR == 0) {
                a = eVar2.mo71752a(ConstraintAnchor.Type.TOP);
                a2 = eVar2.mo71752a(ConstraintAnchor.Type.BOTTOM);
                z = this.f792ad != null && this.f792ad.f791ac[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.f900aO != -1) {
                SolverVariable a3 = eVar.m72017a(this.f902aQ);
                eVar.m72002c(a3, eVar.m72017a(a), this.f900aO, 6);
                if (z) {
                    eVar.m72030a(eVar.m72017a(a2), a3, 0, 5);
                }
            } else if (this.f901aP != -1) {
                SolverVariable a4 = eVar.m72017a(this.f902aQ);
                SolverVariable a5 = eVar.m72017a(a2);
                eVar.m72002c(a4, a5, -this.f901aP, 6);
                if (z) {
                    eVar.m72030a(a4, eVar.m72017a(a), 0, 5);
                    eVar.m72030a(a5, a4, 0, 5);
                }
            } else if (this.f899aN != -1.0f) {
                eVar.m72027a(C0275e.m72020a(eVar, eVar.m72017a(this.f902aQ), eVar.m72017a(a), eVar.m72017a(a2), this.f899aN, this.f904aS));
            }
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71747b(C0275e eVar) {
        if (m71938B() != null) {
            int b = eVar.m72006b(this.f902aQ);
            if (this.f903aR == 1) {
                m71845j(b);
                m71844k(0);
                m71835q(m71938B().m71923Q());
                m71837p(0);
                return;
            }
            m71845j(0);
            m71844k(b);
            m71837p(m71938B().m71927M());
            m71835q(0);
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public void mo71743d(int i, int i2) {
        if (this.f903aR == 1) {
            int i3 = i - this.f799ak;
            if (this.f900aO != -1) {
                m71740e(i3);
            } else if (this.f901aP != -1) {
                m71738f(m71938B().m71927M() - i3);
            } else if (this.f899aN != -1.0f) {
                m71741e(i3 / m71938B().m71927M());
            }
        } else {
            int i4 = i2 - this.f800al;
            if (this.f900aO != -1) {
                m71740e(i4);
            } else if (this.f901aP != -1) {
                m71738f(m71938B().m71923Q() - i4);
            } else if (this.f899aN != -1.0f) {
                m71741e(i4 / m71938B().m71923Q());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m71732l() {
        float K = m71929K() / m71938B().m71927M();
        if (this.f903aR == 0) {
            K = m71928L() / m71938B().m71923Q();
        }
        m71741e(K);
    }

    /* renamed from: m */
    void m71731m() {
        int K = m71929K();
        if (this.f903aR == 0) {
            K = m71928L();
        }
        m71740e(K);
    }

    /* renamed from: n */
    void m71730n() {
        int M = m71938B().m71927M() - m71929K();
        if (this.f903aR == 0) {
            M = m71938B().m71923Q() - m71928L();
        }
        m71738f(M);
    }

    /* renamed from: aB */
    public void m71750aB() {
        if (this.f900aO != -1) {
            m71732l();
        } else if (this.f899aN != -1.0f) {
            m71730n();
        } else if (this.f901aP != -1) {
            m71731m();
        }
    }
}
