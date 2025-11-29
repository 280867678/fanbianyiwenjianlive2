package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.d */
/* loaded from: classes.dex */
public class ChainHead {

    /* renamed from: a */
    protected ConstraintWidget f2154a;

    /* renamed from: b */
    protected ConstraintWidget f2155b;

    /* renamed from: c */
    protected ConstraintWidget f2156c;

    /* renamed from: d */
    protected ConstraintWidget f2157d;

    /* renamed from: e */
    protected ConstraintWidget f2158e;

    /* renamed from: f */
    protected ConstraintWidget f2159f;

    /* renamed from: g */
    protected ConstraintWidget f2160g;

    /* renamed from: h */
    protected ArrayList<ConstraintWidget> f2161h;

    /* renamed from: i */
    protected int f2162i;

    /* renamed from: j */
    protected int f2163j;

    /* renamed from: k */
    protected float f2164k = 0.0f;

    /* renamed from: l */
    protected boolean f2165l;

    /* renamed from: m */
    protected boolean f2166m;

    /* renamed from: n */
    protected boolean f2167n;

    /* renamed from: o */
    private int f2168o;

    /* renamed from: p */
    private boolean f2169p;

    /* renamed from: q */
    private boolean f2170q;

    public ChainHead(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f2169p = false;
        this.f2154a = constraintWidget;
        this.f2168o = i;
        this.f2169p = z;
    }

    /* renamed from: a */
    private static boolean m36863a(ConstraintWidget constraintWidget, int i) {
        return constraintWidget.m37005E() != 8 && constraintWidget.f2110ad[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.f2062A[i] == 0 || constraintWidget.f2062A[i] == 3);
    }

    /* renamed from: j */
    private void m36854j() {
        int i = this.f2168o * 2;
        boolean z = false;
        ConstraintWidget constraintWidget = this.f2154a;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z2 = false;
        while (!z2) {
            this.f2162i++;
            constraintWidget = null;
            constraintWidget.f2097aO[this.f2168o] = null;
            constraintWidget.f2096aN[this.f2168o] = null;
            if (constraintWidget.m37005E() != 8) {
                if (this.f2155b == null) {
                    this.f2155b = constraintWidget;
                }
                this.f2157d = constraintWidget;
                if (constraintWidget.f2110ad[this.f2168o] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (constraintWidget.f2062A[this.f2168o] == 0 || constraintWidget.f2062A[this.f2168o] == 3 || constraintWidget.f2062A[this.f2168o] == 2)) {
                    this.f2163j++;
                    float f = constraintWidget.f2095aM[this.f2168o];
                    if (f > 0.0f) {
                        this.f2164k += constraintWidget.f2095aM[this.f2168o];
                    }
                    if (m36863a(constraintWidget, this.f2168o)) {
                        if (f < 0.0f) {
                            this.f2165l = true;
                        } else {
                            this.f2166m = true;
                        }
                        if (this.f2161h == null) {
                            this.f2161h = new ArrayList<>();
                        }
                        this.f2161h.add(constraintWidget);
                    }
                    if (this.f2159f == null) {
                        this.f2159f = constraintWidget;
                    }
                    ConstraintWidget constraintWidget3 = this.f2160g;
                    if (constraintWidget3 != null) {
                        constraintWidget3.f2096aN[this.f2168o] = constraintWidget;
                    }
                    this.f2160g = constraintWidget;
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.f2097aO[this.f2168o] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.f2082Z[i + 1].f2022f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget4 = constraintAnchor.f2020d;
                if (constraintWidget4.f2082Z[i].f2022f != null && constraintWidget4.f2082Z[i].f2022f.f2020d == constraintWidget) {
                    constraintWidget = constraintWidget4;
                }
            }
            if (constraintWidget == null) {
                constraintWidget = constraintWidget;
                z2 = true;
            }
            constraintWidget2 = constraintWidget;
        }
        this.f2156c = constraintWidget;
        if (this.f2168o != 0 || !this.f2169p) {
            this.f2158e = this.f2154a;
        } else {
            this.f2158e = this.f2156c;
        }
        if (this.f2166m && this.f2165l) {
            z = true;
        }
        this.f2167n = z;
    }

    /* renamed from: a */
    public ConstraintWidget m36864a() {
        return this.f2154a;
    }

    /* renamed from: b */
    public ConstraintWidget m36862b() {
        return this.f2155b;
    }

    /* renamed from: c */
    public ConstraintWidget m36861c() {
        return this.f2156c;
    }

    /* renamed from: d */
    public ConstraintWidget m36860d() {
        return this.f2157d;
    }

    /* renamed from: e */
    public ConstraintWidget m36859e() {
        return this.f2158e;
    }

    /* renamed from: f */
    public ConstraintWidget m36858f() {
        return this.f2159f;
    }

    /* renamed from: g */
    public ConstraintWidget m36857g() {
        return this.f2160g;
    }

    /* renamed from: h */
    public float m36856h() {
        return this.f2164k;
    }

    /* renamed from: i */
    public void m36855i() {
        if (!this.f2170q) {
            m36854j();
        }
        this.f2170q = true;
    }
}
