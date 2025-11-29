package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: cd.̗̖̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22669 {
    private int mOrientation;

    /* renamed from: ̗̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    protected boolean f68600;

    /* renamed from: ̗̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68601;

    /* renamed from: ̗̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68602;

    /* renamed from: ̗̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68603;

    /* renamed from: ̗̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68604;

    /* renamed from: ̗̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    protected ArrayList<ConstraintWidget> f68605;

    /* renamed from: ̗̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    protected boolean f68606;

    /* renamed from: ̗̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68607;

    /* renamed from: ̗̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    protected int f68608;

    /* renamed from: ̗̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68609;

    /* renamed from: ̗̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68610;

    /* renamed from: ̗̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68611;

    /* renamed from: ̗̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget f68612;

    /* renamed from: ̗̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    protected int f68613;

    /* renamed from: ̗̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    protected boolean f68614;

    /* renamed from: ̗̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    protected float f68615 = 0.0f;

    public C22669(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f68611 = false;
        this.f68612 = constraintWidget;
        this.mOrientation = i;
        this.f68611 = z;
    }

    /* renamed from: ̖ */
    private static boolean m69232(ConstraintWidget constraintWidget, int i) {
        return constraintWidget.getVisibility() != 8 && constraintWidget.̗̗̙̖̙̙[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.̗̙̗̖̗̗[i] == 0 || constraintWidget.̗̙̗̖̗̗[i] == 3);
    }

    /* renamed from: ̖̙̙̖  reason: not valid java name and contains not printable characters */
    private void m73009() {
        int i = this.mOrientation * 2;
        boolean z = false;
        ConstraintWidget constraintWidget = this.f68612;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z2 = false;
        while (!z2) {
            this.f68613++;
            ConstraintWidget constraintWidget3 = null;
            constraintWidget.̗̗̙̗̖̗[this.mOrientation] = null;
            constraintWidget.̗̗̖̖̗̖[this.mOrientation] = null;
            if (constraintWidget.getVisibility() != 8) {
                if (this.f68601 == null) {
                    this.f68601 = constraintWidget;
                }
                this.f68609 = constraintWidget;
                if (constraintWidget.̗̗̙̖̙̙[this.mOrientation] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.̗̙̗̖̗̗[this.mOrientation] == 0 || constraintWidget.̗̙̗̖̗̗[this.mOrientation] == 3 || constraintWidget.̗̙̗̖̗̗[this.mOrientation] == 2)) {
                    this.f68608++;
                    float f = constraintWidget.̗̗̖̖̗̗[this.mOrientation];
                    if (f > 0.0f) {
                        this.f68615 += constraintWidget.̗̗̖̖̗̗[this.mOrientation];
                    }
                    if (m69232(constraintWidget, this.mOrientation)) {
                        if (f < 0.0f) {
                            this.f68614 = true;
                        } else {
                            this.f68606 = true;
                        }
                        if (this.f68605 == null) {
                            this.f68605 = new ArrayList<>();
                        }
                        this.f68605.add(constraintWidget);
                    }
                    if (this.f68602 == null) {
                        this.f68602 = constraintWidget;
                    }
                    ConstraintWidget constraintWidget4 = this.f68610;
                    if (constraintWidget4 != null) {
                        constraintWidget4.̗̗̖̖̗̖[this.mOrientation] = constraintWidget;
                    }
                    this.f68610 = constraintWidget;
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.̗̗̙̗̖̗[this.mOrientation] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.̗̙̗̗̗̖[i + 1].̗̙̖̗̖̗;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.̗̖̙̗̖̗;
                if (constraintWidget5.̗̙̗̗̗̖[i].̗̙̖̗̖̗ != null && constraintWidget5.̗̙̗̗̗̖[i].̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z2 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        this.f68604 = constraintWidget;
        if (this.mOrientation != 0 || !this.f68611) {
            this.f68603 = this.f68612;
        } else {
            this.f68603 = this.f68604;
        }
        if (this.f68606 && this.f68614) {
            z = true;
        }
        this.f68600 = z;
    }

    /* renamed from: ̙̖̙̙  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73015() {
        return this.f68612;
    }

    /* renamed from: ̙̙̗̗  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73018() {
        return this.f68601;
    }

    /* renamed from: ̙̙̖̙  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73017() {
        return this.f68604;
    }

    /* renamed from: ̖̖̖̖  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73010() {
        return this.f68609;
    }

    /* renamed from: ̖̖̗̙  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73011() {
        return this.f68603;
    }

    /* renamed from: ̙̖̙̗  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73014() {
        return this.f68602;
    }

    /* renamed from: ̖̙̖̖  reason: not valid java name and contains not printable characters */
    public ConstraintWidget m73012() {
        return this.f68610;
    }

    /* renamed from: ̙̙̖̗  reason: not valid java name and contains not printable characters */
    public float m73016() {
        return this.f68615;
    }

    /* renamed from: ̙̖̙̖  reason: not valid java name and contains not printable characters */
    public void m73013() {
        if (!this.f68607) {
            m73009();
        }
        this.f68607 = true;
    }
}
