package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: rb */
    public ConstraintWidget[] f2466rb;

    /* renamed from: Va */
    public int f2443Va = -1;

    /* renamed from: Wa */
    public int f2444Wa = -1;

    /* renamed from: Xa */
    public int f2445Xa = -1;

    /* renamed from: Ya */
    public int f2446Ya = -1;

    /* renamed from: Za */
    public int f2447Za = -1;

    /* renamed from: _a */
    public int f2448_a = -1;

    /* renamed from: ab */
    public float f2449ab = 0.5f;

    /* renamed from: bb */
    public float f2450bb = 0.5f;

    /* renamed from: cb */
    public float f2451cb = 0.5f;

    /* renamed from: db */
    public float f2452db = 0.5f;

    /* renamed from: eb */
    public float f2453eb = 0.5f;

    /* renamed from: fb */
    public float f2454fb = 0.5f;

    /* renamed from: gb */
    public int f2455gb = 0;

    /* renamed from: hb */
    public int f2456hb = 0;

    /* renamed from: ib */
    public int f2457ib = 2;

    /* renamed from: jb */
    public int f2458jb = 2;

    /* renamed from: kb */
    public int f2459kb = 0;

    /* renamed from: lb */
    public int f2460lb = -1;

    /* renamed from: mb */
    public int f2461mb = 0;

    /* renamed from: nb */
    public ArrayList<WidgetsList> f2462nb = new ArrayList<>();

    /* renamed from: ob */
    public ConstraintWidget[] f2463ob = null;

    /* renamed from: pb */
    public ConstraintWidget[] f2464pb = null;

    /* renamed from: qb */
    public int[] f2465qb = null;

    /* renamed from: sb */
    public int f2467sb = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class WidgetsList {

        /* renamed from: a */
        public int f2468a;

        /* renamed from: d */
        public ConstraintAnchor f2471d;

        /* renamed from: e */
        public ConstraintAnchor f2472e;

        /* renamed from: f */
        public ConstraintAnchor f2473f;

        /* renamed from: g */
        public ConstraintAnchor f2474g;

        /* renamed from: h */
        public int f2475h;

        /* renamed from: i */
        public int f2476i;

        /* renamed from: j */
        public int f2477j;

        /* renamed from: k */
        public int f2478k;

        /* renamed from: q */
        public int f2484q;

        /* renamed from: b */
        public ConstraintWidget f2469b = null;

        /* renamed from: c */
        public int f2470c = 0;

        /* renamed from: l */
        public int f2479l = 0;

        /* renamed from: m */
        public int f2480m = 0;

        /* renamed from: n */
        public int f2481n = 0;

        /* renamed from: o */
        public int f2482o = 0;

        /* renamed from: p */
        public int f2483p = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.f2468a = 0;
            this.f2475h = 0;
            this.f2476i = 0;
            this.f2477j = 0;
            this.f2478k = 0;
            this.f2484q = 0;
            this.f2468a = i;
            this.f2471d = constraintAnchor;
            this.f2472e = constraintAnchor2;
            this.f2473f = constraintAnchor3;
            this.f2474g = constraintAnchor4;
            this.f2475h = Flow.this.m40643N();
            this.f2476i = Flow.this.m40641P();
            this.f2477j = Flow.this.m40642O();
            this.f2478k = Flow.this.m40644M();
            this.f2484q = i2;
        }

        /* renamed from: b */
        public void m40667b(int i) {
            this.f2481n = i;
        }

        /* renamed from: c */
        public int m40666c() {
            if (this.f2468a == 0) {
                return this.f2479l - Flow.this.f2455gb;
            }
            return this.f2479l;
        }

        /* renamed from: d */
        public final void m40665d() {
            this.f2479l = 0;
            this.f2480m = 0;
            this.f2469b = null;
            this.f2470c = 0;
            int i = this.f2482o;
            for (int i2 = 0; i2 < i && this.f2481n + i2 < Flow.this.f2467sb; i2++) {
                ConstraintWidget constraintWidget = Flow.this.f2466rb[this.f2481n + i2];
                if (this.f2468a == 0) {
                    int A = constraintWidget.m40821A();
                    int i3 = Flow.this.f2455gb;
                    if (constraintWidget.m40744z() == 8) {
                        i3 = 0;
                    }
                    this.f2479l += A + i3;
                    int a = Flow.this.m40706a(constraintWidget, this.f2484q);
                    if (this.f2469b == null || this.f2470c < a) {
                        this.f2469b = constraintWidget;
                        this.f2470c = a;
                        this.f2480m = a;
                    }
                } else {
                    int b = Flow.this.m40702b(constraintWidget, this.f2484q);
                    int a2 = Flow.this.m40706a(constraintWidget, this.f2484q);
                    int i4 = Flow.this.f2456hb;
                    if (constraintWidget.m40744z() == 8) {
                        i4 = 0;
                    }
                    this.f2480m += a2 + i4;
                    if (this.f2469b == null || this.f2470c < b) {
                        this.f2469b = constraintWidget;
                        this.f2470c = b;
                        this.f2479l = b;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m40672a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.f2468a = i;
            this.f2471d = constraintAnchor;
            this.f2472e = constraintAnchor2;
            this.f2473f = constraintAnchor3;
            this.f2474g = constraintAnchor4;
            this.f2475h = i2;
            this.f2476i = i3;
            this.f2477j = i4;
            this.f2478k = i5;
            this.f2484q = i6;
        }

        /* renamed from: b */
        public int m40668b() {
            if (this.f2468a == 1) {
                return this.f2480m - Flow.this.f2456hb;
            }
            return this.f2480m;
        }

        /* renamed from: a */
        public void m40674a() {
            this.f2470c = 0;
            this.f2469b = null;
            this.f2479l = 0;
            this.f2480m = 0;
            this.f2481n = 0;
            this.f2482o = 0;
            this.f2483p = 0;
        }

        /* renamed from: a */
        public void m40671a(ConstraintWidget constraintWidget) {
            int i = 0;
            if (this.f2468a == 0) {
                int b = Flow.this.m40702b(constraintWidget, this.f2484q);
                if (constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f2483p++;
                    b = 0;
                }
                i = Flow.this.f2455gb;
                if (constraintWidget.m40744z() != 8) {
                }
                this.f2479l += b + i;
                int a = Flow.this.m40706a(constraintWidget, this.f2484q);
                if (this.f2469b == null || this.f2470c < a) {
                    this.f2469b = constraintWidget;
                    this.f2470c = a;
                    this.f2480m = a;
                }
            } else {
                int b2 = Flow.this.m40702b(constraintWidget, this.f2484q);
                int a2 = Flow.this.m40706a(constraintWidget, this.f2484q);
                if (constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f2483p++;
                    a2 = 0;
                }
                i = Flow.this.f2456hb;
                if (constraintWidget.m40744z() != 8) {
                }
                this.f2480m += a2 + i;
                if (this.f2469b == null || this.f2470c < b2) {
                    this.f2469b = constraintWidget;
                    this.f2470c = b2;
                    this.f2479l = b2;
                }
            }
            this.f2482o++;
        }

        /* renamed from: a */
        public void m40669a(boolean z, int i, boolean z2) {
            ConstraintWidget constraintWidget;
            int i2 = this.f2482o;
            for (int i3 = 0; i3 < i2 && this.f2481n + i3 < Flow.this.f2467sb; i3++) {
                ConstraintWidget constraintWidget2 = Flow.this.f2466rb[this.f2481n + i3];
                if (constraintWidget2 != null) {
                    constraintWidget2.m40814I();
                }
            }
            if (!(i2 == 0 || this.f2469b == null)) {
                boolean z3 = z2 && i == 0;
                int i4 = -1;
                int i5 = -1;
                for (int i6 = 0; i6 < i2; i6++) {
                    int i7 = z ? (i2 - 1) - i6 : i6;
                    if (this.f2481n + i7 >= Flow.this.f2467sb) {
                        break;
                    }
                    if (Flow.this.f2466rb[this.f2481n + i7].m40744z() == 0) {
                        if (i4 == -1) {
                            i4 = i6;
                        }
                        i5 = i6;
                    }
                }
                if (this.f2468a == 0) {
                    ConstraintWidget constraintWidget3 = this.f2469b;
                    constraintWidget3.m40759o(Flow.this.f2444Wa);
                    int i8 = this.f2476i;
                    if (i > 0) {
                        i8 += Flow.this.f2456hb;
                    }
                    constraintWidget3.f2339F.m40831a(this.f2472e, i8);
                    if (z2) {
                        constraintWidget3.f2342H.m40831a(this.f2474g, this.f2478k);
                    }
                    if (i > 0) {
                        this.f2472e.f2311b.f2342H.m40831a(constraintWidget3.f2339F, 0);
                    }
                    if (Flow.this.f2458jb == 3 && !constraintWidget3.m40818D()) {
                        for (int i9 = 0; i9 < i2; i9++) {
                            int i10 = z ? (i2 - 1) - i9 : i9;
                            if (this.f2481n + i10 >= Flow.this.f2467sb) {
                                break;
                            }
                            constraintWidget = Flow.this.f2466rb[this.f2481n + i10];
                            if (constraintWidget.m40818D()) {
                                break;
                            }
                        }
                    }
                    constraintWidget = constraintWidget3;
                    ConstraintWidget constraintWidget4 = null;
                    int i11 = 0;
                    while (i11 < i2) {
                        int i12 = z ? (i2 - 1) - i11 : i11;
                        if (this.f2481n + i12 < Flow.this.f2467sb) {
                            ConstraintWidget constraintWidget5 = Flow.this.f2466rb[this.f2481n + i12];
                            if (i11 == 0) {
                                constraintWidget5.m40804a(constraintWidget5.f2337E, this.f2471d, this.f2475h);
                            }
                            if (i12 == 0) {
                                int i13 = Flow.this.f2443Va;
                                float f = Flow.this.f2449ab;
                                if (this.f2481n == 0 && Flow.this.f2445Xa != -1) {
                                    i13 = Flow.this.f2445Xa;
                                    f = Flow.this.f2451cb;
                                } else if (z2 && Flow.this.f2447Za != -1) {
                                    i13 = Flow.this.f2447Za;
                                    f = Flow.this.f2453eb;
                                }
                                constraintWidget5.m40769j(i13);
                                constraintWidget5.m40813a(f);
                            }
                            if (i11 == i2 - 1) {
                                constraintWidget5.m40804a(constraintWidget5.f2341G, this.f2473f, this.f2477j);
                            }
                            if (constraintWidget4 != null) {
                                constraintWidget5.f2337E.m40831a(constraintWidget4.f2341G, Flow.this.f2455gb);
                                if (i11 == i4) {
                                    constraintWidget5.f2337E.m40834a(this.f2475h);
                                }
                                constraintWidget4.f2341G.m40831a(constraintWidget5.f2337E, 0);
                                if (i11 == i5 + 1) {
                                    constraintWidget4.f2341G.m40834a(this.f2477j);
                                }
                            }
                            if (constraintWidget5 != constraintWidget3) {
                                if (Flow.this.f2458jb != 3 || !constraintWidget.m40818D() || constraintWidget5 == constraintWidget || !constraintWidget5.m40818D()) {
                                    int i14 = Flow.this.f2458jb;
                                    if (i14 == 0) {
                                        constraintWidget5.f2339F.m40831a(constraintWidget3.f2339F, 0);
                                    } else if (i14 == 1) {
                                        constraintWidget5.f2342H.m40831a(constraintWidget3.f2342H, 0);
                                    } else if (z3) {
                                        constraintWidget5.f2339F.m40831a(this.f2472e, this.f2476i);
                                        constraintWidget5.f2342H.m40831a(this.f2474g, this.f2478k);
                                    } else {
                                        constraintWidget5.f2339F.m40831a(constraintWidget3.f2339F, 0);
                                        constraintWidget5.f2342H.m40831a(constraintWidget3.f2342H, 0);
                                    }
                                } else {
                                    constraintWidget5.f2343I.m40831a(constraintWidget.f2343I, 0);
                                }
                            }
                            i11++;
                            constraintWidget4 = constraintWidget5;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget constraintWidget6 = this.f2469b;
                constraintWidget6.m40769j(Flow.this.f2443Va);
                int i15 = this.f2475h;
                if (i > 0) {
                    i15 += Flow.this.f2455gb;
                }
                if (z) {
                    constraintWidget6.f2341G.m40831a(this.f2473f, i15);
                    if (z2) {
                        constraintWidget6.f2337E.m40831a(this.f2471d, this.f2477j);
                    }
                    if (i > 0) {
                        this.f2473f.f2311b.f2337E.m40831a(constraintWidget6.f2341G, 0);
                    }
                } else {
                    constraintWidget6.f2337E.m40831a(this.f2471d, i15);
                    if (z2) {
                        constraintWidget6.f2341G.m40831a(this.f2473f, this.f2477j);
                    }
                    if (i > 0) {
                        this.f2471d.f2311b.f2341G.m40831a(constraintWidget6.f2337E, 0);
                    }
                }
                ConstraintWidget constraintWidget7 = null;
                int i16 = 0;
                while (i16 < i2 && this.f2481n + i16 < Flow.this.f2467sb) {
                    ConstraintWidget constraintWidget8 = Flow.this.f2466rb[this.f2481n + i16];
                    if (i16 == 0) {
                        constraintWidget8.m40804a(constraintWidget8.f2339F, this.f2472e, this.f2476i);
                        int i17 = Flow.this.f2444Wa;
                        float f2 = Flow.this.f2450bb;
                        if (this.f2481n == 0 && Flow.this.f2446Ya != -1) {
                            i17 = Flow.this.f2446Ya;
                            f2 = Flow.this.f2452db;
                        } else if (z2 && Flow.this.f2448_a != -1) {
                            i17 = Flow.this.f2448_a;
                            f2 = Flow.this.f2454fb;
                        }
                        constraintWidget8.m40759o(i17);
                        constraintWidget8.m40786c(f2);
                    }
                    if (i16 == i2 - 1) {
                        constraintWidget8.m40804a(constraintWidget8.f2342H, this.f2474g, this.f2478k);
                    }
                    if (constraintWidget7 != null) {
                        constraintWidget8.f2339F.m40831a(constraintWidget7.f2342H, Flow.this.f2456hb);
                        if (i16 == i4) {
                            constraintWidget8.f2339F.m40834a(this.f2476i);
                        }
                        constraintWidget7.f2342H.m40831a(constraintWidget8.f2339F, 0);
                        if (i16 == i5 + 1) {
                            constraintWidget7.f2342H.m40834a(this.f2478k);
                        }
                    }
                    if (constraintWidget8 != constraintWidget6) {
                        if (z) {
                            int i18 = Flow.this.f2457ib;
                            if (i18 == 0) {
                                constraintWidget8.f2341G.m40831a(constraintWidget6.f2341G, 0);
                            } else if (i18 == 1) {
                                constraintWidget8.f2337E.m40831a(constraintWidget6.f2337E, 0);
                            } else if (i18 == 2) {
                                constraintWidget8.f2337E.m40831a(constraintWidget6.f2337E, 0);
                                constraintWidget8.f2341G.m40831a(constraintWidget6.f2341G, 0);
                            }
                        } else {
                            int i19 = Flow.this.f2457ib;
                            if (i19 == 0) {
                                constraintWidget8.f2337E.m40831a(constraintWidget6.f2337E, 0);
                            } else if (i19 == 1) {
                                constraintWidget8.f2341G.m40831a(constraintWidget6.f2341G, 0);
                            } else if (i19 == 2) {
                                if (z3) {
                                    constraintWidget8.f2337E.m40831a(this.f2471d, this.f2475h);
                                    constraintWidget8.f2341G.m40831a(this.f2473f, this.f2477j);
                                } else {
                                    constraintWidget8.f2337E.m40831a(constraintWidget6.f2337E, 0);
                                    constraintWidget8.f2341G.m40831a(constraintWidget6.f2341G, 0);
                                }
                            }
                            i16++;
                            constraintWidget7 = constraintWidget8;
                        }
                    }
                    i16++;
                    constraintWidget7 = constraintWidget8;
                }
            }
        }

        /* renamed from: a */
        public void m40673a(int i) {
            int i2 = this.f2483p;
            if (i2 != 0) {
                int i3 = this.f2482o;
                int i4 = i / i2;
                for (int i5 = 0; i5 < i3 && this.f2481n + i5 < Flow.this.f2467sb; i5++) {
                    ConstraintWidget constraintWidget = Flow.this.f2466rb[this.f2481n + i5];
                    if (this.f2468a == 0) {
                        if (constraintWidget != null && constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f2384m == 0) {
                            Flow.this.m40638a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.m40746x(), constraintWidget.m40768k());
                        }
                    } else if (constraintWidget != null && constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f2386n == 0) {
                        Flow.this.m40638a(constraintWidget, constraintWidget.m40762n(), constraintWidget.m40821A(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                    }
                }
                m40665d();
            }
        }
    }

    /* renamed from: A */
    public void m40719A(int i) {
        this.f2445Xa = i;
    }

    /* renamed from: B */
    public void m40718B(int i) {
        this.f2446Ya = i;
    }

    /* renamed from: C */
    public void m40717C(int i) {
        this.f2457ib = i;
    }

    /* renamed from: D */
    public void m40716D(int i) {
        this.f2455gb = i;
    }

    /* renamed from: E */
    public void m40715E(int i) {
        this.f2443Va = i;
    }

    /* renamed from: F */
    public void m40714F(int i) {
        this.f2447Za = i;
    }

    /* renamed from: G */
    public void m40713G(int i) {
        this.f2448_a = i;
    }

    /* renamed from: H */
    public void m40712H(int i) {
        this.f2460lb = i;
    }

    /* renamed from: I */
    public void m40711I(int i) {
        this.f2461mb = i;
    }

    /* renamed from: J */
    public void m40710J(int i) {
        this.f2458jb = i;
    }

    /* renamed from: K */
    public void m40709K(int i) {
        this.f2456hb = i;
    }

    /* renamed from: L */
    public void m40708L(int i) {
        this.f2444Wa = i;
    }

    /* renamed from: M */
    public void m40707M(int i) {
        this.f2459kb = i;
    }

    /* renamed from: c */
    public final void m40697c(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        WidgetsList widgetsList;
        if (i != 0) {
            if (this.f2462nb.size() == 0) {
                widgetsList = new WidgetsList(i2, this.f2337E, this.f2339F, this.f2341G, this.f2342H, i3);
                this.f2462nb.add(widgetsList);
            } else {
                WidgetsList widgetsList2 = this.f2462nb.get(0);
                widgetsList2.m40674a();
                widgetsList = widgetsList2;
                widgetsList.m40672a(i2, this.f2337E, this.f2339F, this.f2341G, this.f2342H, m40643N(), m40641P(), m40642O(), m40644M(), i3);
            }
            for (int i4 = 0; i4 < i; i4++) {
                widgetsList.m40671a(constraintWidgetArr[i4]);
            }
            iArr[0] = widgetsList.m40666c();
            iArr[1] = widgetsList.m40668b();
        }
    }

    /* renamed from: e */
    public void m40695e(float f) {
        this.f2451cb = f;
    }

    /* renamed from: f */
    public void m40693f(float f) {
        this.f2452db = f;
    }

    /* renamed from: g */
    public void m40690g(float f) {
        this.f2449ab = f;
    }

    /* renamed from: h */
    public void m40688h(float f) {
        this.f2453eb = f;
    }

    /* renamed from: i */
    public void m40686i(float f) {
        this.f2454fb = f;
    }

    /* renamed from: j */
    public void m40684j(float f) {
        this.f2450bb = f;
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40650a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40650a(constraintWidget, hashMap);
        Flow flow = (Flow) constraintWidget;
        this.f2443Va = flow.f2443Va;
        this.f2444Wa = flow.f2444Wa;
        this.f2445Xa = flow.f2445Xa;
        this.f2446Ya = flow.f2446Ya;
        this.f2447Za = flow.f2447Za;
        this.f2448_a = flow.f2448_a;
        this.f2449ab = flow.f2449ab;
        this.f2450bb = flow.f2450bb;
        this.f2451cb = flow.f2451cb;
        this.f2452db = flow.f2452db;
        this.f2453eb = flow.f2453eb;
        this.f2454fb = flow.f2454fb;
        this.f2455gb = flow.f2455gb;
        this.f2456hb = flow.f2456hb;
        this.f2457ib = flow.f2457ib;
        this.f2458jb = flow.f2458jb;
        this.f2459kb = flow.f2459kb;
        this.f2460lb = flow.f2460lb;
        this.f2461mb = flow.f2461mb;
    }

    /* renamed from: b */
    public final int m40702b(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.f2384m;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.f2394r * i);
                if (i3 != constraintWidget.m40821A()) {
                    m40638a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i3, constraintWidget.m40746x(), constraintWidget.m40768k());
                }
                return i3;
            } else if (i2 == 1) {
                return constraintWidget.m40821A();
            } else {
                if (i2 == 3) {
                    return (int) ((constraintWidget.m40768k() * constraintWidget.f2354T) + 0.5f);
                }
            }
        }
        return constraintWidget.m40821A();
    }

    /* renamed from: f */
    public final void m40691f(boolean z) {
        ConstraintWidget constraintWidget;
        if (!(this.f2465qb == null || this.f2464pb == null || this.f2463ob == null)) {
            for (int i = 0; i < this.f2467sb; i++) {
                this.f2466rb[i].m40814I();
            }
            int[] iArr = this.f2465qb;
            int i2 = iArr[0];
            int i3 = iArr[1];
            ConstraintWidget constraintWidget2 = null;
            for (int i4 = 0; i4 < i2; i4++) {
                ConstraintWidget constraintWidget3 = this.f2464pb[z ? (i2 - i4) - 1 : i4];
                if (!(constraintWidget3 == null || constraintWidget3.m40744z() == 8)) {
                    if (i4 == 0) {
                        constraintWidget3.m40804a(constraintWidget3.f2337E, this.f2337E, m40643N());
                        constraintWidget3.m40769j(this.f2443Va);
                        constraintWidget3.m40813a(this.f2449ab);
                    }
                    if (i4 == i2 - 1) {
                        constraintWidget3.m40804a(constraintWidget3.f2341G, this.f2341G, m40642O());
                    }
                    if (i4 > 0) {
                        constraintWidget3.m40804a(constraintWidget3.f2337E, constraintWidget2.f2341G, this.f2455gb);
                        constraintWidget2.m40804a(constraintWidget2.f2341G, constraintWidget3.f2337E, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
            }
            for (int i5 = 0; i5 < i3; i5++) {
                ConstraintWidget constraintWidget4 = this.f2463ob[i5];
                if (!(constraintWidget4 == null || constraintWidget4.m40744z() == 8)) {
                    if (i5 == 0) {
                        constraintWidget4.m40804a(constraintWidget4.f2339F, this.f2339F, m40641P());
                        constraintWidget4.m40759o(this.f2444Wa);
                        constraintWidget4.m40786c(this.f2450bb);
                    }
                    if (i5 == i3 - 1) {
                        constraintWidget4.m40804a(constraintWidget4.f2342H, this.f2342H, m40644M());
                    }
                    if (i5 > 0) {
                        constraintWidget4.m40804a(constraintWidget4.f2339F, constraintWidget2.f2342H, this.f2456hb);
                        constraintWidget2.m40804a(constraintWidget2.f2342H, constraintWidget4.f2339F, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i6 = 0; i6 < i2; i6++) {
                for (int i7 = 0; i7 < i3; i7++) {
                    int i8 = (i7 * i2) + i6;
                    if (this.f2461mb == 1) {
                        i8 = (i6 * i3) + i7;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.f2466rb;
                    if (!(i8 >= constraintWidgetArr.length || (constraintWidget = constraintWidgetArr[i8]) == null || constraintWidget.m40744z() == 8)) {
                        ConstraintWidget constraintWidget5 = this.f2464pb[i6];
                        ConstraintWidget constraintWidget6 = this.f2463ob[i7];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.m40804a(constraintWidget.f2337E, constraintWidget5.f2337E, 0);
                            constraintWidget.m40804a(constraintWidget.f2341G, constraintWidget5.f2341G, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.m40804a(constraintWidget.f2339F, constraintWidget6.f2339F, 0);
                            constraintWidget.m40804a(constraintWidget.f2342H, constraintWidget6.f2342H, 0);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.VirtualLayout
    /* renamed from: b */
    public void mo40636b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        if (this.f2493Ha <= 0 || m40640Q()) {
            int N = m40643N();
            int O = m40642O();
            int P = m40641P();
            int M = m40644M();
            int[] iArr2 = new int[2];
            int i7 = (i2 - N) - O;
            if (this.f2461mb == 1) {
                i7 = (i4 - P) - M;
            }
            int i8 = i7;
            if (this.f2461mb == 0) {
                if (this.f2443Va == -1) {
                    this.f2443Va = 0;
                }
                if (this.f2444Wa == -1) {
                    this.f2444Wa = 0;
                }
            } else {
                if (this.f2443Va == -1) {
                    this.f2443Va = 0;
                }
                if (this.f2444Wa == -1) {
                    this.f2444Wa = 0;
                }
            }
            ConstraintWidget[] constraintWidgetArr = this.f2492Ga;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                i5 = this.f2493Ha;
                if (i9 >= i5) {
                    break;
                }
                if (this.f2492Ga[i9].m40744z() == 8) {
                    i10++;
                }
                i9++;
            }
            if (i10 > 0) {
                constraintWidgetArr = new ConstraintWidget[i5 - i10];
                int i11 = 0;
                for (int i12 = 0; i12 < this.f2493Ha; i12++) {
                    ConstraintWidget constraintWidget = this.f2492Ga[i12];
                    if (constraintWidget.m40744z() != 8) {
                        constraintWidgetArr[i11] = constraintWidget;
                        i11++;
                    }
                }
                i6 = i11;
            } else {
                i6 = i5;
            }
            this.f2466rb = constraintWidgetArr;
            this.f2467sb = i6;
            int i13 = this.f2459kb;
            if (i13 == 0) {
                iArr = iArr2;
                z = true;
                m40697c(constraintWidgetArr, i6, this.f2461mb, i8, iArr2);
            } else if (i13 == 1) {
                iArr = iArr2;
                z = true;
                m40699b(constraintWidgetArr, i6, this.f2461mb, i8, iArr2);
            } else if (i13 != 2) {
                iArr = iArr2;
                z = true;
            } else {
                z = true;
                iArr = iArr2;
                m40703a(constraintWidgetArr, i6, this.f2461mb, i8, iArr2);
            }
            int i14 = iArr[0] + N + O;
            char c = z ? 1 : 0;
            char c2 = z ? 1 : 0;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            int i15 = iArr[c] + P + M;
            if (i == 1073741824) {
                i14 = i2;
            } else if (i == Integer.MIN_VALUE) {
                i14 = Math.min(i14, i2);
            } else if (i != 0) {
                i14 = 0;
            }
            if (i3 == 1073741824) {
                i15 = i4;
            } else if (i3 == Integer.MIN_VALUE) {
                i15 = Math.min(i15, i4);
            } else if (i3 != 0) {
                i15 = 0;
            }
            m40635d(i14, i15);
            m40755q(i14);
            m40771i(i15);
            if (this.f2493Ha <= 0) {
                z = false;
            }
            m40633e(z);
            return;
        }
        m40635d(0, 0);
        m40633e(false);
    }

    /* renamed from: a */
    public final int m40706a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.f2386n;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.f2400u * i);
                if (i3 != constraintWidget.m40768k()) {
                    m40638a(constraintWidget, constraintWidget.m40762n(), constraintWidget.m40821A(), ConstraintWidget.DimensionBehaviour.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return constraintWidget.m40768k();
            } else {
                if (i2 == 3) {
                    return (int) ((constraintWidget.m40821A() * constraintWidget.f2354T) + 0.5f);
                }
            }
        }
        return constraintWidget.m40768k();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x011e -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0120 -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0126 -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0128 -> B:41:0x0065). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m40703a(androidx.constraintlayout.solver.widgets.ConstraintWidget[] r17, int r18, int r19, int r20, int[] r21) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Flow.m40703a(androidx.constraintlayout.solver.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    /* renamed from: b */
    public final void m40699b(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        if (i != 0) {
            this.f2462nb.clear();
            WidgetsList widgetsList = new WidgetsList(i2, this.f2337E, this.f2339F, this.f2341G, this.f2342H, i3);
            this.f2462nb.add(widgetsList);
            if (i2 == 0) {
                WidgetsList widgetsList2 = widgetsList;
                i4 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i8 < i) {
                    ConstraintWidget constraintWidget = constraintWidgetArr[i8];
                    int b = m40702b(constraintWidget, i3);
                    if (constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i4++;
                    }
                    i4 = i4;
                    boolean z = (i7 == i3 || (this.f2455gb + i7) + b > i3) && widgetsList2.f2469b != null;
                    if (!z && i8 > 0 && (i6 = this.f2460lb) > 0 && i8 % i6 == 0) {
                        z = true;
                    }
                    if (z) {
                        WidgetsList widgetsList3 = new WidgetsList(i2, this.f2337E, this.f2339F, this.f2341G, this.f2342H, i3);
                        widgetsList3.m40667b(i8);
                        this.f2462nb.add(widgetsList3);
                        i7 = b;
                        widgetsList2 = widgetsList3;
                    } else {
                        i7 = i8 > 0 ? i7 + this.f2455gb + b : b;
                    }
                    widgetsList2.m40671a(constraintWidget);
                    i8++;
                }
            } else {
                WidgetsList widgetsList4 = widgetsList;
                i4 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i10 < i) {
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i10];
                    int a = m40706a(constraintWidget2, i3);
                    if (constraintWidget2.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i4++;
                    }
                    i4 = i4;
                    boolean z2 = (i9 == i3 || (this.f2456hb + i9) + a > i3) && widgetsList4.f2469b != null;
                    if (!z2 && i10 > 0 && (i5 = this.f2460lb) > 0 && i10 % i5 == 0) {
                        z2 = true;
                    }
                    if (z2) {
                        WidgetsList widgetsList5 = new WidgetsList(i2, this.f2337E, this.f2339F, this.f2341G, this.f2342H, i3);
                        widgetsList5.m40667b(i10);
                        this.f2462nb.add(widgetsList5);
                        i9 = a;
                        widgetsList4 = widgetsList5;
                    } else {
                        i9 = i10 > 0 ? i9 + this.f2456hb + a : a;
                    }
                    widgetsList4.m40671a(constraintWidget2);
                    i10++;
                }
            }
            int size = this.f2462nb.size();
            ConstraintAnchor constraintAnchor = this.f2337E;
            ConstraintAnchor constraintAnchor2 = this.f2339F;
            ConstraintAnchor constraintAnchor3 = this.f2341G;
            ConstraintAnchor constraintAnchor4 = this.f2342H;
            int N = m40643N();
            int P = m40641P();
            int O = m40642O();
            int M = m40644M();
            boolean z3 = m40762n() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m40746x() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (i4 > 0 && z3) {
                for (int i11 = 0; i11 < size; i11++) {
                    WidgetsList widgetsList6 = this.f2462nb.get(i11);
                    if (i2 == 0) {
                        widgetsList6.m40673a(i3 - widgetsList6.m40666c());
                    } else {
                        widgetsList6.m40673a(i3 - widgetsList6.m40668b());
                    }
                }
            }
            ConstraintAnchor constraintAnchor5 = constraintAnchor3;
            int i12 = P;
            int i13 = O;
            int i14 = M;
            ConstraintAnchor constraintAnchor6 = constraintAnchor;
            int i15 = N;
            int i16 = 0;
            ConstraintAnchor constraintAnchor7 = constraintAnchor4;
            ConstraintAnchor constraintAnchor8 = constraintAnchor2;
            int i17 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                WidgetsList widgetsList7 = this.f2462nb.get(i18);
                if (i2 == 0) {
                    if (i18 < size - 1) {
                        constraintAnchor7 = this.f2462nb.get(i18 + 1).f2469b.f2339F;
                        i14 = 0;
                    } else {
                        constraintAnchor7 = this.f2342H;
                        i14 = m40644M();
                    }
                    constraintAnchor8 = widgetsList7.f2469b.f2342H;
                    widgetsList7.m40672a(i2, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i15, i12, i13, i14, i3);
                    i16 = Math.max(i16, widgetsList7.m40666c());
                    i17 += widgetsList7.m40668b();
                    if (i18 > 0) {
                        i17 += this.f2456hb;
                    }
                    i12 = 0;
                } else {
                    if (i18 < size - 1) {
                        constraintAnchor5 = this.f2462nb.get(i18 + 1).f2469b.f2337E;
                        i13 = 0;
                    } else {
                        constraintAnchor5 = this.f2341G;
                        i13 = m40642O();
                    }
                    constraintAnchor6 = widgetsList7.f2469b.f2341G;
                    widgetsList7.m40672a(i2, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i15, i12, i13, i14, i3);
                    i16 += widgetsList7.m40666c();
                    i17 = Math.max(i17, widgetsList7.m40668b());
                    if (i18 > 0) {
                        i16 += this.f2455gb;
                    }
                    i15 = 0;
                }
            }
            iArr[0] = i16;
            iArr[1] = i17;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40660a(LinearSystem linearSystem) {
        super.mo40660a(linearSystem);
        boolean S = m40750t() != null ? ((ConstraintWidgetContainer) m40750t()).m40737S() : false;
        int i = this.f2459kb;
        if (i != 0) {
            if (i == 1) {
                int size = this.f2462nb.size();
                int i2 = 0;
                while (i2 < size) {
                    this.f2462nb.get(i2).m40669a(S, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                m40691f(S);
            }
        } else if (this.f2462nb.size() > 0) {
            this.f2462nb.get(0).m40669a(S, 0, true);
        }
        m40633e(false);
    }
}
