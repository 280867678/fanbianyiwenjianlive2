package android.support.constraint.solver.widgets;

import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.c */
/* loaded from: classes3.dex */
public class C0285c {

    /* renamed from: a */
    protected ConstraintWidget f834a;

    /* renamed from: b */
    protected ConstraintWidget f835b;

    /* renamed from: c */
    protected ConstraintWidget f836c;

    /* renamed from: d */
    protected ConstraintWidget f837d;

    /* renamed from: e */
    protected ConstraintWidget f838e;

    /* renamed from: f */
    protected ConstraintWidget f839f;

    /* renamed from: g */
    protected ConstraintWidget f840g;

    /* renamed from: h */
    protected ArrayList<ConstraintWidget> f841h;

    /* renamed from: i */
    protected int f842i;

    /* renamed from: j */
    protected int f843j;

    /* renamed from: k */
    protected float f844k = 0.0f;

    /* renamed from: l */
    protected boolean f845l;

    /* renamed from: m */
    protected boolean f846m;

    /* renamed from: n */
    protected boolean f847n;

    /* renamed from: o */
    private int f848o;

    /* renamed from: p */
    private boolean f849p;

    /* renamed from: q */
    private boolean f850q;

    public C0285c(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f849p = false;
        this.f834a = constraintWidget;
        this.f848o = i;
        this.f849p = z;
    }

    /* renamed from: a */
    private static boolean m71810a(ConstraintWidget constraintWidget, int i) {
        return constraintWidget.m71935E() != 8 && constraintWidget.f791ac[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.f748A[i] == 0 || constraintWidget.f748A[i] == 3);
    }

    /* renamed from: j */
    private void m71801j() {
        int i = this.f848o * 2;
        boolean z = false;
        ConstraintWidget constraintWidget = this.f834a;
        boolean z2 = false;
        while (!z2) {
            this.f842i++;
            ConstraintWidget constraintWidget2 = null;
            constraintWidget.f777aI[this.f848o] = null;
            constraintWidget.f776aH[this.f848o] = null;
            if (constraintWidget.m71935E() != 8) {
                if (this.f835b == null) {
                    this.f835b = constraintWidget;
                }
                ConstraintWidget constraintWidget3 = this.f837d;
                if (constraintWidget3 != null) {
                    constraintWidget3.f777aI[this.f848o] = constraintWidget;
                }
                this.f837d = constraintWidget;
                if (constraintWidget.f791ac[this.f848o] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.f748A[this.f848o] == 0 || constraintWidget.f748A[this.f848o] == 3 || constraintWidget.f748A[this.f848o] == 2)) {
                    this.f843j++;
                    float f = constraintWidget.f775aG[this.f848o];
                    if (f > 0.0f) {
                        this.f844k += constraintWidget.f775aG[this.f848o];
                    }
                    if (m71810a(constraintWidget, this.f848o)) {
                        if (f < 0.0f) {
                            this.f845l = true;
                        } else {
                            this.f846m = true;
                        }
                        if (this.f841h == null) {
                            this.f841h = new ArrayList<>();
                        }
                        this.f841h.add(constraintWidget);
                    }
                    if (this.f839f == null) {
                        this.f839f = constraintWidget;
                    }
                    ConstraintWidget constraintWidget4 = this.f840g;
                    if (constraintWidget4 != null) {
                        constraintWidget4.f776aH[this.f848o] = constraintWidget;
                    }
                    this.f840g = constraintWidget;
                }
            }
            ConstraintAnchor constraintAnchor = constraintWidget.f767Y[i + 1].f708f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f706d;
                if (constraintWidget5.f767Y[i].f708f != null && constraintWidget5.f767Y[i].f708f.f706d == constraintWidget) {
                    constraintWidget2 = constraintWidget5;
                }
            }
            if (constraintWidget2 != null) {
                constraintWidget = constraintWidget2;
            } else {
                z2 = true;
            }
        }
        this.f836c = constraintWidget;
        if (this.f848o != 0 || !this.f849p) {
            this.f838e = this.f834a;
        } else {
            this.f838e = this.f836c;
        }
        if (this.f846m && this.f845l) {
            z = true;
        }
        this.f847n = z;
    }

    /* renamed from: a */
    public ConstraintWidget m71811a() {
        return this.f834a;
    }

    /* renamed from: b */
    public ConstraintWidget m71809b() {
        return this.f835b;
    }

    /* renamed from: c */
    public ConstraintWidget m71808c() {
        return this.f836c;
    }

    /* renamed from: d */
    public ConstraintWidget m71807d() {
        return this.f837d;
    }

    /* renamed from: e */
    public ConstraintWidget m71806e() {
        return this.f838e;
    }

    /* renamed from: f */
    public ConstraintWidget m71805f() {
        return this.f839f;
    }

    /* renamed from: g */
    public ConstraintWidget m71804g() {
        return this.f840g;
    }

    /* renamed from: h */
    public float m71803h() {
        return this.f844k;
    }

    /* renamed from: i */
    public void m71802i() {
        if (!this.f850q) {
            m71801j();
        }
        this.f850q = true;
    }
}
