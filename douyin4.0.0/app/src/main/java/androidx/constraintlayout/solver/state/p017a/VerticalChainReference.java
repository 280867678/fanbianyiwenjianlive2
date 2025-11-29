package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.state.a.g */
/* loaded from: classes.dex */
public class VerticalChainReference extends ChainReference {

    /* renamed from: f */
    private Object f2956f;

    /* renamed from: g */
    private Object f2957g;

    /* renamed from: h */
    private Object f2958h;

    /* renamed from: i */
    private Object f2959i;

    public VerticalChainReference(State state) {
        super(state, State.Helper.VERTICAL_CHAIN);
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: c */
    public void mo41185c() {
        Iterator<Object> it = this.f2963c.iterator();
        while (it.hasNext()) {
            this.f2961a.m41274d(it.next()).m41248g();
        }
        Iterator<Object> it2 = this.f2963c.iterator();
        ConstraintReference aVar = null;
        ConstraintReference aVar2 = null;
        while (it2.hasNext()) {
            ConstraintReference d = this.f2961a.m41274d(it2.next());
            if (aVar2 == null) {
                Object obj = this.f2956f;
                if (obj != null) {
                    d.m41239k(obj);
                } else {
                    Object obj2 = this.f2957g;
                    if (obj2 != null) {
                        d.m41237l(obj2);
                    } else {
                        d.m41239k(State.f2881g);
                    }
                }
                aVar2 = d;
            }
            if (aVar != null) {
                aVar.m41235m(d.mo41184a());
                d.m41237l(aVar.mo41184a());
            }
            aVar = d;
        }
        if (aVar != null) {
            Object obj3 = this.f2958h;
            if (obj3 != null) {
                aVar.m41235m(obj3);
            } else {
                Object obj4 = this.f2959i;
                if (obj4 != null) {
                    aVar.m41233n(obj4);
                } else {
                    aVar.m41233n(State.f2881g);
                }
            }
        }
        if (!(aVar2 == null || this.f2942d == 0.5f)) {
            aVar2.m41265b(this.f2942d);
        }
        switch (this.f2943e) {
            case SPREAD:
                aVar2.m41264b(0);
                return;
            case SPREAD_INSIDE:
                aVar2.m41264b(1);
                return;
            case PACKED:
                aVar2.m41264b(2);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m41193a(Object obj) {
        this.f2956f = obj;
    }

    /* renamed from: b */
    public void m41192b(Object obj) {
        this.f2957g = obj;
    }

    /* renamed from: c */
    public void m41191c(Object obj) {
        this.f2958h = obj;
    }

    /* renamed from: d */
    public void m41190d(Object obj) {
        this.f2959i = obj;
    }
}
