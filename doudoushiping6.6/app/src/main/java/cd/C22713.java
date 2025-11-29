package cd;

import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22713 extends ConstraintWidget {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    /* renamed from: ̗̗̗̗̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68748 = 0;

    /* renamed from: ̗̗̗̗̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68749 = -1;

    /* renamed from: ̗̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    public static final int f68750 = 2;

    /* renamed from: ̗̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    public static final int f68751 = 1;

    /* renamed from: ̗̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    protected float f68756 = -1.0f;

    /* renamed from: ̗̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    protected int f68755 = -1;

    /* renamed from: ̖̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    protected int f68752 = -1;

    /* renamed from: ̙̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    private ConstraintAnchor f68758 = this.̗̖̗̗̖̗;
    private int mOrientation = 0;

    /* renamed from: ̙̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68759 = false;

    /* renamed from: ̖̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    private int f68753 = 0;

    /* renamed from: ̙̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    private C22722 f68757 = new C22722();

    /* renamed from: ̖̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68754 = 8;

    public String getType() {
        return CryptoBox.decrypt("22005E22AE37F812F4B9DA9D8F1A8414");
    }

    /* renamed from: ̖̙̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73094() {
        return true;
    }

    public C22713() {
        this.̗̙̗̙̙̖.clear();
        this.̗̙̗̙̙̖.add(this.f68758);
        int length = this.̗̙̗̗̗̖.length;
        for (int i = 0; i < length; i++) {
            this.̗̙̗̗̗̖[i] = this.f68758;
        }
    }

    /* renamed from: ̗̗̖̗̙  reason: not valid java name and contains not printable characters */
    public int m73099() {
        if (this.f68756 != -1.0f) {
            return 0;
        }
        if (this.f68755 != -1) {
            return 1;
        }
        return this.f68752 != -1 ? 2 : -1;
    }

    /* renamed from: ̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    public C22722 m73105() {
        C22722 r0 = this.f68757;
        int i = ̗̙̖̗̙() - this.f68754;
        int i2 = ̗̖̙̖̖();
        int i3 = this.f68754;
        r0.setBounds(i, i2 - (i3 * 2), i3 * 2, i3 * 2);
        if (getOrientation() == 0) {
            C22722 r02 = this.f68757;
            int i4 = ̗̙̖̗̙() - (this.f68754 * 2);
            int i5 = ̗̖̙̖̖();
            int i6 = this.f68754;
            r02.setBounds(i4, i5 - i6, i6 * 2, i6 * 2);
        }
        return this.f68757;
    }

    public void setOrientation(int i) {
        if (this.mOrientation != i) {
            this.mOrientation = i;
            this.̗̙̗̙̙̖.clear();
            if (this.mOrientation == 1) {
                this.f68758 = this.̗̙̗̗̗̙;
            } else {
                this.f68758 = this.̗̖̗̗̖̗;
            }
            this.̗̙̗̙̙̖.add(this.f68758);
            int length = this.̗̙̗̗̗̖.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.̗̙̗̗̗̖[i2] = this.f68758;
            }
        }
    }

    /* renamed from: ̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    public ConstraintAnchor m73098() {
        return this.f68758;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    /* renamed from: ̗̙̖̖  reason: not valid java name and contains not printable characters */
    public void m73108(int i) {
        this.f68753 = i;
    }

    /* renamed from: ̖̙ */
    public void m69173(boolean z) {
        if (this.f68759 != z) {
            this.f68759 = z;
        }
    }

    /* renamed from: ̗ */
    public ConstraintAnchor m69172(ConstraintAnchor.Type type) {
        switch (C22709.f68744[type.ordinal()]) {
            case 1:
            case 2:
                if (this.mOrientation == 1) {
                    return this.f68758;
                }
                break;
            case 3:
            case 4:
                if (this.mOrientation == 0) {
                    return this.f68758;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }

    /* renamed from: ̗̙̗̖̙  reason: not valid java name and contains not printable characters */
    public ArrayList<ConstraintAnchor> m73109() {
        return this.̗̙̗̙̙̖;
    }

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    public void m73095(int i) {
        m69169(i / 100.0f);
    }

    /* renamed from: ̙̙ */
    public void m69169(float f) {
        if (f > -1.0f) {
            this.f68756 = f;
            this.f68755 = -1;
            this.f68752 = -1;
        }
    }

    /* renamed from: ̗̙̗̙  reason: not valid java name and contains not printable characters */
    public void m73110(int i) {
        if (i > -1) {
            this.f68756 = -1.0f;
            this.f68755 = i;
            this.f68752 = -1;
        }
    }

    /* renamed from: ̗̖̙̙  reason: not valid java name and contains not printable characters */
    public void m73096(int i) {
        if (i > -1) {
            this.f68756 = -1.0f;
            this.f68755 = -1;
            this.f68752 = i;
        }
    }

    /* renamed from: ̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    public float m73104() {
        return this.f68756;
    }

    /* renamed from: ̗̗̙̙̖  reason: not valid java name and contains not printable characters */
    public int m73106() {
        return this.f68755;
    }

    /* renamed from: ̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    public int m73097() {
        return this.f68752;
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73107(int i) {
        ConstraintWidget constraintWidget = ̗̙̙̙̖();
        if (constraintWidget != null) {
            if (getOrientation() == 1) {
                this.̗̖̗̗̖̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), 0);
                this.̗̙̗̗̗̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), 0);
                if (this.f68755 != -1) {
                    this.̗̙̗̗̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), this.f68755);
                    this.̗̙̗̙̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), this.f68755);
                } else if (this.f68752 != -1) {
                    this.̗̙̗̗̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̙̗̙.̖̖̗̗(), -this.f68752);
                    this.̗̙̗̙̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̙̗̙.̖̖̗̗(), -this.f68752);
                } else if (this.f68756 != -1.0f && constraintWidget.̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i2 = (int) (constraintWidget.̖̖̗̖̖ * this.f68756);
                    this.̗̙̗̗̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), i2);
                    this.̗̙̗̙̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), i2);
                }
            } else {
                this.̗̙̗̗̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), 0);
                this.̗̙̗̙̗̙.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̙.̖̖̗̗(), 0);
                if (this.f68755 != -1) {
                    this.̗̖̗̗̖̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), this.f68755);
                    this.̗̙̗̗̗̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), this.f68755);
                } else if (this.f68752 != -1) {
                    this.̗̖̗̗̖̗.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̗.̖̖̗̗(), -this.f68752);
                    this.̗̙̗̗̗̗.̖̖̗̗().m69165(1, constraintWidget.̗̙̗̗̗̗.̖̖̗̗(), -this.f68752);
                } else if (this.f68756 != -1.0f && constraintWidget.̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int i3 = (int) (constraintWidget.̙̗̖̗̖ * this.f68756);
                    this.̗̖̗̗̖̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), i3);
                    this.̗̙̗̗̗̗.̖̖̗̗().m69165(1, constraintWidget.̗̖̗̗̖̗.̖̖̗̗(), i3);
                }
            }
        }
    }

    /* renamed from: ̗̙ */
    public void m69170(C22873 r10) {
        C22695 r0 = (C22695) ̗̙̙̙̖();
        if (r0 != null) {
            ConstraintAnchor constraintAnchor = r0.̗(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor constraintAnchor2 = r0.̗(ConstraintAnchor.Type.RIGHT);
            boolean z = this.̗̖̗̙̗̗ != null && this.̗̖̗̙̗̗.̗̗̙̖̙̙[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.mOrientation == 0) {
                constraintAnchor = r0.̗(ConstraintAnchor.Type.TOP);
                constraintAnchor2 = r0.̗(ConstraintAnchor.Type.BOTTOM);
                z = this.̗̖̗̙̗̗ != null && this.̗̖̗̙̗̗.̗̗̙̖̙̙[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.f68755 != -1) {
                SolverVariable solverVariable = r10.m68847(this.f68758);
                r10.m68846(solverVariable, r10.m68847(constraintAnchor), this.f68755, 6);
                if (z) {
                    r10.m68865(r10.m68847(constraintAnchor2), solverVariable, 0, 5);
                }
            } else if (this.f68752 != -1) {
                SolverVariable solverVariable2 = r10.m68847(this.f68758);
                SolverVariable solverVariable3 = r10.m68847(constraintAnchor2);
                r10.m68846(solverVariable2, solverVariable3, -this.f68752, 6);
                if (z) {
                    r10.m68865(solverVariable2, r10.m68847(constraintAnchor), 0, 5);
                    r10.m68865(solverVariable3, solverVariable2, 0, 5);
                }
            } else if (this.f68756 != -1.0f) {
                r10.m68845(C22873.m68854(r10, r10.m68847(this.f68758), r10.m68847(constraintAnchor), r10.m68847(constraintAnchor2), this.f68756, this.f68759));
            }
        }
    }

    /* renamed from: ̗̗ */
    public void m69171(C22873 r4) {
        if (̗̙̙̙̖() != null) {
            int i = r4.m68851(this.f68758);
            if (this.mOrientation == 1) {
                setX(i);
                setY(0);
                setHeight(̗̙̙̙̖().getHeight());
                setWidth(0);
                return;
            }
            setX(0);
            setY(i);
            setWidth(̗̙̙̙̖().getWidth());
            setHeight(0);
        }
    }

    /* renamed from: ̖̖̖  reason: not valid java name and contains not printable characters */
    public void m73093(int i, int i2) {
        if (this.mOrientation == 1) {
            int i3 = i - this.̗̖̗̗̗̖;
            if (this.f68755 != -1) {
                m73110(i3);
            } else if (this.f68752 != -1) {
                m73096(̗̙̙̙̖().getWidth() - i3);
            } else if (this.f68756 != -1.0f) {
                m69169(i3 / ̗̙̙̙̖().getWidth());
            }
        } else {
            int i4 = i2 - this.̗̗̙̖̙̗;
            if (this.f68755 != -1) {
                m73110(i4);
            } else if (this.f68752 != -1) {
                m73096(̗̙̙̙̖().getHeight() - i4);
            } else if (this.f68756 != -1.0f) {
                m69169(i4 / ̗̙̙̙̖().getHeight());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    public void m73103() {
        float x = getX() / ̗̙̙̙̖().getWidth();
        if (this.mOrientation == 0) {
            x = getY() / ̗̙̙̙̖().getHeight();
        }
        m69169(x);
    }

    /* renamed from: ̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    void m73102() {
        int x = getX();
        if (this.mOrientation == 0) {
            x = getY();
        }
        m73110(x);
    }

    /* renamed from: ̗̗̗̖̙  reason: not valid java name and contains not printable characters */
    void m73100() {
        int width = ̗̙̙̙̖().getWidth() - getX();
        if (this.mOrientation == 0) {
            width = ̗̙̙̙̖().getHeight() - getY();
        }
        m73096(width);
    }

    /* renamed from: ̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73101() {
        if (this.f68755 != -1) {
            m73103();
        } else if (this.f68756 != -1.0f) {
            m73100();
        } else if (this.f68752 != -1) {
            m73102();
        }
    }
}
