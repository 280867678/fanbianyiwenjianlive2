package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.HelperWidget;

/* renamed from: androidx.constraintlayout.solver.state.a.c */
/* loaded from: classes.dex */
public class BarrierReference extends HelperReference {

    /* renamed from: d */
    private State.Direction f2938d;

    /* renamed from: e */
    private int f2939e;

    /* renamed from: f */
    private Barrier f2940f;

    public BarrierReference(State state) {
        super(state, State.Helper.BARRIER);
    }

    /* renamed from: a */
    public void m41208a(State.Direction direction) {
        this.f2938d = direction;
    }

    /* renamed from: a */
    public void m41207a(Object obj) {
        m41209a(this.f2961a.m41289a(obj));
    }

    /* renamed from: a */
    public void m41209a(int i) {
        this.f2939e = i;
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: b */
    public HelperWidget mo41186b() {
        if (this.f2940f == null) {
            this.f2940f = new Barrier();
        }
        return this.f2940f;
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: c */
    public void mo41185c() {
        mo41186b();
        int i = 0;
        switch (this.f2938d) {
            case RIGHT:
            case END:
                i = 1;
                break;
            case TOP:
                i = 2;
                break;
            case BOTTOM:
                i = 3;
                break;
        }
        this.f2940f.m41021a(i);
        this.f2940f.m41018b(this.f2939e);
    }
}
