package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.f */
/* loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* renamed from: a */
    public static final int f3331a = 0;

    /* renamed from: aY */
    public static final int f3332aY = -1;

    /* renamed from: b */
    public static final int f3333b = 1;

    /* renamed from: c */
    public static final int f3334c = 0;

    /* renamed from: d */
    public static final int f3335d = 1;

    /* renamed from: e */
    public static final int f3336e = 2;

    /* renamed from: aZ */
    protected float f3337aZ = -1.0f;

    /* renamed from: ba */
    protected int f3338ba = -1;

    /* renamed from: bb */
    protected int f3339bb = -1;

    /* renamed from: bc */
    private ConstraintAnchor f3340bc = this.f3022U;

    /* renamed from: bd */
    private int f3341bd = 0;

    /* renamed from: be */
    private int f3342be = 0;

    /* renamed from: bf */
    private boolean f3343bf;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: D */
    public String mo40810D() {
        return "Guideline";
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo40807a() {
        return true;
    }

    public Guideline() {
        this.f3056ah.clear();
        this.f3056ah.add(this.f3340bc);
        int length = this.f3055ag.length;
        for (int i = 0; i < length; i++) {
            this.f3055ag[i] = this.f3340bc;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40785a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40785a(constraintWidget, hashMap);
        Guideline fVar = (Guideline) constraintWidget;
        this.f3337aZ = fVar.f3337aZ;
        this.f3338ba = fVar.f3338ba;
        this.f3339bb = fVar.f3339bb;
        m40806a(fVar.f3341bd);
    }

    /* renamed from: b */
    public int m40798b() {
        if (this.f3337aZ != -1.0f) {
            return 0;
        }
        if (this.f3338ba != -1) {
            return 1;
        }
        return this.f3339bb != -1 ? 2 : -1;
    }

    /* renamed from: a */
    public void m40806a(int i) {
        if (this.f3341bd != i) {
            this.f3341bd = i;
            this.f3056ah.clear();
            if (this.f3341bd == 1) {
                this.f3340bc = this.f3021T;
            } else {
                this.f3340bc = this.f3022U;
            }
            this.f3056ah.add(this.f3340bc);
            int length = this.f3055ag.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f3055ag[i2] = this.f3340bc;
            }
        }
    }

    /* renamed from: c */
    public ConstraintAnchor m40795c() {
        return this.f3340bc;
    }

    /* renamed from: f */
    public int m40791f() {
        return this.f3341bd;
    }

    /* renamed from: b */
    public void m40797b(int i) {
        this.f3342be = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public ConstraintAnchor mo40804a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
            case RIGHT:
                if (this.f3341bd == 1) {
                    return this.f3340bc;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f3341bd == 0) {
                    return this.f3340bc;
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

    /* renamed from: B */
    public void m40812B(int i) {
        m40792e(i / 100.0f);
    }

    /* renamed from: e */
    public void m40792e(float f) {
        if (f > -1.0f) {
            this.f3337aZ = f;
            this.f3338ba = -1;
            this.f3339bb = -1;
        }
    }

    /* renamed from: C */
    public void m40811C(int i) {
        if (i > -1) {
            this.f3337aZ = -1.0f;
            this.f3338ba = i;
            this.f3339bb = -1;
        }
    }

    /* renamed from: D */
    public void m40809D(int i) {
        if (i > -1) {
            this.f3337aZ = -1.0f;
            this.f3338ba = -1;
            this.f3339bb = i;
        }
    }

    /* renamed from: g */
    public float m40790g() {
        return this.f3337aZ;
    }

    /* renamed from: h */
    public int m40789h() {
        return this.f3338ba;
    }

    /* renamed from: i */
    public int m40788i() {
        return this.f3339bb;
    }

    /* renamed from: E */
    public void m40808E(int i) {
        this.f3340bc.m41178a(i);
        this.f3343bf = true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public boolean mo40794d() {
        return this.f3343bf;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: e */
    public boolean mo40793e() {
        return this.f3343bf;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40805a(LinearSystem eVar, boolean z) {
        ConstraintWidgetContainer dVar = (ConstraintWidgetContainer) m41150A();
        if (dVar != null) {
            ConstraintAnchor a = dVar.mo40804a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = dVar.mo40804a(ConstraintAnchor.Type.RIGHT);
            boolean z2 = this.f3058al != null && this.f3058al.f3057ak[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.f3341bd == 0) {
                a = dVar.mo40804a(ConstraintAnchor.Type.TOP);
                a2 = dVar.mo40804a(ConstraintAnchor.Type.BOTTOM);
                z2 = this.f3058al != null && this.f3058al.f3057ak[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.f3343bf && this.f3340bc.m41161f()) {
                SolverVariable a3 = eVar.m41395a(this.f3340bc);
                eVar.m41409a(a3, this.f3340bc.m41163d());
                if (this.f3338ba != -1) {
                    if (z2) {
                        eVar.m41406a(eVar.m41395a(a2), a3, 0, 5);
                    }
                } else if (this.f3339bb != -1 && z2) {
                    SolverVariable a4 = eVar.m41395a(a2);
                    eVar.m41406a(a3, eVar.m41395a(a), 0, 5);
                    eVar.m41406a(a4, a3, 0, 5);
                }
                this.f3343bf = false;
            } else if (this.f3338ba != -1) {
                SolverVariable a5 = eVar.m41395a(this.f3340bc);
                eVar.m41382c(a5, eVar.m41395a(a), this.f3338ba, 8);
                if (z2) {
                    eVar.m41406a(eVar.m41395a(a2), a5, 0, 5);
                }
            } else if (this.f3339bb != -1) {
                SolverVariable a6 = eVar.m41395a(this.f3340bc);
                SolverVariable a7 = eVar.m41395a(a2);
                eVar.m41382c(a6, a7, -this.f3339bb, 8);
                if (z2) {
                    eVar.m41406a(a6, eVar.m41395a(a), 0, 5);
                    eVar.m41406a(a7, a6, 0, 5);
                }
            } else if (this.f3337aZ != -1.0f) {
                eVar.m41403a(LinearSystem.m41398a(eVar, eVar.m41395a(this.f3340bc), eVar.m41395a(a2), this.f3337aZ));
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo40796b(LinearSystem eVar, boolean z) {
        if (m41150A() != null) {
            int b = eVar.m41386b(this.f3340bc);
            if (this.f3341bd == 1) {
                m41045n(b);
                m41043o(0);
                m41039q(m41150A().m41139L());
                m41041p(0);
                return;
            }
            m41045n(0);
            m41043o(b);
            m41041p(m41150A().m41142I());
            m41039q(0);
        }
    }

    /* renamed from: aq */
    void m40803aq() {
        float G = m41144G() / m41150A().m41142I();
        if (this.f3341bd == 0) {
            G = m41143H() / m41150A().m41139L();
        }
        m40792e(G);
    }

    /* renamed from: ar */
    void m40802ar() {
        int G = m41144G();
        if (this.f3341bd == 0) {
            G = m41143H();
        }
        m40811C(G);
    }

    /* renamed from: as */
    void m40801as() {
        int I = m41150A().m41142I() - m41144G();
        if (this.f3341bd == 0) {
            I = m41150A().m41139L() - m41143H();
        }
        m40809D(I);
    }

    /* renamed from: at */
    public void m40800at() {
        if (this.f3338ba != -1) {
            m40803aq();
        } else if (this.f3337aZ != -1.0f) {
            m40801as();
        } else if (this.f3339bb != -1) {
            m40802ar();
        }
    }

    /* renamed from: au */
    public boolean m40799au() {
        return this.f3337aZ != -1.0f && this.f3338ba == -1 && this.f3339bb == -1;
    }
}
