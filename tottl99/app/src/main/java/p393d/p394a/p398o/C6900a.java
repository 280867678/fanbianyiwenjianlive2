package p393d.p394a.p398o;

import java.util.ArrayList;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p401r.p402a.AbstractC6921a;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p412h.C7024c;
import p393d.p394a.p401r.p412h.C7031f;

/* renamed from: d.a.o.a */
/* loaded from: classes2.dex */
public final class C6900a implements AbstractC6901b, AbstractC6921a {

    /* renamed from: a */
    C7031f<AbstractC6901b> f25926a;

    /* renamed from: b */
    volatile boolean f25927b;

    @Override // p393d.p394a.p401r.p402a.AbstractC6921a
    /* renamed from: a */
    public boolean mo24627a(AbstractC6901b abstractC6901b) {
        if (mo24629c(abstractC6901b)) {
            abstractC6901b.dispose();
            return true;
        }
        return false;
    }

    @Override // p393d.p394a.p401r.p402a.AbstractC6921a
    /* renamed from: b */
    public boolean mo24628b(AbstractC6901b abstractC6901b) {
        C6941b.m29982d(abstractC6901b, "disposable is null");
        if (!this.f25927b) {
            synchronized (this) {
                if (!this.f25927b) {
                    C7031f<AbstractC6901b> c7031f = this.f25926a;
                    if (c7031f == null) {
                        c7031f = new C7031f<>();
                        this.f25926a = c7031f;
                    }
                    c7031f.mo24748a(abstractC6901b);
                    return true;
                }
            }
        }
        abstractC6901b.dispose();
        return false;
    }

    @Override // p393d.p394a.p401r.p402a.AbstractC6921a
    /* renamed from: c */
    public boolean mo24629c(AbstractC6901b abstractC6901b) {
        C6941b.m29982d(abstractC6901b, "disposables is null");
        if (this.f25927b) {
            return false;
        }
        synchronized (this) {
            if (this.f25927b) {
                return false;
            }
            C7031f<AbstractC6901b> c7031f = this.f25926a;
            if (c7031f != null && c7031f.mo24751e(abstractC6901b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void mo24630d(C7031f<AbstractC6901b> c7031f) {
        Object[] mo24749b;
        if (c7031f == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c7031f.mo24749b()) {
            if (obj instanceof AbstractC6901b) {
                try {
                    ((AbstractC6901b) obj).dispose();
                } catch (Throwable th) {
                    C6910b.m29955b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList == null) {
            return;
        }
        if (arrayList.size() != 1) {
            throw new C6905a(arrayList);
        }
        throw C7024c.m30150c((Throwable) arrayList.get(0));
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        if (this.f25927b) {
            return;
        }
        synchronized (this) {
            if (this.f25927b) {
                return;
            }
            this.f25927b = true;
            C7031f<AbstractC6901b> c7031f = this.f25926a;
            this.f25926a = null;
            mo24630d(c7031f);
        }
    }

    /* renamed from: e */
    public boolean mo24631e() {
        return this.f25927b;
    }
}
