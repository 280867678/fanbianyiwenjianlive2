package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.state.b */
/* loaded from: classes.dex */
public class HelperReference {

    /* renamed from: a */
    protected final State f2961a;

    /* renamed from: b */
    final State.Helper f2962b;

    /* renamed from: c */
    protected ArrayList<Object> f2963c = new ArrayList<>();

    /* renamed from: d */
    private HelperWidget f2964d;

    /* renamed from: c */
    public void mo41185c() {
    }

    public HelperReference(State state, State.Helper helper) {
        this.f2961a = state;
        this.f2962b = helper;
    }

    /* renamed from: a */
    public State.Helper m41189a() {
        return this.f2962b;
    }

    /* renamed from: a */
    public HelperReference m41187a(Object... objArr) {
        for (Object obj : objArr) {
            this.f2963c.add(obj);
        }
        return this;
    }

    /* renamed from: a */
    public void m41188a(HelperWidget hVar) {
        this.f2964d = hVar;
    }

    /* renamed from: b */
    public HelperWidget mo41186b() {
        return this.f2964d;
    }
}
