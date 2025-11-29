package p426f.p432u.p434e.p435a;

import java.io.Serializable;
import p426f.C7478k;
import p426f.C7481l;
import p426f.p432u.AbstractC7534a;
import p426f.p432u.p433d.C7543d;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.u.e.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7544a implements AbstractC7534a<Object>, Serializable {

    /* renamed from: a */
    private final AbstractC7534a<Object> f29921a;

    public AbstractC7544a(AbstractC7534a<Object> abstractC7534a) {
        this.f29921a = abstractC7534a;
    }

    @Override // p426f.p432u.AbstractC7534a
    /* renamed from: a */
    public final void mo2029a(Object obj) {
        Object mo366c;
        Object m2031b;
        AbstractC7544a abstractC7544a = this;
        while (true) {
            C7549f.m2016a(abstractC7544a);
            AbstractC7534a<Object> abstractC7534a = abstractC7544a.f29921a;
            C7603l.m1982c(abstractC7534a);
            try {
                mo366c = abstractC7544a.mo366c(obj);
                m2031b = C7543d.m2031b();
            } catch (Throwable th) {
                C7478k.C7479a c7479a = C7478k.f29892a;
                obj = C7478k.m2200a(C7481l.m2199a(th));
            }
            if (mo366c == m2031b) {
                return;
            }
            C7478k.C7479a c7479a2 = C7478k.f29892a;
            obj = C7478k.m2200a(mo366c);
            abstractC7544a.mo2028d();
            if (!(abstractC7534a instanceof AbstractC7544a)) {
                abstractC7534a.mo2029a(obj);
                return;
            }
            abstractC7544a = (AbstractC7544a) abstractC7534a;
        }
    }

    /* renamed from: b */
    public StackTraceElement m2030b() {
        return C7548e.m2017d(this);
    }

    /* renamed from: c */
    protected abstract Object mo366c(Object obj);

    /* renamed from: d */
    protected void mo2028d() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object m2030b = m2030b();
        if (m2030b == null) {
            m2030b = getClass().getName();
        }
        sb.append(m2030b);
        return sb.toString();
    }
}
