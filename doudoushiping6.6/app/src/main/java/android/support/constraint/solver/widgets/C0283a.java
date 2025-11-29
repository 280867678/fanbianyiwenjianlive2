package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.a */
/* loaded from: classes3.dex */
public class C0283a extends C0292g {

    /* renamed from: a */
    public static final int f826a = 0;

    /* renamed from: b */
    public static final int f827b = 1;

    /* renamed from: c */
    public static final int f828c = 2;

    /* renamed from: d */
    public static final int f829d = 3;

    /* renamed from: aN */
    private int f830aN = 0;

    /* renamed from: aO */
    private ArrayList<C0295j> f831aO = new ArrayList<>(4);

    /* renamed from: aP */
    private boolean f832aP = true;

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo71755a() {
        return true;
    }

    /* renamed from: a */
    public void m71817a(int i) {
        this.f830aN = i;
    }

    /* renamed from: a */
    public void m71816a(boolean z) {
        this.f832aP = z;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71815b() {
        super.mo71815b();
        this.f831aO.clear();
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo71748b(int i) {
        C0295j jVar;
        C0295j jVar2;
        if (this.f792ad != null && ((C0289e) this.f792ad).m71779B(2)) {
            int i2 = this.f830aN;
            if (i2 == 0) {
                jVar = this.f759L.m71971a();
            } else if (i2 == 1) {
                jVar = this.f761N.m71971a();
            } else if (i2 == 2) {
                jVar = this.f760M.m71971a();
            } else if (i2 == 3) {
                jVar = this.f762O.m71971a();
            } else {
                return;
            }
            jVar.m71711b(5);
            int i3 = this.f830aN;
            if (i3 == 0 || i3 == 1) {
                this.f760M.m71971a().m71714a((C0295j) null, 0.0f);
                this.f762O.m71971a().m71714a((C0295j) null, 0.0f);
            } else {
                this.f759L.m71971a().m71714a((C0295j) null, 0.0f);
                this.f761N.m71971a().m71714a((C0295j) null, 0.0f);
            }
            this.f831aO.clear();
            for (int i4 = 0; i4 < this.f910aM; i4++) {
                ConstraintWidget constraintWidget = this.f909aL[i4];
                if (this.f832aP || constraintWidget.mo71755a()) {
                    int i5 = this.f830aN;
                    if (i5 == 0) {
                        jVar2 = constraintWidget.f759L.m71971a();
                    } else if (i5 == 1) {
                        jVar2 = constraintWidget.f761N.m71971a();
                    } else if (i5 != 2) {
                        jVar2 = i5 != 3 ? null : constraintWidget.f762O.m71971a();
                    } else {
                        jVar2 = constraintWidget.f760M.m71971a();
                    }
                    if (jVar2 != null) {
                        this.f831aO.add(jVar2);
                        jVar2.m71702a(jVar);
                    }
                }
            }
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: c */
    public void mo71814c() {
        C0295j jVar;
        int i = this.f830aN;
        float f = Float.MAX_VALUE;
        if (i != 0) {
            if (i == 1) {
                jVar = this.f761N.m71971a();
            } else if (i == 2) {
                jVar = this.f760M.m71971a();
            } else if (i == 3) {
                jVar = this.f762O.m71971a();
            } else {
                return;
            }
            f = 0.0f;
        } else {
            jVar = this.f759L.m71971a();
        }
        int size = this.f831aO.size();
        C0295j jVar2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            C0295j jVar3 = this.f831aO.get(i2);
            if (jVar3.f950r == 1) {
                int i3 = this.f830aN;
                if (i3 == 0 || i3 == 2) {
                    if (jVar3.f937f < f) {
                        f = jVar3.f937f;
                        jVar2 = jVar3.f936e;
                    }
                } else if (jVar3.f937f > f) {
                    f = jVar3.f937f;
                    jVar2 = jVar3.f936e;
                }
            } else {
                return;
            }
        }
        if (C0275e.m72037a() != null) {
            C0275e.m72037a().f697z++;
        }
        jVar.f936e = jVar2;
        jVar.f937f = f;
        jVar.m71698g();
        int i4 = this.f830aN;
        if (i4 == 0) {
            this.f761N.m71971a().m71714a(jVar2, f);
        } else if (i4 == 1) {
            this.f759L.m71971a().m71714a(jVar2, f);
        } else if (i4 == 2) {
            this.f762O.m71971a().m71714a(jVar2, f);
        } else if (i4 == 3) {
            this.f760M.m71971a().m71714a(jVar2, f);
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo71753a(C0275e eVar) {
        boolean z;
        int i;
        int i2;
        this.f767Y[0] = this.f759L;
        this.f767Y[2] = this.f760M;
        this.f767Y[1] = this.f761N;
        this.f767Y[3] = this.f762O;
        for (int i3 = 0; i3 < this.f767Y.length; i3++) {
            this.f767Y[i3].f711i = eVar.m72017a(this.f767Y[i3]);
        }
        int i4 = this.f830aN;
        if (i4 >= 0 && i4 < 4) {
            ConstraintAnchor constraintAnchor = this.f767Y[this.f830aN];
            for (int i5 = 0; i5 < this.f910aM; i5++) {
                ConstraintWidget constraintWidget = this.f909aL[i5];
                if ((this.f832aP || constraintWidget.mo71755a()) && ((((i = this.f830aN) == 0 || i == 1) && constraintWidget.m71873av() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) || (((i2 = this.f830aN) == 2 || i2 == 3) && constraintWidget.m71872aw() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT))) {
                    z = true;
                    break;
                }
            }
            z = false;
            int i6 = this.f830aN;
            if (i6 == 0 || i6 == 1 ? m71938B().m71873av() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT : m71938B().m71872aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z = false;
            }
            for (int i7 = 0; i7 < this.f910aM; i7++) {
                ConstraintWidget constraintWidget2 = this.f909aL[i7];
                if (this.f832aP || constraintWidget2.mo71755a()) {
                    SolverVariable a = eVar.m72017a(constraintWidget2.f767Y[this.f830aN]);
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f767Y;
                    int i8 = this.f830aN;
                    constraintAnchorArr[i8].f711i = a;
                    if (i8 == 0 || i8 == 2) {
                        eVar.m72010b(constraintAnchor.f711i, a, z);
                    } else {
                        eVar.m72028a(constraintAnchor.f711i, a, z);
                    }
                }
            }
            int i9 = this.f830aN;
            if (i9 == 0) {
                eVar.m72002c(this.f761N.f711i, this.f759L.f711i, 0, 6);
                if (!z) {
                    eVar.m72002c(this.f759L.f711i, this.f792ad.f761N.f711i, 0, 5);
                }
            } else if (i9 == 1) {
                eVar.m72002c(this.f759L.f711i, this.f761N.f711i, 0, 6);
                if (!z) {
                    eVar.m72002c(this.f759L.f711i, this.f792ad.f759L.f711i, 0, 5);
                }
            } else if (i9 == 2) {
                eVar.m72002c(this.f762O.f711i, this.f760M.f711i, 0, 6);
                if (!z) {
                    eVar.m72002c(this.f760M.f711i, this.f792ad.f762O.f711i, 0, 5);
                }
            } else if (i9 == 3) {
                eVar.m72002c(this.f760M.f711i, this.f762O.f711i, 0, 6);
                if (!z) {
                    eVar.m72002c(this.f760M.f711i, this.f792ad.f760M.f711i, 0, 5);
                }
            }
        }
    }
}
