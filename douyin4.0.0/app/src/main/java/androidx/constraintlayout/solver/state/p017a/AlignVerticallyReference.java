package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.state.a.b */
/* loaded from: classes.dex */
public class AlignVerticallyReference extends HelperReference {

    /* renamed from: d */
    private float f2933d = 0.5f;

    /* renamed from: e */
    private Object f2934e;

    /* renamed from: f */
    private Object f2935f;

    /* renamed from: g */
    private Object f2936g;

    /* renamed from: h */
    private Object f2937h;

    public AlignVerticallyReference(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: c */
    public void mo41185c() {
        Iterator<Object> it = this.f2963c.iterator();
        while (it.hasNext()) {
            ConstraintReference d = this.f2961a.m41274d(it.next());
            d.m41248g();
            Object obj = this.f2934e;
            if (obj != null) {
                d.m41239k(obj);
            } else {
                Object obj2 = this.f2935f;
                if (obj2 != null) {
                    d.m41237l(obj2);
                } else {
                    d.m41239k(State.f2881g);
                }
            }
            Object obj3 = this.f2936g;
            if (obj3 != null) {
                d.m41235m(obj3);
            } else {
                Object obj4 = this.f2937h;
                if (obj4 != null) {
                    d.m41233n(obj4);
                } else {
                    d.m41233n(State.f2881g);
                }
            }
            float f = this.f2933d;
            if (f != 0.5f) {
                d.m41265b(f);
            }
        }
    }

    /* renamed from: a */
    public void m41213a(Object obj) {
        this.f2934e = obj;
    }

    /* renamed from: b */
    public void m41212b(Object obj) {
        this.f2935f = obj;
    }

    /* renamed from: c */
    public void m41211c(Object obj) {
        this.f2936g = obj;
    }

    /* renamed from: d */
    public void m41210d(Object obj) {
        this.f2937h = obj;
    }

    /* renamed from: a */
    public void m41214a(float f) {
        this.f2933d = f;
    }
}
