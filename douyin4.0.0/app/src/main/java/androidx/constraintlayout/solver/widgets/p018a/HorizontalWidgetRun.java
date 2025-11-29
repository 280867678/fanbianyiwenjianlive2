package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.p018a.DependencyNode;
import androidx.constraintlayout.solver.widgets.p018a.WidgetRun;

/* renamed from: androidx.constraintlayout.solver.widgets.a.l */
/* loaded from: classes.dex */
public class HorizontalWidgetRun extends WidgetRun {

    /* renamed from: a */
    private static int[] f3172a = new int[2];

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3211j.f3149e = DependencyNode.EnumC0398a.LEFT;
        this.f3212k.f3149e = DependencyNode.EnumC0398a.RIGHT;
        this.f3209h = 0;
    }

    public String toString() {
        return "HorizontalRun " + this.f3205d.m41145F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: c */
    public void mo40925c() {
        this.f3206e = null;
        this.f3211j.m40981b();
        this.f3212k.m40981b();
        this.f3208g.m40981b();
        this.f3210i = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: d */
    public void mo40923d() {
        this.f3210i = false;
        this.f3211j.m40981b();
        this.f3211j.f3154j = false;
        this.f3212k.m40981b();
        this.f3212k.f3154j = false;
        this.f3208g.f3154j = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: a */
    boolean mo40937a() {
        return this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3008G == 0;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: f */
    void mo40921f() {
        ConstraintWidget A;
        ConstraintWidget A2;
        if (this.f3205d.f3088h) {
            this.f3208g.mo40979a(this.f3205d.m41142I());
        }
        if (!this.f3208g.f3154j) {
            this.f3207f = this.f3205d.m41090aj();
            if (this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((A2 = this.f3205d.m41150A()) != null && A2.m41090aj() == ConstraintWidget.DimensionBehaviour.FIXED) || A2.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
                    int I = (A2.m41142I() - this.f3205d.f3021T.m41157j()) - this.f3205d.f3023V.m41157j();
                    m40930a(this.f3211j, A2.f3092l.f3211j, this.f3205d.f3021T.m41157j());
                    m40930a(this.f3212k, A2.f3092l.f3212k, -this.f3205d.f3023V.m41157j());
                    this.f3208g.mo40979a(I);
                    return;
                } else if (this.f3207f == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3208g.mo40979a(this.f3205d.m41142I());
                }
            }
        } else if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((A = this.f3205d.m41150A()) != null && A.m41090aj() == ConstraintWidget.DimensionBehaviour.FIXED) || A.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
            m40930a(this.f3211j, A.f3092l.f3211j, this.f3205d.f3021T.m41157j());
            m40930a(this.f3212k, A.f3092l.f3212k, -this.f3205d.f3023V.m41157j());
            return;
        }
        if (!this.f3208g.f3154j || !this.f3205d.f3088h) {
            if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                switch (this.f3205d.f3008G) {
                    case 2:
                        ConstraintWidget A3 = this.f3205d.m41150A();
                        if (A3 != null) {
                            DimensionDependency gVar = A3.f3093m.f3208g;
                            this.f3208g.f3156l.add(gVar);
                            gVar.f3155k.add(this.f3208g);
                            this.f3208g.f3146b = true;
                            this.f3208g.f3155k.add(this.f3211j);
                            this.f3208g.f3155k.add(this.f3212k);
                            break;
                        }
                        break;
                    case 3:
                        if (this.f3205d.f3009H != 3) {
                            DimensionDependency gVar2 = this.f3205d.f3093m.f3208g;
                            this.f3208g.f3156l.add(gVar2);
                            gVar2.f3155k.add(this.f3208g);
                            this.f3205d.f3093m.f3211j.f3155k.add(this.f3208g);
                            this.f3205d.f3093m.f3212k.f3155k.add(this.f3208g);
                            this.f3208g.f3146b = true;
                            this.f3208g.f3155k.add(this.f3211j);
                            this.f3208g.f3155k.add(this.f3212k);
                            this.f3211j.f3156l.add(this.f3208g);
                            this.f3212k.f3156l.add(this.f3208g);
                            break;
                        } else {
                            this.f3211j.f3145a = this;
                            this.f3212k.f3145a = this;
                            this.f3205d.f3093m.f3211j.f3145a = this;
                            this.f3205d.f3093m.f3212k.f3145a = this;
                            this.f3208g.f3145a = this;
                            if (!this.f3205d.m41086an()) {
                                if (!this.f3205d.m41088al()) {
                                    this.f3205d.f3093m.f3208g.f3156l.add(this.f3208g);
                                    break;
                                } else {
                                    this.f3205d.f3093m.f3208g.f3156l.add(this.f3208g);
                                    this.f3208g.f3155k.add(this.f3205d.f3093m.f3208g);
                                    break;
                                }
                            } else {
                                this.f3208g.f3156l.add(this.f3205d.f3093m.f3208g);
                                this.f3205d.f3093m.f3208g.f3155k.add(this.f3208g);
                                this.f3205d.f3093m.f3208g.f3145a = this;
                                this.f3208g.f3156l.add(this.f3205d.f3093m.f3211j);
                                this.f3208g.f3156l.add(this.f3205d.f3093m.f3212k);
                                this.f3205d.f3093m.f3211j.f3155k.add(this.f3208g);
                                this.f3205d.f3093m.f3212k.f3155k.add(this.f3208g);
                                break;
                            }
                        }
                }
            }
            if (this.f3205d.f3055ag[0].f2969c == null || this.f3205d.f3055ag[1].f2969c == null) {
                if (this.f3205d.f3055ag[0].f2969c != null) {
                    DependencyNode a = m40934a(this.f3205d.f3055ag[0]);
                    if (a != null) {
                        m40930a(this.f3211j, a, this.f3205d.f3055ag[0].m41157j());
                        m40929a(this.f3212k, this.f3211j, 1, this.f3208g);
                    }
                } else if (this.f3205d.f3055ag[1].f2969c != null) {
                    DependencyNode a2 = m40934a(this.f3205d.f3055ag[1]);
                    if (a2 != null) {
                        m40930a(this.f3212k, a2, -this.f3205d.f3055ag[1].m41157j());
                        m40929a(this.f3211j, this.f3212k, -1, this.f3208g);
                    }
                } else if (!(this.f3205d instanceof Helper) && this.f3205d.m41150A() != null) {
                    m40930a(this.f3211j, this.f3205d.m41150A().f3092l.f3211j, this.f3205d.m41144G());
                    m40929a(this.f3212k, this.f3211j, 1, this.f3208g);
                }
            } else if (this.f3205d.m41088al()) {
                this.f3211j.f3150f = this.f3205d.f3055ag[0].m41157j();
                this.f3212k.f3150f = -this.f3205d.f3055ag[1].m41157j();
            } else {
                DependencyNode a3 = m40934a(this.f3205d.f3055ag[0]);
                DependencyNode a4 = m40934a(this.f3205d.f3055ag[1]);
                a3.m40980b(this);
                a4.m40980b(this);
                this.f3213l = WidgetRun.EnumC0404a.CENTER;
            }
        } else if (this.f3205d.f3055ag[0].f2969c == null || this.f3205d.f3055ag[1].f2969c == null) {
            if (this.f3205d.f3055ag[0].f2969c != null) {
                DependencyNode a5 = m40934a(this.f3205d.f3055ag[0]);
                if (a5 != null) {
                    m40930a(this.f3211j, a5, this.f3205d.f3055ag[0].m41157j());
                    m40930a(this.f3212k, this.f3211j, this.f3208g.f3151g);
                }
            } else if (this.f3205d.f3055ag[1].f2969c != null) {
                DependencyNode a6 = m40934a(this.f3205d.f3055ag[1]);
                if (a6 != null) {
                    m40930a(this.f3212k, a6, -this.f3205d.f3055ag[1].m41157j());
                    m40930a(this.f3211j, this.f3212k, -this.f3208g.f3151g);
                }
            } else if (!(this.f3205d instanceof Helper) && this.f3205d.m41150A() != null && this.f3205d.mo40804a(ConstraintAnchor.Type.CENTER).f2969c == null) {
                m40930a(this.f3211j, this.f3205d.m41150A().f3092l.f3211j, this.f3205d.m41144G());
                m40930a(this.f3212k, this.f3211j, this.f3208g.f3151g);
            }
        } else if (this.f3205d.m41088al()) {
            this.f3211j.f3150f = this.f3205d.f3055ag[0].m41157j();
            this.f3212k.f3150f = -this.f3205d.f3055ag[1].m41157j();
        } else {
            DependencyNode a7 = m40934a(this.f3205d.f3055ag[0]);
            if (a7 != null) {
                m40930a(this.f3211j, a7, this.f3205d.f3055ag[0].m41157j());
            }
            DependencyNode a8 = m40934a(this.f3205d.f3055ag[1]);
            if (a8 != null) {
                m40930a(this.f3212k, a8, -this.f3205d.f3055ag[1].m41157j());
            }
            this.f3211j.f3146b = true;
            this.f3212k.f3146b = true;
        }
    }

    /* renamed from: a */
    private void m40962a(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        switch (i5) {
            case -1:
                int i8 = (int) ((i7 * f) + 0.5f);
                int i9 = (int) ((i6 / f) + 0.5f);
                if (i8 <= i6 && i7 <= i7) {
                    iArr[0] = i8;
                    iArr[1] = i7;
                    return;
                } else if (i6 <= i6 && i9 <= i7) {
                    iArr[0] = i6;
                    iArr[1] = i9;
                    return;
                } else {
                    return;
                }
            case 0:
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            case 1:
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            default:
                return;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun, androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    public void mo40932a(Dependency dVar) {
        int i;
        switch (this.f3213l) {
            case START:
                m40926b(dVar);
                break;
            case END:
                m40924c(dVar);
                break;
            case CENTER:
                m40931a(dVar, this.f3205d.f3021T, this.f3205d.f3023V, 0);
                return;
        }
        if (!this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            switch (this.f3205d.f3008G) {
                case 2:
                    ConstraintWidget A = this.f3205d.m41150A();
                    if (A != null && A.f3092l.f3208g.f3154j) {
                        this.f3208g.mo40979a((int) ((A.f3092l.f3208g.f3151g * this.f3205d.f3013L) + 0.5f));
                        break;
                    }
                    break;
                case 3:
                    if (this.f3205d.f3009H != 0 && this.f3205d.f3009H != 3) {
                        switch (this.f3205d.m41096ad()) {
                            case -1:
                                i = (int) ((this.f3205d.f3093m.f3208g.f3151g * this.f3205d.m41097ac()) + 0.5f);
                                break;
                            case 0:
                                i = (int) ((this.f3205d.f3093m.f3208g.f3151g / this.f3205d.m41097ac()) + 0.5f);
                                break;
                            case 1:
                                i = (int) ((this.f3205d.f3093m.f3208g.f3151g * this.f3205d.m41097ac()) + 0.5f);
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        this.f3208g.mo40979a(i);
                        break;
                    } else {
                        DependencyNode fVar = this.f3205d.f3093m.f3211j;
                        DependencyNode fVar2 = this.f3205d.f3093m.f3212k;
                        boolean z = this.f3205d.f3021T.f2969c != null;
                        boolean z2 = this.f3205d.f3022U.f2969c != null;
                        boolean z3 = this.f3205d.f3023V.f2969c != null;
                        boolean z4 = this.f3205d.f3024W.f2969c != null;
                        int ad = this.f3205d.m41096ad();
                        if (!z || !z2 || !z3 || !z4) {
                            if (z && z3) {
                                if (this.f3211j.f3147c && this.f3212k.f3147c) {
                                    float ac = this.f3205d.m41097ac();
                                    int i2 = this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f;
                                    int i3 = this.f3212k.f3156l.get(0).f3151g - this.f3212k.f3150f;
                                    switch (ad) {
                                        case -1:
                                        case 0:
                                            int a = m40935a(i3 - i2, 0);
                                            int i4 = (int) ((a * ac) + 0.5f);
                                            int a2 = m40935a(i4, 1);
                                            if (i4 != a2) {
                                                a = (int) ((a2 / ac) + 0.5f);
                                            }
                                            this.f3208g.mo40979a(a);
                                            this.f3205d.f3093m.f3208g.mo40979a(a2);
                                            break;
                                        case 1:
                                            int a3 = m40935a(i3 - i2, 0);
                                            int i5 = (int) ((a3 / ac) + 0.5f);
                                            int a4 = m40935a(i5, 1);
                                            if (i5 != a4) {
                                                a3 = (int) ((a4 * ac) + 0.5f);
                                            }
                                            this.f3208g.mo40979a(a3);
                                            this.f3205d.f3093m.f3208g.mo40979a(a4);
                                            break;
                                    }
                                } else {
                                    return;
                                }
                            } else if (z2 && z4) {
                                if (fVar.f3147c && fVar2.f3147c) {
                                    float ac2 = this.f3205d.m41097ac();
                                    int i6 = fVar.f3156l.get(0).f3151g + fVar.f3150f;
                                    int i7 = fVar2.f3156l.get(0).f3151g - fVar2.f3150f;
                                    switch (ad) {
                                        case -1:
                                        case 1:
                                            int a5 = m40935a(i7 - i6, 1);
                                            int i8 = (int) ((a5 / ac2) + 0.5f);
                                            int a6 = m40935a(i8, 0);
                                            if (i8 != a6) {
                                                a5 = (int) ((a6 * ac2) + 0.5f);
                                            }
                                            this.f3208g.mo40979a(a6);
                                            this.f3205d.f3093m.f3208g.mo40979a(a5);
                                            break;
                                        case 0:
                                            int a7 = m40935a(i7 - i6, 1);
                                            int i9 = (int) ((a7 * ac2) + 0.5f);
                                            int a8 = m40935a(i9, 0);
                                            if (i9 != a8) {
                                                a7 = (int) ((a8 / ac2) + 0.5f);
                                            }
                                            this.f3208g.mo40979a(a8);
                                            this.f3205d.f3093m.f3208g.mo40979a(a7);
                                            break;
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            float ac3 = this.f3205d.m41097ac();
                            if (!fVar.f3154j || !fVar2.f3154j) {
                                if (this.f3211j.f3154j && this.f3212k.f3154j) {
                                    if (fVar.f3147c && fVar2.f3147c) {
                                        m40962a(f3172a, this.f3211j.f3151g + this.f3211j.f3150f, this.f3212k.f3151g - this.f3212k.f3150f, fVar.f3156l.get(0).f3151g + fVar.f3150f, fVar2.f3156l.get(0).f3151g - fVar2.f3150f, ac3, ad);
                                        this.f3208g.mo40979a(f3172a[0]);
                                        this.f3205d.f3093m.f3208g.mo40979a(f3172a[1]);
                                    } else {
                                        return;
                                    }
                                }
                                if (this.f3211j.f3147c && this.f3212k.f3147c && fVar.f3147c && fVar2.f3147c) {
                                    m40962a(f3172a, this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f, this.f3212k.f3156l.get(0).f3151g - this.f3212k.f3150f, fVar.f3156l.get(0).f3151g + fVar.f3150f, fVar2.f3156l.get(0).f3151g - fVar2.f3150f, ac3, ad);
                                    this.f3208g.mo40979a(f3172a[0]);
                                    this.f3205d.f3093m.f3208g.mo40979a(f3172a[1]);
                                    break;
                                } else {
                                    return;
                                }
                            } else if (this.f3211j.f3147c && this.f3212k.f3147c) {
                                m40962a(f3172a, this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f, this.f3212k.f3156l.get(0).f3151g - this.f3212k.f3150f, fVar.f3151g + fVar.f3150f, fVar2.f3151g - fVar2.f3150f, ac3, ad);
                                this.f3208g.mo40979a(f3172a[0]);
                                this.f3205d.f3093m.f3208g.mo40979a(f3172a[1]);
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    break;
            }
        }
        if (this.f3211j.f3147c && this.f3212k.f3147c) {
            if (this.f3211j.f3154j && this.f3212k.f3154j && this.f3208g.f3154j) {
                return;
            }
            if (this.f3208g.f3154j || this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3008G != 0 || this.f3205d.m41088al()) {
                if (!this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3204c == 1 && this.f3211j.f3156l.size() > 0 && this.f3212k.f3156l.size() > 0) {
                    int min = Math.min((this.f3212k.f3156l.get(0).f3151g + this.f3212k.f3150f) - (this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f), this.f3208g.f3166m);
                    int i10 = this.f3205d.f3012K;
                    int max = Math.max(this.f3205d.f3011J, min);
                    if (i10 > 0) {
                        max = Math.min(i10, max);
                    }
                    this.f3208g.mo40979a(max);
                }
                if (this.f3208g.f3154j) {
                    DependencyNode fVar3 = this.f3211j.f3156l.get(0);
                    DependencyNode fVar4 = this.f3212k.f3156l.get(0);
                    int i11 = fVar3.f3151g + this.f3211j.f3150f;
                    int i12 = fVar4.f3151g + this.f3212k.f3150f;
                    float W = this.f3205d.m41128W();
                    if (fVar3 == fVar4) {
                        i11 = fVar3.f3151g;
                        i12 = fVar4.f3151g;
                        W = 0.5f;
                    }
                    this.f3211j.mo40979a((int) (i11 + 0.5f + (((i12 - i11) - this.f3208g.f3151g) * W)));
                    this.f3212k.mo40979a(this.f3211j.f3151g + this.f3208g.f3151g);
                    return;
                }
                return;
            }
            int i13 = this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f;
            int i14 = this.f3212k.f3156l.get(0).f3151g + this.f3212k.f3150f;
            this.f3211j.mo40979a(i13);
            this.f3212k.mo40979a(i14);
            this.f3208g.mo40979a(i14 - i13);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: e */
    public void mo40922e() {
        if (this.f3211j.f3154j) {
            this.f3205d.m41045n(this.f3211j.f3151g);
        }
    }
}
