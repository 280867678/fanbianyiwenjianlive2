package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.state.b;
import java.util.Iterator;

/* compiled from: AlignHorizontallyReference.java */
/* loaded from: classes.dex */
public class a extends b {
    private float e = 0.5f;
    private Object f;
    private Object g;
    private Object h;
    private Object i;

    public a(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
    }

    @Override // androidx.constraintlayout.solver.state.b
    public void a() {
        Iterator<Object> it = this.f472c.iterator();
        while (it.hasNext()) {
            androidx.constraintlayout.solver.state.a a2 = this.f470a.a(it.next());
            a2.f();
            Object obj = this.f;
            if (obj != null) {
                a2.p(obj);
            } else {
                Object obj2 = this.g;
                if (obj2 != null) {
                    a2.o(obj2);
                } else {
                    a2.p(State.i);
                }
            }
            Object obj3 = this.h;
            if (obj3 != null) {
                a2.h(obj3);
            } else {
                Object obj4 = this.i;
                if (obj4 != null) {
                    a2.g(obj4);
                } else {
                    a2.g(State.i);
                }
            }
            float f = this.e;
            if (f != 0.5f) {
                a2.b(f);
            }
        }
    }

    public void b(Object obj) {
        this.h = obj;
    }

    public void c(Object obj) {
        this.g = obj;
    }

    public void d(Object obj) {
        this.f = obj;
    }

    public void a(Object obj) {
        this.i = obj;
    }

    public void a(float f) {
        this.e = f;
    }
}
