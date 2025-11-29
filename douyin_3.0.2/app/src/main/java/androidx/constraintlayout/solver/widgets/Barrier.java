package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.b */
/* loaded from: classes.dex */
public class Barrier extends Helper {

    /* renamed from: a */
    public static final int f2146a = 0;

    /* renamed from: b */
    public static final int f2147b = 1;

    /* renamed from: c */
    public static final int f2148c = 2;

    /* renamed from: d */
    public static final int f2149d = 3;

    /* renamed from: aT */
    private int f2150aT = 0;

    /* renamed from: aU */
    private ArrayList<ResolutionAnchor> f2151aU = new ArrayList<>(4);

    /* renamed from: aV */
    private boolean f2152aV = true;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public boolean mo36800a() {
        return true;
    }

    /* renamed from: a */
    public void m36871a(int i) {
        this.f2150aT = i;
    }

    /* renamed from: a */
    public void m36870a(boolean z) {
        this.f2152aV = z;
    }

    /* renamed from: b */
    public boolean m36869b() {
        return this.f2152aV;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c */
    public void mo36868c() {
        super.mo36868c();
        this.f2151aU.clear();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: b */
    public void mo36793b(int i) {
        ResolutionAnchor lVar;
        ResolutionAnchor lVar2;
        if (this.f2111ae != null && ((ConstraintWidgetContainer) this.f2111ae).m36832F(2)) {
            switch (this.f2150aT) {
                case 0:
                    lVar = this.f2074M.m37045a();
                    break;
                case 1:
                    lVar = this.f2076O.m37045a();
                    break;
                case 2:
                    lVar = this.f2075N.m37045a();
                    break;
                case 3:
                    lVar = this.f2077P.m37045a();
                    break;
                default:
                    return;
            }
            lVar.m36755b(5);
            int i2 = this.f2150aT;
            if (i2 == 0 || i2 == 1) {
                this.f2075N.m37045a().m36758a((ResolutionAnchor) null, 0.0f);
                this.f2077P.m37045a().m36758a((ResolutionAnchor) null, 0.0f);
            } else {
                this.f2074M.m37045a().m36758a((ResolutionAnchor) null, 0.0f);
                this.f2076O.m37045a().m36758a((ResolutionAnchor) null, 0.0f);
            }
            this.f2151aU.clear();
            for (int i3 = 0; i3 < this.f2248aS; i3++) {
                ConstraintWidget constraintWidget = this.f2247aR[i3];
                if (this.f2152aV || constraintWidget.mo36800a()) {
                    switch (this.f2150aT) {
                        case 0:
                            lVar2 = constraintWidget.f2074M.m37045a();
                            break;
                        case 1:
                            lVar2 = constraintWidget.f2076O.m37045a();
                            break;
                        case 2:
                            lVar2 = constraintWidget.f2075N.m37045a();
                            break;
                        case 3:
                            lVar2 = constraintWidget.f2077P.m37045a();
                            break;
                        default:
                            lVar2 = null;
                            break;
                    }
                    if (lVar2 != null) {
                        this.f2151aU.add(lVar2);
                        lVar2.m36746a(lVar);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public void mo36867d() {
        ResolutionAnchor lVar;
        float f = Float.MAX_VALUE;
        switch (this.f2150aT) {
            case 0:
                lVar = this.f2074M.m37045a();
                break;
            case 1:
                lVar = this.f2076O.m37045a();
                f = 0.0f;
                break;
            case 2:
                lVar = this.f2075N.m37045a();
                break;
            case 3:
                lVar = this.f2077P.m37045a();
                f = 0.0f;
                break;
            default:
                return;
        }
        int size = this.f2151aU.size();
        ResolutionAnchor lVar2 = null;
        for (int i = 0; i < size; i++) {
            ResolutionAnchor lVar3 = this.f2151aU.get(i);
            if (lVar3.f2289r == 1) {
                int i2 = this.f2150aT;
                if (i2 == 0 || i2 == 2) {
                    if (lVar3.f2276f < f) {
                        f = lVar3.f2276f;
                        lVar2 = lVar3.f2275e;
                    }
                } else if (lVar3.f2276f > f) {
                    f = lVar3.f2276f;
                    lVar2 = lVar3.f2275e;
                }
            } else {
                return;
            }
        }
        if (LinearSystem.m37111a() != null) {
            LinearSystem.m37111a().f2011z++;
        }
        lVar.f2275e = lVar2;
        lVar.f2276f = f;
        lVar.m36742g();
        switch (this.f2150aT) {
            case 0:
                this.f2076O.m37045a().m36758a(lVar2, f);
                return;
            case 1:
                this.f2074M.m37045a().m36758a(lVar2, f);
                return;
            case 2:
                this.f2077P.m37045a().m36758a(lVar2, f);
                return;
            case 3:
                this.f2075N.m37045a().m36758a(lVar2, f);
                return;
            default:
                return;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo36798a(LinearSystem eVar) {
        boolean z;
        this.f2082Z[0] = this.f2074M;
        this.f2082Z[2] = this.f2075N;
        this.f2082Z[1] = this.f2076O;
        this.f2082Z[3] = this.f2077P;
        for (int i = 0; i < this.f2082Z.length; i++) {
            this.f2082Z[i].f2025i = eVar.m37091a(this.f2082Z[i]);
        }
        int i2 = this.f2150aT;
        if (i2 >= 0 && i2 < 4) {
            ConstraintAnchor constraintAnchor = this.f2082Z[this.f2150aT];
            int i3 = 0;
            while (true) {
                if (i3 >= this.f2248aS) {
                    z = false;
                    break;
                }
                ConstraintWidget constraintWidget = this.f2247aR[i3];
                if (this.f2152aV || constraintWidget.mo36800a()) {
                    int i4 = this.f2150aT;
                    if ((i4 != 0 && i4 != 1) || constraintWidget.m36941av() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        int i5 = this.f2150aT;
                        if ((i5 == 2 || i5 == 3) && constraintWidget.m36940aw() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            z = true;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                i3++;
            }
            int i6 = this.f2150aT;
            if (i6 == 0 || i6 == 1) {
                if (m37011B().m36941av() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    z = false;
                }
            } else if (m37011B().m36940aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z = false;
            }
            for (int i7 = 0; i7 < this.f2248aS; i7++) {
                ConstraintWidget constraintWidget2 = this.f2247aR[i7];
                if (this.f2152aV || constraintWidget2.mo36800a()) {
                    SolverVariable a = eVar.m37091a(constraintWidget2.f2082Z[this.f2150aT]);
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f2082Z;
                    int i8 = this.f2150aT;
                    constraintAnchorArr[i8].f2025i = a;
                    if (i8 == 0 || i8 == 2) {
                        eVar.m37084b(constraintAnchor.f2025i, a, z);
                    } else {
                        eVar.m37102a(constraintAnchor.f2025i, a, z);
                    }
                }
            }
            int i9 = this.f2150aT;
            if (i9 == 0) {
                eVar.m37076c(this.f2076O.f2025i, this.f2074M.f2025i, 0, 6);
                if (!z) {
                    eVar.m37076c(this.f2074M.f2025i, this.f2111ae.f2076O.f2025i, 0, 5);
                }
            } else if (i9 == 1) {
                eVar.m37076c(this.f2074M.f2025i, this.f2076O.f2025i, 0, 6);
                if (!z) {
                    eVar.m37076c(this.f2074M.f2025i, this.f2111ae.f2074M.f2025i, 0, 5);
                }
            } else if (i9 == 2) {
                eVar.m37076c(this.f2077P.f2025i, this.f2075N.f2025i, 0, 6);
                if (!z) {
                    eVar.m37076c(this.f2075N.f2025i, this.f2111ae.f2077P.f2025i, 0, 5);
                }
            } else if (i9 == 3) {
                eVar.m37076c(this.f2075N.f2025i, this.f2077P.f2025i, 0, 6);
                if (!z) {
                    eVar.m37076c(this.f2075N.f2025i, this.f2111ae.f2075N.f2025i, 0, 5);
                }
            }
        }
    }
}
