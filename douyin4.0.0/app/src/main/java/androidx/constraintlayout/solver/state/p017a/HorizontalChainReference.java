package androidx.constraintlayout.solver.state.p017a;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.state.a.f */
/* loaded from: classes.dex */
public class HorizontalChainReference extends ChainReference {

    /* renamed from: f */
    private Object f2951f;

    /* renamed from: g */
    private Object f2952g;

    /* renamed from: h */
    private Object f2953h;

    /* renamed from: i */
    private Object f2954i;

    public HorizontalChainReference(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    @Override // androidx.constraintlayout.solver.state.HelperReference
    /* renamed from: c */
    public void mo41185c() {
        Iterator<Object> it = this.f2963c.iterator();
        while (it.hasNext()) {
            this.f2961a.m41274d(it.next()).m41246h();
        }
        Iterator<Object> it2 = this.f2963c.iterator();
        ConstraintReference aVar = null;
        ConstraintReference aVar2 = null;
        while (it2.hasNext()) {
            ConstraintReference d = this.f2961a.m41274d(it2.next());
            if (aVar2 == null) {
                Object obj = this.f2951f;
                if (obj != null) {
                    d.m41247g(obj);
                } else {
                    Object obj2 = this.f2952g;
                    if (obj2 != null) {
                        d.m41245h(obj2);
                    } else {
                        d.m41247g(State.f2881g);
                    }
                }
                aVar2 = d;
            }
            if (aVar != null) {
                aVar.m41243i(d.mo41184a());
                d.m41245h(aVar.mo41184a());
            }
            aVar = d;
        }
        if (aVar != null) {
            Object obj3 = this.f2953h;
            if (obj3 != null) {
                aVar.m41243i(obj3);
            } else {
                Object obj4 = this.f2954i;
                if (obj4 != null) {
                    aVar.m41241j(obj4);
                } else {
                    aVar.m41241j(State.f2881g);
                }
            }
        }
        if (!(aVar2 == null || this.f2942d == 0.5f)) {
            aVar2.m41270a(this.f2942d);
        }
        switch (this.f2943e) {
            case SPREAD:
                aVar2.m41269a(0);
                return;
            case SPREAD_INSIDE:
                aVar2.m41269a(1);
                return;
            case PACKED:
                aVar2.m41269a(2);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m41197a(Object obj) {
        this.f2951f = obj;
    }

    /* renamed from: b */
    public void m41196b(Object obj) {
        this.f2952g = obj;
    }

    /* renamed from: c */
    public void m41195c(Object obj) {
        this.f2953h = obj;
    }

    /* renamed from: d */
    public void m41194d(Object obj) {
        this.f2954i = obj;
    }
}
