package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.c */
/* loaded from: classes.dex */
public class ChainHead {

    /* renamed from: a */
    protected ConstraintWidget f3222a;

    /* renamed from: b */
    protected ConstraintWidget f3223b;

    /* renamed from: c */
    protected ConstraintWidget f3224c;

    /* renamed from: d */
    protected ConstraintWidget f3225d;

    /* renamed from: e */
    protected ConstraintWidget f3226e;

    /* renamed from: f */
    protected ConstraintWidget f3227f;

    /* renamed from: g */
    protected ConstraintWidget f3228g;

    /* renamed from: h */
    protected ArrayList<ConstraintWidget> f3229h;

    /* renamed from: i */
    protected int f3230i;

    /* renamed from: j */
    protected int f3231j;

    /* renamed from: k */
    protected float f3232k = 0.0f;

    /* renamed from: l */
    int f3233l;

    /* renamed from: m */
    int f3234m;

    /* renamed from: n */
    int f3235n;

    /* renamed from: o */
    boolean f3236o;

    /* renamed from: p */
    protected boolean f3237p;

    /* renamed from: q */
    protected boolean f3238q;

    /* renamed from: r */
    protected boolean f3239r;

    /* renamed from: s */
    protected boolean f3240s;

    /* renamed from: t */
    private int f3241t;

    /* renamed from: u */
    private boolean f3242u;

    /* renamed from: v */
    private boolean f3243v;

    public ChainHead(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f3242u = false;
        this.f3222a = constraintWidget;
        this.f3241t = i;
        this.f3242u = z;
    }

    /* renamed from: a */
    private static boolean m40914a(ConstraintWidget constraintWidget, int i) {
        return constraintWidget.m41146E() != 8 && constraintWidget.f3057ak[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.f3010I[i] == 0 || constraintWidget.f3010I[i] == 3);
    }

    /* renamed from: j */
    private void m40905j() {
        int i = this.f3241t * 2;
        ConstraintWidget constraintWidget = this.f3222a;
        boolean z = true;
        this.f3236o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        ConstraintWidget constraintWidget3 = constraintWidget2;
        boolean z2 = false;
        while (!z2) {
            this.f3230i++;
            constraintWidget2 = null;
            constraintWidget2.f3047aT[this.f3241t] = null;
            constraintWidget2.f3046aS[this.f3241t] = null;
            if (constraintWidget2.m41146E() != 8) {
                this.f3233l++;
                if (constraintWidget2.m41024y(this.f3241t) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3234m += constraintWidget2.m41049l(this.f3241t);
                }
                this.f3234m += constraintWidget2.f3055ag[i].m41157j();
                int i2 = i + 1;
                this.f3234m += constraintWidget2.f3055ag[i2].m41157j();
                this.f3235n += constraintWidget2.f3055ag[i].m41157j();
                this.f3235n += constraintWidget2.f3055ag[i2].m41157j();
                if (this.f3223b == null) {
                    this.f3223b = constraintWidget2;
                }
                this.f3225d = constraintWidget2;
                if (constraintWidget2.f3057ak[this.f3241t] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    if (constraintWidget2.f3010I[this.f3241t] == 0 || constraintWidget2.f3010I[this.f3241t] == 3 || constraintWidget2.f3010I[this.f3241t] == 2) {
                        this.f3231j++;
                        float f = constraintWidget2.f3045aR[this.f3241t];
                        if (f > 0.0f) {
                            this.f3232k += constraintWidget2.f3045aR[this.f3241t];
                        }
                        if (m40914a(constraintWidget2, this.f3241t)) {
                            if (f < 0.0f) {
                                this.f3237p = true;
                            } else {
                                this.f3238q = true;
                            }
                            if (this.f3229h == null) {
                                this.f3229h = new ArrayList<>();
                            }
                            this.f3229h.add(constraintWidget2);
                        }
                        if (this.f3227f == null) {
                            this.f3227f = constraintWidget2;
                        }
                        ConstraintWidget constraintWidget4 = this.f3228g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.f3046aS[this.f3241t] = constraintWidget2;
                        }
                        this.f3228g = constraintWidget2;
                    }
                    if (this.f3241t == 0) {
                        if (constraintWidget2.f3008G != 0) {
                            this.f3236o = false;
                        } else if (!(constraintWidget2.f3011J == 0 && constraintWidget2.f3012K == 0)) {
                            this.f3236o = false;
                        }
                    } else if (constraintWidget2.f3009H != 0) {
                        this.f3236o = false;
                    } else if (!(constraintWidget2.f3014M == 0 && constraintWidget2.f3015N == 0)) {
                        this.f3236o = false;
                    }
                    if (constraintWidget2.f3061ao != 0.0f) {
                        this.f3236o = false;
                        this.f3240s = true;
                    }
                }
            }
            if (constraintWidget3 != constraintWidget2) {
                constraintWidget3.f3047aT[this.f3241t] = constraintWidget2;
            }
            ConstraintAnchor constraintAnchor = constraintWidget2.f3055ag[i + 1].f2969c;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f2967a;
                if (constraintWidget5.f3055ag[i].f2969c != null && constraintWidget5.f3055ag[i].f2969c.f2967a == constraintWidget2) {
                    constraintWidget2 = constraintWidget5;
                }
            }
            if (constraintWidget2 == null) {
                constraintWidget2 = constraintWidget2;
                z2 = true;
            }
            constraintWidget3 = constraintWidget2;
        }
        ConstraintWidget constraintWidget6 = this.f3223b;
        if (constraintWidget6 != null) {
            this.f3234m -= constraintWidget6.f3055ag[i].m41157j();
        }
        ConstraintWidget constraintWidget7 = this.f3225d;
        if (constraintWidget7 != null) {
            this.f3234m -= constraintWidget7.f3055ag[i + 1].m41157j();
        }
        this.f3224c = constraintWidget2;
        if (this.f3241t != 0 || !this.f3242u) {
            this.f3226e = this.f3222a;
        } else {
            this.f3226e = this.f3224c;
        }
        if (!this.f3238q || !this.f3237p) {
            z = false;
        }
        this.f3239r = z;
    }

    /* renamed from: a */
    public ConstraintWidget m40915a() {
        return this.f3222a;
    }

    /* renamed from: b */
    public ConstraintWidget m40913b() {
        return this.f3223b;
    }

    /* renamed from: c */
    public ConstraintWidget m40912c() {
        return this.f3224c;
    }

    /* renamed from: d */
    public ConstraintWidget m40911d() {
        return this.f3225d;
    }

    /* renamed from: e */
    public ConstraintWidget m40910e() {
        return this.f3226e;
    }

    /* renamed from: f */
    public ConstraintWidget m40909f() {
        return this.f3227f;
    }

    /* renamed from: g */
    public ConstraintWidget m40908g() {
        return this.f3228g;
    }

    /* renamed from: h */
    public float m40907h() {
        return this.f3232k;
    }

    /* renamed from: i */
    public void m40906i() {
        if (!this.f3243v) {
            m40905j();
        }
        this.f3243v = true;
    }
}
