package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ChainHead {

    /* renamed from: a */
    public ConstraintWidget f2288a;

    /* renamed from: b */
    public ConstraintWidget f2289b;

    /* renamed from: c */
    public ConstraintWidget f2290c;

    /* renamed from: d */
    public ConstraintWidget f2291d;

    /* renamed from: e */
    public ConstraintWidget f2292e;

    /* renamed from: f */
    public ConstraintWidget f2293f;

    /* renamed from: g */
    public ConstraintWidget f2294g;

    /* renamed from: h */
    public ArrayList<ConstraintWidget> f2295h;

    /* renamed from: i */
    public int f2296i;

    /* renamed from: j */
    public int f2297j;

    /* renamed from: k */
    public float f2298k = 0.0f;

    /* renamed from: l */
    public int f2299l;

    /* renamed from: m */
    public int f2300m;

    /* renamed from: n */
    public int f2301n;

    /* renamed from: o */
    public boolean f2302o;

    /* renamed from: p */
    public int f2303p;

    /* renamed from: q */
    public boolean f2304q;

    /* renamed from: r */
    public boolean f2305r;

    /* renamed from: s */
    public boolean f2306s;

    /* renamed from: t */
    public boolean f2307t;

    /* renamed from: u */
    public boolean f2308u;

    /* renamed from: v */
    public boolean f2309v;

    public ChainHead(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f2304q = false;
        this.f2288a = constraintWidget;
        this.f2303p = i;
        this.f2304q = z;
    }

    /* renamed from: a */
    public static boolean m40837a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget.m40744z() != 8 && constraintWidget.f2350P[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int[] iArr = constraintWidget.f2388o;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m40836b() {
        int i = this.f2303p * 2;
        ConstraintWidget constraintWidget = this.f2288a;
        boolean z = true;
        this.f2302o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        ConstraintWidget constraintWidget3 = constraintWidget2;
        boolean z2 = false;
        while (!z2) {
            this.f2296i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget2.f2336Da;
            int i2 = this.f2303p;
            ConstraintWidget constraintWidget4 = null;
            constraintWidgetArr[i2] = null;
            constraintWidget2.f2334Ca[i2] = null;
            if (constraintWidget2.m40744z() != 8) {
                this.f2299l++;
                if (constraintWidget2.m40795b(this.f2303p) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f2300m += constraintWidget2.m40785c(this.f2303p);
                }
                this.f2300m += constraintWidget2.f2347M[i].m40835a();
                int i3 = i + 1;
                this.f2300m += constraintWidget2.f2347M[i3].m40835a();
                this.f2301n += constraintWidget2.f2347M[i].m40835a();
                this.f2301n += constraintWidget2.f2347M[i3].m40835a();
                if (this.f2289b == null) {
                    this.f2289b = constraintWidget2;
                }
                this.f2291d = constraintWidget2;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget2.f2350P;
                int i4 = this.f2303p;
                if (dimensionBehaviourArr[i4] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    int[] iArr = constraintWidget2.f2388o;
                    if (iArr[i4] == 0 || iArr[i4] == 3 || iArr[i4] == 2) {
                        this.f2297j++;
                        float[] fArr = constraintWidget2.f2332Ba;
                        int i5 = this.f2303p;
                        float f = fArr[i5];
                        if (f > 0.0f) {
                            this.f2298k += fArr[i5];
                        }
                        if (m40837a(constraintWidget2, this.f2303p)) {
                            if (f < 0.0f) {
                                this.f2305r = true;
                            } else {
                                this.f2306s = true;
                            }
                            if (this.f2295h == null) {
                                this.f2295h = new ArrayList<>();
                            }
                            this.f2295h.add(constraintWidget2);
                        }
                        if (this.f2293f == null) {
                            this.f2293f = constraintWidget2;
                        }
                        ConstraintWidget constraintWidget5 = this.f2294g;
                        if (constraintWidget5 != null) {
                            constraintWidget5.f2334Ca[this.f2303p] = constraintWidget2;
                        }
                        this.f2294g = constraintWidget2;
                    }
                    if (this.f2303p == 0) {
                        if (constraintWidget2.f2384m != 0) {
                            this.f2302o = false;
                        } else if (!(constraintWidget2.f2390p == 0 && constraintWidget2.f2392q == 0)) {
                            this.f2302o = false;
                        }
                    } else if (constraintWidget2.f2386n != 0) {
                        this.f2302o = false;
                    } else if (!(constraintWidget2.f2396s == 0 && constraintWidget2.f2398t == 0)) {
                        this.f2302o = false;
                    }
                    if (constraintWidget2.f2354T != 0.0f) {
                        this.f2302o = false;
                        this.f2308u = true;
                    }
                }
            }
            if (constraintWidget3 != constraintWidget2) {
                constraintWidget3.f2336Da[this.f2303p] = constraintWidget2;
            }
            ConstraintAnchor constraintAnchor = constraintWidget2.f2347M[i + 1].f2313d;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor.f2311b;
                ConstraintAnchor[] constraintAnchorArr = constraintWidget6.f2347M;
                if (constraintAnchorArr[i].f2313d != null && constraintAnchorArr[i].f2313d.f2311b == constraintWidget2) {
                    constraintWidget4 = constraintWidget6;
                }
            }
            if (constraintWidget4 == null) {
                constraintWidget4 = constraintWidget2;
                z2 = true;
            }
            constraintWidget3 = constraintWidget2;
            constraintWidget2 = constraintWidget4;
        }
        ConstraintWidget constraintWidget7 = this.f2289b;
        if (constraintWidget7 != null) {
            this.f2300m -= constraintWidget7.f2347M[i].m40835a();
        }
        ConstraintWidget constraintWidget8 = this.f2291d;
        if (constraintWidget8 != null) {
            this.f2300m -= constraintWidget8.f2347M[i + 1].m40835a();
        }
        this.f2290c = constraintWidget2;
        if (this.f2303p != 0 || !this.f2304q) {
            this.f2292e = this.f2288a;
        } else {
            this.f2292e = this.f2290c;
        }
        if (!this.f2306s || !this.f2305r) {
            z = false;
        }
        this.f2307t = z;
    }

    /* renamed from: a */
    public void m40838a() {
        if (!this.f2309v) {
            m40836b();
        }
        this.f2309v = true;
    }
}
