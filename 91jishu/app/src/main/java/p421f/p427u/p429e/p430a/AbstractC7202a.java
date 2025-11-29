package p421f.p427u.p429e.p430a;

import java.io.Serializable;
import p421f.C7136k;
import p421f.C7139l;
import p421f.p427u.AbstractC7192a;
import p421f.p427u.p428d.C7201d;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.u.e.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7202a implements AbstractC7192a<Object>, Serializable {

    /* renamed from: a */
    private final AbstractC7192a<Object> f29163a;

    public AbstractC7202a(AbstractC7192a<Object> abstractC7192a) {
        this.f29163a = abstractC7192a;
    }

    @Override // p421f.p427u.AbstractC7192a
    /* renamed from: a */
    public final void mo1912a(Object obj) {
        Object mo334c;
        Object m1914b;
        AbstractC7202a abstractC7202a = this;
        while (true) {
            C7207f.m1899a(abstractC7202a);
            AbstractC7192a<Object> abstractC7192a = abstractC7202a.f29163a;
            C7261l.m1865c(abstractC7192a);
            try {
                mo334c = abstractC7202a.mo334c(obj);
                m1914b = C7201d.m1914b();
            } catch (Throwable th) {
                C7136k.C7137a c7137a = C7136k.f29134a;
                obj = C7136k.m2076a(C7139l.m2075a(th));
            }
            if (mo334c == m1914b) {
                return;
            }
            C7136k.C7137a c7137a2 = C7136k.f29134a;
            obj = C7136k.m2076a(mo334c);
            abstractC7202a.mo1911d();
            if (!(abstractC7192a instanceof AbstractC7202a)) {
                abstractC7192a.mo1912a(obj);
                return;
            }
            abstractC7202a = (AbstractC7202a) abstractC7192a;
        }
    }

    /* renamed from: b */
    public StackTraceElement m1913b() {
        return C7206e.m1900d(this);
    }

    /* renamed from: c */
    protected abstract Object mo334c(Object obj);

    /* renamed from: d */
    protected void mo1911d() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object m1913b = m1913b();
        if (m1913b == null) {
            m1913b = getClass().getName();
        }
        sb.append(m1913b);
        return sb.toString();
    }
}
