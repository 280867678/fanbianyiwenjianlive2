package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.Reference;
import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;

/* renamed from: androidx.constraintlayout.solver.state.a.e */
/* loaded from: classes.dex */
public class GuidelineReference implements Reference {

    /* renamed from: a */
    final State f2944a;

    /* renamed from: b */
    private int f2945b;

    /* renamed from: c */
    private Guideline f2946c;

    /* renamed from: d */
    private int f2947d = -1;

    /* renamed from: e */
    private int f2948e = -1;

    /* renamed from: f */
    private float f2949f = 0.0f;

    /* renamed from: g */
    private Object f2950g;

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public void mo41182a(Object obj) {
        this.f2950g = obj;
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public Object mo41184a() {
        return this.f2950g;
    }

    public GuidelineReference(State state) {
        this.f2944a = state;
    }

    /* renamed from: b */
    public void m41199b(Object obj) {
        this.f2947d = this.f2944a.m41289a(obj);
        this.f2948e = -1;
        this.f2949f = 0.0f;
    }

    /* renamed from: c */
    public void m41198c(Object obj) {
        this.f2947d = -1;
        this.f2948e = this.f2944a.m41289a(obj);
        this.f2949f = 0.0f;
    }

    /* renamed from: a */
    public void m41202a(float f) {
        this.f2947d = -1;
        this.f2948e = -1;
        this.f2949f = f;
    }

    /* renamed from: a */
    public void m41201a(int i) {
        this.f2945b = i;
    }

    /* renamed from: b */
    public int m41200b() {
        return this.f2945b;
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: s */
    public void mo41180s() {
        this.f2946c.m40806a(this.f2945b);
        int i = this.f2947d;
        if (i != -1) {
            this.f2946c.m40811C(i);
            return;
        }
        int i2 = this.f2948e;
        if (i2 != -1) {
            this.f2946c.m40809D(i2);
        } else {
            this.f2946c.m40792e(this.f2949f);
        }
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: c */
    public ConstraintWidget mo41181c() {
        if (this.f2946c == null) {
            this.f2946c = new Guideline();
        }
        return this.f2946c;
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public void mo41183a(ConstraintWidget constraintWidget) {
        if (constraintWidget instanceof Guideline) {
            this.f2946c = (Guideline) constraintWidget;
        } else {
            this.f2946c = null;
        }
    }
}
