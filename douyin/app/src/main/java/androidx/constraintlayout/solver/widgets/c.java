package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* compiled from: ChainHead.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected ConstraintWidget f494a;

    /* renamed from: b  reason: collision with root package name */
    protected ConstraintWidget f495b;

    /* renamed from: c  reason: collision with root package name */
    protected ConstraintWidget f496c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget f497d;
    protected ConstraintWidget e;
    protected ConstraintWidget f;
    protected ConstraintWidget g;
    protected ArrayList<ConstraintWidget> h;
    protected int i;
    protected int j;
    protected float k = 0.0f;
    int l;
    int m;
    int n;
    boolean o;
    private int p;
    private boolean q;
    protected boolean r;
    protected boolean s;
    protected boolean t;
    protected boolean u;
    private boolean v;

    public c(ConstraintWidget constraintWidget, int i, boolean z) {
        this.q = false;
        this.f494a = constraintWidget;
        this.p = i;
        this.q = z;
    }

    private static boolean a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget.O() != 8 && constraintWidget.U[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int[] iArr = constraintWidget.r;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    private void j() {
        int i = this.p * 2;
        ConstraintWidget constraintWidget = this.f494a;
        boolean z = true;
        this.o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        ConstraintWidget constraintWidget3 = constraintWidget2;
        boolean z2 = false;
        while (!z2) {
            this.i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget2.H0;
            int i2 = this.p;
            constraintWidget2 = null;
            constraintWidgetArr[i2] = null;
            constraintWidget2.G0[i2] = null;
            if (constraintWidget2.O() != 8) {
                this.l++;
                if (constraintWidget2.b(this.p) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.m += constraintWidget2.c(this.p);
                }
                this.m += constraintWidget2.R[i].c();
                int i3 = i + 1;
                this.m += constraintWidget2.R[i3].c();
                this.n += constraintWidget2.R[i].c();
                this.n += constraintWidget2.R[i3].c();
                if (this.f495b == null) {
                    this.f495b = constraintWidget2;
                }
                this.f497d = constraintWidget2;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget2.U;
                int i4 = this.p;
                if (dimensionBehaviourArr[i4] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    int[] iArr = constraintWidget2.r;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.j++;
                        float[] fArr = constraintWidget2.F0;
                        int i5 = this.p;
                        float f = fArr[i5];
                        if (f > 0.0f) {
                            this.k += fArr[i5];
                        }
                        if (a(constraintWidget2, this.p)) {
                            if (f < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList<>();
                            }
                            this.h.add(constraintWidget2);
                        }
                        if (this.f == null) {
                            this.f = constraintWidget2;
                        }
                        ConstraintWidget constraintWidget4 = this.g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.G0[this.p] = constraintWidget2;
                        }
                        this.g = constraintWidget2;
                    }
                    if (this.p == 0) {
                        if (constraintWidget2.p != 0) {
                            this.o = false;
                        } else if (!(constraintWidget2.s == 0 && constraintWidget2.t == 0)) {
                            this.o = false;
                        }
                    } else if (constraintWidget2.q != 0) {
                        this.o = false;
                    } else if (!(constraintWidget2.v == 0 && constraintWidget2.w == 0)) {
                        this.o = false;
                    }
                    if (constraintWidget2.Y != 0.0f) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (constraintWidget3 != constraintWidget2) {
                constraintWidget3.H0[this.p] = constraintWidget2;
            }
            ConstraintAnchor constraintAnchor = constraintWidget2.R[i + 1].f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f484d;
                ConstraintAnchor[] constraintAnchorArr = constraintWidget5.R;
                if (constraintAnchorArr[i].f != null && constraintAnchorArr[i].f.f484d == constraintWidget2) {
                    constraintWidget2 = constraintWidget5;
                }
            }
            if (constraintWidget2 == null) {
                constraintWidget2 = constraintWidget2;
                z2 = true;
            }
            constraintWidget3 = constraintWidget2;
        }
        ConstraintWidget constraintWidget6 = this.f495b;
        if (constraintWidget6 != null) {
            this.m -= constraintWidget6.R[i].c();
        }
        ConstraintWidget constraintWidget7 = this.f497d;
        if (constraintWidget7 != null) {
            this.m -= constraintWidget7.R[i + 1].c();
        }
        this.f496c = constraintWidget2;
        if (this.p != 0 || !this.q) {
            this.e = this.f494a;
        } else {
            this.e = this.f496c;
        }
        if (!this.s || !this.r) {
            z = false;
        }
        this.t = z;
    }

    public ConstraintWidget b() {
        return this.f494a;
    }

    public ConstraintWidget c() {
        return this.f;
    }

    public ConstraintWidget d() {
        return this.f495b;
    }

    public ConstraintWidget e() {
        return this.e;
    }

    public ConstraintWidget f() {
        return this.f496c;
    }

    public ConstraintWidget g() {
        return this.g;
    }

    public ConstraintWidget h() {
        return this.f497d;
    }

    public float i() {
        return this.k;
    }

    public void a() {
        if (!this.v) {
            j();
        }
        this.v = true;
    }
}
