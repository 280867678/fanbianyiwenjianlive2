package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.p018a.DependencyNode;
import androidx.constraintlayout.solver.widgets.p018a.WidgetRun;

/* renamed from: androidx.constraintlayout.solver.widgets.a.n */
/* loaded from: classes.dex */
public class VerticalWidgetRun extends WidgetRun {

    /* renamed from: a */
    public DependencyNode f3185a = new DependencyNode(this);

    /* renamed from: b */
    DimensionDependency f3186b = null;

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3211j.f3149e = DependencyNode.EnumC0398a.TOP;
        this.f3212k.f3149e = DependencyNode.EnumC0398a.BOTTOM;
        this.f3185a.f3149e = DependencyNode.EnumC0398a.BASELINE;
        this.f3209h = 1;
    }

    public String toString() {
        return "VerticalRun " + this.f3205d.m41145F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: c */
    public void mo40925c() {
        this.f3206e = null;
        this.f3211j.m40981b();
        this.f3212k.m40981b();
        this.f3185a.m40981b();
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
        this.f3185a.m40981b();
        this.f3185a.f3154j = false;
        this.f3208g.f3154j = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: a */
    boolean mo40937a() {
        return this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3009H == 0;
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
                m40931a(dVar, this.f3205d.f3022U, this.f3205d.f3024W, 1);
                return;
        }
        if (this.f3208g.f3147c && !this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            switch (this.f3205d.f3009H) {
                case 2:
                    ConstraintWidget A = this.f3205d.m41150A();
                    if (A != null && A.f3093m.f3208g.f3154j) {
                        this.f3208g.mo40979a((int) ((A.f3093m.f3208g.f3151g * this.f3205d.f3016O) + 0.5f));
                        break;
                    }
                    break;
                case 3:
                    if (this.f3205d.f3092l.f3208g.f3154j) {
                        switch (this.f3205d.m41096ad()) {
                            case -1:
                                i = (int) ((this.f3205d.f3092l.f3208g.f3151g / this.f3205d.m41097ac()) + 0.5f);
                                break;
                            case 0:
                                i = (int) ((this.f3205d.f3092l.f3208g.f3151g * this.f3205d.m41097ac()) + 0.5f);
                                break;
                            case 1:
                                i = (int) ((this.f3205d.f3092l.f3208g.f3151g / this.f3205d.m41097ac()) + 0.5f);
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        this.f3208g.mo40979a(i);
                        break;
                    }
                    break;
            }
        }
        if (this.f3211j.f3147c && this.f3212k.f3147c) {
            if (this.f3211j.f3154j && this.f3212k.f3154j && this.f3208g.f3154j) {
                return;
            }
            if (this.f3208g.f3154j || this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3008G != 0 || this.f3205d.m41086an()) {
                if (!this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3204c == 1 && this.f3211j.f3156l.size() > 0 && this.f3212k.f3156l.size() > 0) {
                    int i2 = (this.f3212k.f3156l.get(0).f3151g + this.f3212k.f3150f) - (this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f);
                    if (i2 < this.f3208g.f3166m) {
                        this.f3208g.mo40979a(i2);
                    } else {
                        this.f3208g.mo40979a(this.f3208g.f3166m);
                    }
                }
                if (this.f3208g.f3154j && this.f3211j.f3156l.size() > 0 && this.f3212k.f3156l.size() > 0) {
                    DependencyNode fVar = this.f3211j.f3156l.get(0);
                    DependencyNode fVar2 = this.f3212k.f3156l.get(0);
                    int i3 = fVar.f3151g + this.f3211j.f3150f;
                    int i4 = fVar2.f3151g + this.f3212k.f3150f;
                    float X = this.f3205d.m41127X();
                    if (fVar == fVar2) {
                        i3 = fVar.f3151g;
                        i4 = fVar2.f3151g;
                        X = 0.5f;
                    }
                    this.f3211j.mo40979a((int) (i3 + 0.5f + (((i4 - i3) - this.f3208g.f3151g) * X)));
                    this.f3212k.mo40979a(this.f3211j.f3151g + this.f3208g.f3151g);
                    return;
                }
                return;
            }
            int i5 = this.f3211j.f3156l.get(0).f3151g + this.f3211j.f3150f;
            int i6 = this.f3212k.f3156l.get(0).f3151g + this.f3212k.f3150f;
            this.f3211j.mo40979a(i5);
            this.f3212k.mo40979a(i6);
            this.f3208g.mo40979a(i6 - i5);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: f */
    void mo40921f() {
        ConstraintWidget A;
        ConstraintWidget A2;
        if (this.f3205d.f3088h) {
            this.f3208g.mo40979a(this.f3205d.m41139L());
        }
        if (!this.f3208g.f3154j) {
            this.f3207f = this.f3205d.m41089ak();
            if (this.f3205d.m41126Y()) {
                this.f3186b = new BaselineDimensionDependency(this);
            }
            if (this.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (A2 = this.f3205d.m41150A()) != null && A2.m41089ak() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int L = (A2.m41139L() - this.f3205d.f3022U.m41157j()) - this.f3205d.f3024W.m41157j();
                    m40930a(this.f3211j, A2.f3093m.f3211j, this.f3205d.f3022U.m41157j());
                    m40930a(this.f3212k, A2.f3093m.f3212k, -this.f3205d.f3024W.m41157j());
                    this.f3208g.mo40979a(L);
                    return;
                } else if (this.f3207f == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3208g.mo40979a(this.f3205d.m41139L());
                }
            }
        } else if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (A = this.f3205d.m41150A()) != null && A.m41089ak() == ConstraintWidget.DimensionBehaviour.FIXED) {
            m40930a(this.f3211j, A.f3093m.f3211j, this.f3205d.f3022U.m41157j());
            m40930a(this.f3212k, A.f3093m.f3212k, -this.f3205d.f3024W.m41157j());
            return;
        }
        if (!this.f3208g.f3154j || !this.f3205d.f3088h) {
            if (!this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                switch (this.f3205d.f3009H) {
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
                        if (!this.f3205d.m41086an() && this.f3205d.f3008G != 3) {
                            DimensionDependency gVar2 = this.f3205d.f3092l.f3208g;
                            this.f3208g.f3156l.add(gVar2);
                            gVar2.f3155k.add(this.f3208g);
                            this.f3208g.f3146b = true;
                            this.f3208g.f3155k.add(this.f3211j);
                            this.f3208g.f3155k.add(this.f3212k);
                            break;
                        }
                        break;
                }
            } else {
                this.f3208g.m40980b(this);
            }
            if (this.f3205d.f3055ag[2].f2969c != null && this.f3205d.f3055ag[3].f2969c != null) {
                if (this.f3205d.m41086an()) {
                    this.f3211j.f3150f = this.f3205d.f3055ag[2].m41157j();
                    this.f3212k.f3150f = -this.f3205d.f3055ag[3].m41157j();
                } else {
                    DependencyNode a = m40934a(this.f3205d.f3055ag[2]);
                    DependencyNode a2 = m40934a(this.f3205d.f3055ag[3]);
                    a.m40980b(this);
                    a2.m40980b(this);
                    this.f3213l = WidgetRun.EnumC0404a.CENTER;
                }
                if (this.f3205d.m41126Y()) {
                    m40929a(this.f3185a, this.f3211j, 1, this.f3186b);
                }
            } else if (this.f3205d.f3055ag[2].f2969c != null) {
                DependencyNode a3 = m40934a(this.f3205d.f3055ag[2]);
                if (a3 != null) {
                    m40930a(this.f3211j, a3, this.f3205d.f3055ag[2].m41157j());
                    m40929a(this.f3212k, this.f3211j, 1, this.f3208g);
                    if (this.f3205d.m41126Y()) {
                        m40929a(this.f3185a, this.f3211j, 1, this.f3186b);
                    }
                    if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3205d.m41097ac() > 0.0f && this.f3205d.f3092l.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        this.f3205d.f3092l.f3208g.f3155k.add(this.f3208g);
                        this.f3208g.f3156l.add(this.f3205d.f3092l.f3208g);
                        this.f3208g.f3145a = this;
                    }
                }
            } else if (this.f3205d.f3055ag[3].f2969c != null) {
                DependencyNode a4 = m40934a(this.f3205d.f3055ag[3]);
                if (a4 != null) {
                    m40930a(this.f3212k, a4, -this.f3205d.f3055ag[3].m41157j());
                    m40929a(this.f3211j, this.f3212k, -1, this.f3208g);
                    if (this.f3205d.m41126Y()) {
                        m40929a(this.f3185a, this.f3211j, 1, this.f3186b);
                    }
                }
            } else if (this.f3205d.f3055ag[4].f2969c != null) {
                DependencyNode a5 = m40934a(this.f3205d.f3055ag[4]);
                if (a5 != null) {
                    m40930a(this.f3185a, a5, 0);
                    m40929a(this.f3211j, this.f3185a, -1, this.f3186b);
                    m40929a(this.f3212k, this.f3211j, 1, this.f3208g);
                }
            } else if (!(this.f3205d instanceof Helper) && this.f3205d.m41150A() != null) {
                m40930a(this.f3211j, this.f3205d.m41150A().f3093m.f3211j, this.f3205d.m41143H());
                m40929a(this.f3212k, this.f3211j, 1, this.f3208g);
                if (this.f3205d.m41126Y()) {
                    m40929a(this.f3185a, this.f3211j, 1, this.f3186b);
                }
                if (this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3205d.m41097ac() > 0.0f && this.f3205d.f3092l.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3205d.f3092l.f3208g.f3155k.add(this.f3208g);
                    this.f3208g.f3156l.add(this.f3205d.f3092l.f3208g);
                    this.f3208g.f3145a = this;
                }
            }
            if (this.f3208g.f3156l.size() == 0) {
                this.f3208g.f3147c = true;
            }
        } else if (this.f3205d.f3055ag[2].f2969c != null && this.f3205d.f3055ag[3].f2969c != null) {
            if (this.f3205d.m41086an()) {
                this.f3211j.f3150f = this.f3205d.f3055ag[2].m41157j();
                this.f3212k.f3150f = -this.f3205d.f3055ag[3].m41157j();
            } else {
                DependencyNode a6 = m40934a(this.f3205d.f3055ag[2]);
                if (a6 != null) {
                    m40930a(this.f3211j, a6, this.f3205d.f3055ag[2].m41157j());
                }
                DependencyNode a7 = m40934a(this.f3205d.f3055ag[3]);
                if (a7 != null) {
                    m40930a(this.f3212k, a7, -this.f3205d.f3055ag[3].m41157j());
                }
                this.f3211j.f3146b = true;
                this.f3212k.f3146b = true;
            }
            if (this.f3205d.m41126Y()) {
                m40930a(this.f3185a, this.f3211j, this.f3205d.m41125Z());
            }
        } else if (this.f3205d.f3055ag[2].f2969c != null) {
            DependencyNode a8 = m40934a(this.f3205d.f3055ag[2]);
            if (a8 != null) {
                m40930a(this.f3211j, a8, this.f3205d.f3055ag[2].m41157j());
                m40930a(this.f3212k, this.f3211j, this.f3208g.f3151g);
                if (this.f3205d.m41126Y()) {
                    m40930a(this.f3185a, this.f3211j, this.f3205d.m41125Z());
                }
            }
        } else if (this.f3205d.f3055ag[3].f2969c != null) {
            DependencyNode a9 = m40934a(this.f3205d.f3055ag[3]);
            if (a9 != null) {
                m40930a(this.f3212k, a9, -this.f3205d.f3055ag[3].m41157j());
                m40930a(this.f3211j, this.f3212k, -this.f3208g.f3151g);
            }
            if (this.f3205d.m41126Y()) {
                m40930a(this.f3185a, this.f3211j, this.f3205d.m41125Z());
            }
        } else if (this.f3205d.f3055ag[4].f2969c != null) {
            DependencyNode a10 = m40934a(this.f3205d.f3055ag[4]);
            if (a10 != null) {
                m40930a(this.f3185a, a10, 0);
                m40930a(this.f3211j, this.f3185a, -this.f3205d.m41125Z());
                m40930a(this.f3212k, this.f3211j, this.f3208g.f3151g);
            }
        } else if (!(this.f3205d instanceof Helper) && this.f3205d.m41150A() != null && this.f3205d.mo40804a(ConstraintAnchor.Type.CENTER).f2969c == null) {
            m40930a(this.f3211j, this.f3205d.m41150A().f3093m.f3211j, this.f3205d.m41143H());
            m40930a(this.f3212k, this.f3211j, this.f3208g.f3151g);
            if (this.f3205d.m41126Y()) {
                m40930a(this.f3185a, this.f3211j, this.f3205d.m41125Z());
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: e */
    public void mo40922e() {
        if (this.f3211j.f3154j) {
            this.f3205d.m41043o(this.f3211j.f3151g);
        }
    }
}
