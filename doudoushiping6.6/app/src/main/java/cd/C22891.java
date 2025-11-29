package cd;

import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: cd.̗̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22891 extends C22705 {
    public static final int BOTTOM = 3;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int TOP = 2;

    /* renamed from: ̗̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private int f69540 = 0;

    /* renamed from: ̗̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    private ArrayList<C22718> f69541 = new ArrayList<>(4);

    /* renamed from: ̗̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private boolean f69542 = true;

    /* renamed from: ̖̙̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73369() {
        return true;
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73371(int i) {
        this.f69540 = i;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f69542 = z;
    }

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73370() {
        return this.f69542;
    }

    /* renamed from: ̖̖̙̗  reason: not valid java name and contains not printable characters */
    public void m73367() {
        super.̖̖̙̗();
        this.f69541.clear();
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73372(int i) {
        C22718 r5;
        C22718 r1;
        if (this.̗̖̗̙̗̗ != null && ((C22695) this.̗̖̗̙̗̗).m73075(2)) {
            switch (this.f69540) {
                case 0:
                    r5 = this.̗̙̗̗̗̙.̖̖̗̗();
                    break;
                case 1:
                    r5 = this.̗̙̗̙̗̙.̖̖̗̗();
                    break;
                case 2:
                    r5 = this.̗̖̗̗̖̗.̖̖̗̗();
                    break;
                case 3:
                    r5 = this.̗̙̗̗̗̗.̖̖̗̗();
                    break;
                default:
                    return;
            }
            r5.setType(5);
            int i2 = this.f69540;
            if (i2 == 0 || i2 == 1) {
                this.̗̖̗̗̖̗.̖̖̗̗().m69164((C22718) null, 0.0f);
                this.̗̙̗̗̗̗.̖̖̗̗().m69164((C22718) null, 0.0f);
            } else {
                this.̗̙̗̗̗̙.̖̖̗̗().m69164((C22718) null, 0.0f);
                this.̗̙̗̙̗̙.̖̖̗̗().m69164((C22718) null, 0.0f);
            }
            this.f69541.clear();
            for (int i3 = 0; i3 < this.f68737; i3++) {
                ConstraintWidget constraintWidget = this.f68738[i3];
                if (this.f69542 || constraintWidget.̖̙̙̗()) {
                    switch (this.f69540) {
                        case 0:
                            r1 = constraintWidget.̗̙̗̗̗̙.̖̖̗̗();
                            break;
                        case 1:
                            r1 = constraintWidget.̗̙̗̙̗̙.̖̖̗̗();
                            break;
                        case 2:
                            r1 = constraintWidget.̗̖̗̗̖̗.̖̖̗̗();
                            break;
                        case 3:
                            r1 = constraintWidget.̗̙̗̗̗̗.̖̖̗̗();
                            break;
                        default:
                            r1 = null;
                            break;
                    }
                    if (r1 != null) {
                        this.f69541.add(r1);
                        r1.m69137(r5);
                    }
                }
            }
        }
    }

    /* renamed from: ̖̙̖̗  reason: not valid java name and contains not printable characters */
    public void m73368() {
        C22718 r0;
        float f = Float.MAX_VALUE;
        switch (this.f69540) {
            case 0:
                r0 = this.̗̙̗̗̗̙.̖̖̗̗();
                break;
            case 1:
                r0 = this.̗̙̗̙̗̙.̖̖̗̗();
                f = 0.0f;
                break;
            case 2:
                r0 = this.̗̖̗̗̖̗.̖̖̗̗();
                break;
            case 3:
                r0 = this.̗̙̗̗̗̗.̖̖̗̗();
                f = 0.0f;
                break;
            default:
                return;
        }
        int size = this.f69541.size();
        C22718 r3 = null;
        for (int i = 0; i < size; i++) {
            C22718 r5 = this.f69541.get(i);
            if (r5.state == 1) {
                int i2 = this.f69540;
                if (i2 == 0 || i2 == 2) {
                    if (r5.f68776 < f) {
                        f = r5.f68776;
                        r3 = r5.f68773;
                    }
                } else if (r5.f68776 > f) {
                    f = r5.f68776;
                    r3 = r5.f68773;
                }
            } else {
                return;
            }
        }
        if (C22873.m73328() != null) {
            C22873.m73328().f69417++;
        }
        r0.f68773 = r3;
        r0.f68776 = f;
        r0.m73136();
        switch (this.f69540) {
            case 0:
                this.̗̙̗̙̗̙.̖̖̗̗().m69164(r3, f);
                return;
            case 1:
                this.̗̙̗̗̗̙.̖̖̗̗().m69164(r3, f);
                return;
            case 2:
                this.̗̙̗̗̗̗.̖̖̗̗().m69164(r3, f);
                return;
            case 3:
                this.̗̖̗̗̖̗.̖̖̗̗().m69164(r3, f);
                return;
            default:
                return;
        }
    }

    /* renamed from: ̗̙ */
    public void m68817(C22873 r11) {
        boolean z;
        this.̗̙̗̗̗̖[0] = this.̗̙̗̗̗̙;
        this.̗̙̗̗̗̖[2] = this.̗̖̗̗̖̗;
        this.̗̙̗̗̗̖[1] = this.̗̙̗̙̗̙;
        this.̗̙̗̗̗̖[3] = this.̗̙̗̗̗̗;
        for (int i = 0; i < this.̗̙̗̗̗̖.length; i++) {
            this.̗̙̗̗̗̖[i].̗̖̙̗̗̙ = r11.m68847(this.̗̙̗̗̗̖[i]);
        }
        int i2 = this.f69540;
        if (i2 >= 0 && i2 < 4) {
            ConstraintAnchor constraintAnchor = this.̗̙̗̗̗̖[this.f69540];
            int i3 = 0;
            while (true) {
                if (i3 >= this.f68737) {
                    z = false;
                    break;
                }
                ConstraintWidget constraintWidget = this.f68738[i3];
                if (this.f69542 || constraintWidget.̖̙̙̗()) {
                    int i4 = this.f69540;
                    if ((i4 != 0 && i4 != 1) || constraintWidget.̗̖̗̖̗() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        int i5 = this.f69540;
                        if ((i5 == 2 || i5 == 3) && constraintWidget.̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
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
            int i6 = this.f69540;
            if (i6 == 0 || i6 == 1) {
                if (̗̙̙̙̖().̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    z = false;
                }
            } else if (̗̙̙̙̖().̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z = false;
            }
            for (int i7 = 0; i7 < this.f68737; i7++) {
                ConstraintWidget constraintWidget2 = this.f68738[i7];
                if (this.f69542 || constraintWidget2.̖̙̙̗()) {
                    SolverVariable solverVariable = r11.m68847(constraintWidget2.̗̙̗̗̗̖[this.f69540]);
                    ConstraintAnchor[] constraintAnchorArr = constraintWidget2.̗̙̗̗̗̖;
                    int i8 = this.f69540;
                    constraintAnchorArr[i8].̗̖̙̗̗̙ = solverVariable;
                    if (i8 == 0 || i8 == 2) {
                        r11.m68873(constraintAnchor.̗̖̙̗̗̙, solverVariable, z);
                    } else {
                        r11.m68863(constraintAnchor.̗̖̙̗̗̙, solverVariable, z);
                    }
                }
            }
            int i9 = this.f69540;
            if (i9 == 0) {
                r11.m68846(this.̗̙̗̙̗̙.̗̖̙̗̗̙, this.̗̙̗̗̗̙.̗̖̙̗̗̙, 0, 6);
                if (!z) {
                    r11.m68846(this.̗̙̗̗̗̙.̗̖̙̗̗̙, this.̗̖̗̙̗̗.̗̙̗̙̗̙.̗̖̙̗̗̙, 0, 5);
                }
            } else if (i9 == 1) {
                r11.m68846(this.̗̙̗̗̗̙.̗̖̙̗̗̙, this.̗̙̗̙̗̙.̗̖̙̗̗̙, 0, 6);
                if (!z) {
                    r11.m68846(this.̗̙̗̗̗̙.̗̖̙̗̗̙, this.̗̖̗̙̗̗.̗̙̗̗̗̙.̗̖̙̗̗̙, 0, 5);
                }
            } else if (i9 == 2) {
                r11.m68846(this.̗̙̗̗̗̗.̗̖̙̗̗̙, this.̗̖̗̗̖̗.̗̖̙̗̗̙, 0, 6);
                if (!z) {
                    r11.m68846(this.̗̖̗̗̖̗.̗̖̙̗̗̙, this.̗̖̗̙̗̗.̗̙̗̗̗̗.̗̖̙̗̗̙, 0, 5);
                }
            } else if (i9 == 3) {
                r11.m68846(this.̗̖̗̗̖̗.̗̖̙̗̗̙, this.̗̙̗̗̗̗.̗̖̙̗̗̙, 0, 6);
                if (!z) {
                    r11.m68846(this.̗̖̗̗̖̗.̗̖̙̗̗̙, this.̗̖̗̙̗̗.̗̖̗̗̖̗.̗̖̙̗̗̙, 0, 5);
                }
            }
        }
    }
}
