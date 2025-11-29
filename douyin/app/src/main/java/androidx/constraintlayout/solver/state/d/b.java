package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.state.a;
import java.util.Iterator;

/* compiled from: AlignVerticallyReference.java */
/* loaded from: classes.dex */
public class b extends androidx.constraintlayout.solver.state.b {
    private float e = 0.5f;
    private Object f;
    private Object g;
    private Object h;
    private Object i;

    public b(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
    }

    @Override // androidx.constraintlayout.solver.state.b
    public void a() {
        Iterator<Object> it = this.f472c.iterator();
        while (it.hasNext()) {
            a a2 = this.f470a.a(it.next());
            a2.g();
            Object obj = this.f;
            if (obj != null) {
                a2.r(obj);
            } else {
                Object obj2 = this.g;
                if (obj2 != null) {
                    a2.q(obj2);
                } else {
                    a2.r(State.i);
                }
            }
            Object obj3 = this.h;
            if (obj3 != null) {
                a2.d(obj3);
            } else {
                Object obj4 = this.i;
                if (obj4 != null) {
                    a2.c(obj4);
                } else {
                    a2.c(State.i);
                }
            }
            float f = this.e;
            if (f != 0.5f) {
                a2.c(f);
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
