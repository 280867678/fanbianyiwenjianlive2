package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.state.c;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.f;

/* compiled from: GuidelineReference.java */
/* loaded from: classes.dex */
public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    final State f475a;

    /* renamed from: b  reason: collision with root package name */
    private int f476b;

    /* renamed from: c  reason: collision with root package name */
    private f f477c;

    /* renamed from: d  reason: collision with root package name */
    private int f478d = -1;
    private int e = -1;
    private float f = 0.0f;
    private Object g;

    public e(State state) {
        this.f475a = state;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a(Object obj) {
        this.g = obj;
    }

    public void b(Object obj) {
        this.f478d = -1;
        this.e = this.f475a.b(obj);
        this.f = 0.0f;
    }

    public void c(Object obj) {
        this.f478d = this.f475a.b(obj);
        this.e = -1;
        this.f = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public Object getKey() {
        return this.g;
    }

    public void a(float f) {
        this.f478d = -1;
        this.e = -1;
        this.f = f;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public ConstraintWidget b() {
        if (this.f477c == null) {
            this.f477c = new f();
        }
        return this.f477c;
    }

    public int c() {
        return this.f476b;
    }

    public void a(int i) {
        this.f476b = i;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a() {
        this.f477c.E(this.f476b);
        int i = this.f478d;
        if (i != -1) {
            this.f477c.A(i);
            return;
        }
        int i2 = this.e;
        if (i2 != -1) {
            this.f477c.B(i2);
        } else {
            this.f477c.e(this.f);
        }
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a(ConstraintWidget constraintWidget) {
        if (constraintWidget instanceof f) {
            this.f477c = (f) constraintWidget;
        } else {
            this.f477c = null;
        }
    }
}
