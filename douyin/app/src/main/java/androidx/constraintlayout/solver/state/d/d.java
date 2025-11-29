package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.state.b;

/* compiled from: ChainReference.java */
/* loaded from: classes.dex */
public class d extends b {
    protected float e = 0.5f;
    protected State.Chain f = State.Chain.SPREAD;

    public d(State state, State.Helper helper) {
        super(state, helper);
    }

    public void a(State.Chain chain) {
        this.f = chain;
    }

    public float d() {
        return this.e;
    }

    public State.Chain e() {
        return State.Chain.SPREAD;
    }

    public void a(float f) {
        this.e = f;
    }
}
