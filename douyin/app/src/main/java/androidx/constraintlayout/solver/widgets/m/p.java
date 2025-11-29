package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* compiled from: WidgetRun.java */
/* loaded from: classes.dex */
public abstract class p implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f546a;

    /* renamed from: b  reason: collision with root package name */
    ConstraintWidget f547b;

    /* renamed from: c  reason: collision with root package name */
    m f548c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f549d;
    g e = new g(this);
    public int f = 0;
    boolean g = false;
    public f h = new f(this);
    public f i = new f(this);
    protected b j = b.NONE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WidgetRun.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f550a = new int[ConstraintAnchor.Type.values().length];

        static {
            try {
                f550a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f550a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f550a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f550a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f550a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: WidgetRun.java */
    /* loaded from: classes.dex */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(ConstraintWidget constraintWidget) {
        this.f547b = constraintWidget;
    }

    private void b(int i, int i2) {
        int i3;
        int i4 = this.f546a;
        if (i4 == 0) {
            this.e.a(a(i2, i));
        } else if (i4 == 1) {
            this.e.a(Math.min(a(this.e.m, i), i2));
        } else if (i4 == 2) {
            ConstraintWidget D = this.f547b.D();
            if (D != null) {
                p pVar = i == 0 ? D.e : D.f;
                if (pVar.e.j) {
                    ConstraintWidget constraintWidget = this.f547b;
                    this.e.a(a((int) ((pVar.e.g * (i == 0 ? constraintWidget.u : constraintWidget.x)) + 0.5f), i));
                }
            }
        } else if (i4 == 3) {
            ConstraintWidget constraintWidget2 = this.f547b;
            l lVar = constraintWidget2.e;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = lVar.f549d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2 && lVar.f546a == 3) {
                n nVar = constraintWidget2.f;
                if (nVar.f549d == dimensionBehaviour2 && nVar.f546a == 3) {
                    return;
                }
            }
            ConstraintWidget constraintWidget3 = this.f547b;
            p pVar2 = i == 0 ? constraintWidget3.f : constraintWidget3.e;
            if (pVar2.e.j) {
                float l = this.f547b.l();
                if (i == 1) {
                    i3 = (int) ((pVar2.e.g / l) + 0.5f);
                } else {
                    i3 = (int) ((l * pVar2.e.g) + 0.5f);
                }
                this.e.a(i3);
            }
        }
    }

    public long a(int i) {
        int i2;
        g gVar = this.e;
        if (!gVar.j) {
            return 0L;
        }
        long j = gVar.g;
        if (e()) {
            i2 = this.h.f - this.i.f;
        } else if (i != 0) {
            return j - this.i.f;
        } else {
            i2 = this.h.f;
        }
        return j + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a();

    @Override // androidx.constraintlayout.solver.widgets.m.d
    public void a(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b();

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void c();

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(d dVar) {
    }

    public long d() {
        g gVar = this.e;
        if (gVar.j) {
            return gVar.g;
        }
        return 0L;
    }

    public boolean e() {
        int size = this.h.l.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.h.l.get(i2).f526d != this) {
                i++;
            }
        }
        int size2 = this.i.l.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (this.i.l.get(i3).f526d != this) {
                i++;
            }
        }
        return i >= 2;
    }

    public boolean f() {
        return this.e.j;
    }

    public boolean g() {
        return this.g;
    }

    abstract void h();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean i();

    /* JADX INFO: Access modifiers changed from: protected */
    public final f a(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f484d;
        int i = a.f550a[constraintAnchor2.e.ordinal()];
        if (i == 1) {
            return constraintWidget.e.h;
        }
        if (i == 2) {
            return constraintWidget.e.i;
        }
        if (i == 3) {
            return constraintWidget.f.h;
        }
        if (i == 4) {
            return constraintWidget.f.k;
        }
        if (i != 5) {
            return null;
        }
        return constraintWidget.f.i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(d dVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        f a2 = a(constraintAnchor);
        f a3 = a(constraintAnchor2);
        if (a2.j && a3.j) {
            int c2 = a2.g + constraintAnchor.c();
            int c3 = a3.g - constraintAnchor2.c();
            int i2 = c3 - c2;
            if (!this.e.j && this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                b(i, i2);
            }
            g gVar = this.e;
            if (gVar.j) {
                if (gVar.g == i2) {
                    this.h.a(c2);
                    this.i.a(c3);
                    return;
                }
                ConstraintWidget constraintWidget = this.f547b;
                float p = i == 0 ? constraintWidget.p() : constraintWidget.J();
                if (a2 == a3) {
                    c2 = a2.g;
                    c3 = a3.g;
                    p = 0.5f;
                }
                this.h.a((int) (c2 + 0.5f + (((c3 - c2) - this.e.g) * p)));
                this.i.a(this.h.g + this.e.g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int a(int i, int i2) {
        int i3;
        if (i2 == 0) {
            ConstraintWidget constraintWidget = this.f547b;
            int i4 = constraintWidget.t;
            i3 = Math.max(constraintWidget.s, i);
            if (i4 > 0) {
                i3 = Math.min(i4, i);
            }
            if (i3 == i) {
                return i;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f547b;
            int i5 = constraintWidget2.w;
            i3 = Math.max(constraintWidget2.v, i);
            if (i5 > 0) {
                i3 = Math.min(i5, i);
            }
            if (i3 == i) {
                return i;
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final f a(ConstraintAnchor constraintAnchor, int i) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f484d;
        p pVar = i == 0 ? constraintWidget.e : constraintWidget.f;
        int i2 = a.f550a[constraintAnchor.f.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return pVar.i;
        }
        return pVar.h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(f fVar, f fVar2, int i) {
        fVar.l.add(fVar2);
        fVar.f = i;
        fVar2.k.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(f fVar, f fVar2, int i, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.e);
        fVar.h = i;
        fVar.i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }
}
