package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.h;
import java.util.ArrayList;

/* compiled from: HelperReference.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final State f470a;

    /* renamed from: b  reason: collision with root package name */
    final State.Helper f471b;

    /* renamed from: c  reason: collision with root package name */
    protected ArrayList<Object> f472c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private h f473d;

    public b(State state, State.Helper helper) {
        this.f470a = state;
        this.f471b = helper;
    }

    public b a(Object... objArr) {
        for (Object obj : objArr) {
            this.f472c.add(obj);
        }
        return this;
    }

    public void a() {
    }

    public h b() {
        return this.f473d;
    }

    public State.Helper c() {
        return this.f471b;
    }

    public void a(h hVar) {
        this.f473d = hVar;
    }
}
