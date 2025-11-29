package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

/* compiled from: HorizontalChainReference.java */
/* loaded from: classes.dex */
public class f extends d {
    private Object g;
    private Object h;
    private Object i;
    private Object j;

    /* compiled from: HorizontalChainReference.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f479a = new int[State.Chain.values().length];

        static {
            try {
                f479a[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f479a[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f479a[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    @Override // androidx.constraintlayout.solver.state.b
    public void a() {
        Iterator<Object> it = this.f472c.iterator();
        while (it.hasNext()) {
            this.f470a.a(it.next()).f();
        }
        Iterator<Object> it2 = this.f472c.iterator();
        androidx.constraintlayout.solver.state.a aVar = null;
        androidx.constraintlayout.solver.state.a aVar2 = null;
        while (it2.hasNext()) {
            androidx.constraintlayout.solver.state.a a2 = this.f470a.a(it2.next());
            if (aVar2 == null) {
                Object obj = this.g;
                if (obj != null) {
                    a2.p(obj);
                } else {
                    Object obj2 = this.h;
                    if (obj2 != null) {
                        a2.o(obj2);
                    } else {
                        a2.p(State.i);
                    }
                }
                aVar2 = a2;
            }
            if (aVar != null) {
                aVar.h(a2.getKey());
                a2.o(aVar.getKey());
            }
            aVar = a2;
        }
        if (aVar != null) {
            Object obj3 = this.i;
            if (obj3 != null) {
                aVar.h(obj3);
            } else {
                Object obj4 = this.j;
                if (obj4 != null) {
                    aVar.g(obj4);
                } else {
                    aVar.g(State.i);
                }
            }
        }
        if (aVar2 != null) {
            float f = this.e;
            if (f != 0.5f) {
                aVar2.b(f);
            }
        }
        int i = a.f479a[this.f.ordinal()];
        if (i == 1) {
            aVar2.d(0);
        } else if (i == 2) {
            aVar2.d(1);
        } else if (i == 3) {
            aVar2.d(2);
        }
    }

    public void b(Object obj) {
        this.i = obj;
    }

    public void c(Object obj) {
        this.h = obj;
    }

    public void d(Object obj) {
        this.g = obj;
    }

    public void a(Object obj) {
        this.j = obj;
    }
}
