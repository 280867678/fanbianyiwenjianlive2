package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.solver.widgets.a.p */
/* loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {

    /* renamed from: c */
    public int f3204c;

    /* renamed from: d */
    ConstraintWidget f3205d;

    /* renamed from: e */
    RunGroup f3206e;

    /* renamed from: f */
    protected ConstraintWidget.DimensionBehaviour f3207f;

    /* renamed from: g */
    DimensionDependency f3208g = new DimensionDependency(this);

    /* renamed from: h */
    public int f3209h = 0;

    /* renamed from: i */
    boolean f3210i = false;

    /* renamed from: j */
    public DependencyNode f3211j = new DependencyNode(this);

    /* renamed from: k */
    public DependencyNode f3212k = new DependencyNode(this);

    /* renamed from: l */
    protected EnumC0404a f3213l = EnumC0404a.NONE;

    /* compiled from: WidgetRun.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.a.p$a */
    /* loaded from: classes.dex */
    enum EnumC0404a {
        NONE,
        START,
        END,
        CENTER
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    public void mo40932a(Dependency dVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract boolean mo40937a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m40926b(Dependency dVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract void mo40925c();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m40924c(Dependency dVar) {
    }

    /* renamed from: d */
    abstract void mo40923d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract void mo40922e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract void mo40921f();

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f3205d = constraintWidget;
    }

    /* renamed from: g */
    public boolean m40920g() {
        return this.f3208g.f3154j;
    }

    /* renamed from: h */
    public boolean m40919h() {
        int size = this.f3211j.f3156l.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f3211j.f3156l.get(i2).f3148d != this) {
                i++;
            }
        }
        int size2 = this.f3212k.f3156l.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (this.f3212k.f3156l.get(i3).f3148d != this) {
                i++;
            }
        }
        return i >= 2;
    }

    /* renamed from: a */
    public long m40936a(int i) {
        if (!this.f3208g.f3154j) {
            return 0L;
        }
        long j = this.f3208g.f3151g;
        if (m40919h()) {
            return j + (this.f3211j.f3150f - this.f3212k.f3150f);
        }
        if (i == 0) {
            return j + this.f3211j.f3150f;
        }
        return j - this.f3212k.f3150f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final DependencyNode m40934a(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f2969c == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor.f2969c.f2967a;
        switch (constraintAnchor.f2969c.f2968b) {
            case LEFT:
                return constraintWidget.f3092l.f3211j;
            case RIGHT:
                return constraintWidget.f3092l.f3212k;
            case TOP:
                return constraintWidget.f3093m.f3211j;
            case BASELINE:
                return constraintWidget.f3093m.f3185a;
            case BOTTOM:
                return constraintWidget.f3093m.f3212k;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40931a(Dependency dVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        float f;
        DependencyNode a = m40934a(constraintAnchor);
        DependencyNode a2 = m40934a(constraintAnchor2);
        if (a.f3154j && a2.f3154j) {
            int j = a.f3151g + constraintAnchor.m41157j();
            int j2 = a2.f3151g - constraintAnchor2.m41157j();
            int i2 = j2 - j;
            if (!this.f3208g.f3154j && this.f3207f == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m40927b(i, i2);
            }
            if (this.f3208g.f3154j) {
                if (this.f3208g.f3151g == i2) {
                    this.f3211j.mo40979a(j);
                    this.f3212k.mo40979a(j2);
                    return;
                }
                if (i == 0) {
                    f = this.f3205d.m41128W();
                } else {
                    f = this.f3205d.m41127X();
                }
                if (a == a2) {
                    j = a.f3151g;
                    j2 = a2.f3151g;
                    f = 0.5f;
                }
                this.f3211j.mo40979a((int) (j + 0.5f + (((j2 - j) - this.f3208g.f3151g) * f)));
                this.f3212k.mo40979a(this.f3211j.f3151g + this.f3208g.f3151g);
            }
        }
    }

    /* renamed from: b */
    private void m40927b(int i, int i2) {
        int i3;
        switch (this.f3204c) {
            case 0:
                this.f3208g.mo40979a(m40935a(i2, i));
                return;
            case 1:
                this.f3208g.mo40979a(Math.min(m40935a(this.f3208g.f3166m, i), i2));
                return;
            case 2:
                ConstraintWidget A = this.f3205d.m41150A();
                if (A != null) {
                    WidgetRun pVar = i == 0 ? A.f3092l : A.f3093m;
                    if (pVar.f3208g.f3154j) {
                        this.f3208g.mo40979a(m40935a((int) ((pVar.f3208g.f3151g * (i == 0 ? this.f3205d.f3013L : this.f3205d.f3016O)) + 0.5f), i));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (this.f3205d.f3092l.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3092l.f3204c != 3 || this.f3205d.f3093m.f3207f != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3205d.f3093m.f3204c != 3) {
                    WidgetRun pVar2 = i == 0 ? this.f3205d.f3093m : this.f3205d.f3092l;
                    if (pVar2.f3208g.f3154j) {
                        float ac = this.f3205d.m41097ac();
                        if (i == 1) {
                            i3 = (int) ((pVar2.f3208g.f3151g / ac) + 0.5f);
                        } else {
                            i3 = (int) ((ac * pVar2.f3208g.f3151g) + 0.5f);
                        }
                        this.f3208g.mo40979a(i3);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m40935a(int i, int i2) {
        if (i2 == 0) {
            int i3 = this.f3205d.f3012K;
            int max = Math.max(this.f3205d.f3011J, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            return max != i ? max : i;
        }
        int i4 = this.f3205d.f3015N;
        int min = i4 > 0 ? Math.min(i4, i) : Math.max(this.f3205d.f3014M, i);
        return min != i ? min : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final DependencyNode m40933a(ConstraintAnchor constraintAnchor, int i) {
        if (constraintAnchor.f2969c == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor.f2969c.f2967a;
        WidgetRun pVar = i == 0 ? constraintWidget.f3092l : constraintWidget.f3093m;
        int i2 = C04031.f3214a[constraintAnchor.f2969c.f2968b.ordinal()];
        if (i2 != 5) {
            switch (i2) {
                case 1:
                case 3:
                    return pVar.f3211j;
                case 2:
                    break;
                default:
                    return null;
            }
        }
        return pVar.f3212k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m40930a(DependencyNode fVar, DependencyNode fVar2, int i) {
        fVar.f3156l.add(fVar2);
        fVar.f3150f = i;
        fVar2.f3155k.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m40929a(DependencyNode fVar, DependencyNode fVar2, int i, DimensionDependency gVar) {
        fVar.f3156l.add(fVar2);
        fVar.f3156l.add(this.f3208g);
        fVar.f3152h = i;
        fVar.f3153i = gVar;
        fVar2.f3155k.add(fVar);
        gVar.f3155k.add(fVar);
    }

    /* renamed from: b */
    public long mo40928b() {
        if (this.f3208g.f3154j) {
            return this.f3208g.f3151g;
        }
        return 0L;
    }

    /* renamed from: i */
    public boolean m40918i() {
        return this.f3210i;
    }
}
