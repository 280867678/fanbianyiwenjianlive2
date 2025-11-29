package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.state.a.a */
/* loaded from: classes.dex */
public class AlignHorizontallyReference extends HelperReference {

    /* renamed from: d */
    private float f2928d = 0.5f;

    /* renamed from: e */
    private Object f2929e;

    /* renamed from: f */
    private Object f2930f;

    /* renamed from: g */
    private Object f2931g;

    /* renamed from: h */
    private Object f2932h;

    public AlignHorizontallyReference(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: c */
    public void mo41185c() {
        Iterator<Object> it = this.f2963c.iterator();
        while (it.hasNext()) {
            ConstraintReference d = this.f2961a.m41274d(it.next());
            d.m41246h();
            Object obj = this.f2929e;
            if (obj != null) {
                d.m41247g(obj);
            } else {
                Object obj2 = this.f2930f;
                if (obj2 != null) {
                    d.m41245h(obj2);
                } else {
                    d.m41247g(State.f2881g);
                }
            }
            Object obj3 = this.f2931g;
            if (obj3 != null) {
                d.m41243i(obj3);
            } else {
                Object obj4 = this.f2932h;
                if (obj4 != null) {
                    d.m41241j(obj4);
                } else {
                    d.m41241j(State.f2881g);
                }
            }
            float f = this.f2928d;
            if (f != 0.5f) {
                d.m41270a(f);
            }
        }
    }

    /* renamed from: a */
    public void m41219a(Object obj) {
        this.f2929e = obj;
    }

    /* renamed from: b */
    public void m41218b(Object obj) {
        this.f2930f = obj;
    }

    /* renamed from: c */
    public void m41217c(Object obj) {
        this.f2931g = obj;
    }

    /* renamed from: d */
    public void m41216d(Object obj) {
        this.f2932h = obj;
    }

    /* renamed from: a */
    public void m41221a(float f) {
        this.f2928d = f;
    }
}
