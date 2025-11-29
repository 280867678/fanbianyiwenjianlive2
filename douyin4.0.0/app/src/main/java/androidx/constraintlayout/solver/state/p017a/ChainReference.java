package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;

/* renamed from: androidx.constraintlayout.solver.state.a.d */
/* loaded from: classes.dex */
public class ChainReference extends HelperReference {

    /* renamed from: d */
    protected float f2942d = 0.5f;

    /* renamed from: e */
    protected State.Chain f2943e = State.Chain.SPREAD;

    public ChainReference(State state, State.Helper helper) {
        super(state, helper);
    }

    /* renamed from: d */
    public State.Chain m41204d() {
        return State.Chain.SPREAD;
    }

    /* renamed from: a */
    public void m41205a(State.Chain chain) {
        this.f2943e = chain;
    }

    /* renamed from: e */
    public float m41203e() {
        return this.f2942d;
    }

    /* renamed from: a */
    public void m41206a(float f) {
        this.f2942d = f;
    }
}
