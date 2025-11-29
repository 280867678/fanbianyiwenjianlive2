package p423f.p429u.p431e.p432a;

import java.io.Serializable;
import p423f.C7109k;
import p423f.C7112l;
import p423f.p429u.AbstractC7165a;
import p423f.p429u.p430d.C7174d;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.u.e.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7175a implements AbstractC7165a<Object>, Serializable {

    /* renamed from: a */
    private final AbstractC7165a<Object> f26314a;

    public AbstractC7175a(AbstractC7165a<Object> abstractC7165a) {
        this.f26314a = abstractC7165a;
    }

    @Override // p423f.p429u.AbstractC7165a
    /* renamed from: a */
    public final void mo24989a(Object obj) {
        Object mo24995c;
        Object m30555b;
        AbstractC7175a abstractC7175a = this;
        while (true) {
            C7180f.m30574a(abstractC7175a);
            AbstractC7165a<Object> abstractC7165a = abstractC7175a.f26314a;
            C7234l.m30615c(abstractC7165a);
            try {
                mo24995c = abstractC7175a.mo24995c(obj);
                m30555b = C7174d.m30555b();
            } catch (Throwable th) {
                C7109k.C7110a c7110a = C7109k.f26285a;
                obj = C7109k.m30387a(C7112l.m30388a(th));
            }
            if (mo24995c == m30555b) {
                return;
            }
            C7109k.C7110a c7110a2 = C7109k.f26285a;
            obj = C7109k.m30387a(mo24995c);
            abstractC7175a.mo24996d();
            if (!(abstractC7165a instanceof AbstractC7175a)) {
                abstractC7165a.mo24989a(obj);
                return;
            }
            abstractC7175a = (AbstractC7175a) abstractC7165a;
        }
    }

    /* renamed from: b */
    public StackTraceElement mo24994b() {
        return C7179e.m30573d(this);
    }

    /* renamed from: c */
    protected abstract Object mo24995c(Object obj);

    /* renamed from: d */
    protected void mo24996d() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object mo24994b = mo24994b();
        if (mo24994b == null) {
            mo24994b = getClass().getName();
        }
        sb.append(mo24994b);
        return sb.toString();
    }
}
