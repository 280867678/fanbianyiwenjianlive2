package p392d.p393a.p397o;

import java.util.ArrayList;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p400r.p401a.AbstractC6948a;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p411h.C7051c;
import p392d.p393a.p400r.p411h.C7058f;

/* renamed from: d.a.o.a */
/* loaded from: classes2.dex */
public final class C6927a implements AbstractC6928b, AbstractC6948a {

    /* renamed from: a */
    C7058f<AbstractC6928b> f28775a;

    /* renamed from: b */
    volatile boolean f28776b;

    @Override // p392d.p393a.p400r.p401a.AbstractC6948a
    /* renamed from: a */
    public boolean mo2412a(AbstractC6928b abstractC6928b) {
        if (mo2410c(abstractC6928b)) {
            abstractC6928b.dispose();
            return true;
        }
        return false;
    }

    @Override // p392d.p393a.p400r.p401a.AbstractC6948a
    /* renamed from: b */
    public boolean mo2411b(AbstractC6928b abstractC6928b) {
        C6968b.m2399d(abstractC6928b, "disposable is null");
        if (!this.f28776b) {
            synchronized (this) {
                if (!this.f28776b) {
                    C7058f<AbstractC6928b> c7058f = this.f28775a;
                    if (c7058f == null) {
                        c7058f = new C7058f<>();
                        this.f28775a = c7058f;
                    }
                    c7058f.m2299a(abstractC6928b);
                    return true;
                }
            }
        }
        abstractC6928b.dispose();
        return false;
    }

    @Override // p392d.p393a.p400r.p401a.AbstractC6948a
    /* renamed from: c */
    public boolean mo2410c(AbstractC6928b abstractC6928b) {
        C6968b.m2399d(abstractC6928b, "disposables is null");
        if (this.f28776b) {
            return false;
        }
        synchronized (this) {
            if (this.f28776b) {
                return false;
            }
            C7058f<AbstractC6928b> c7058f = this.f28775a;
            if (c7058f != null && c7058f.m2295e(abstractC6928b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void m2428d(C7058f<AbstractC6928b> c7058f) {
        Object[] m2298b;
        if (c7058f == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c7058f.m2298b()) {
            if (obj instanceof AbstractC6928b) {
                try {
                    ((AbstractC6928b) obj).dispose();
                } catch (Throwable th) {
                    C6937b.m2414b(th);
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
            throw new C6932a(arrayList);
        }
        throw C7051c.m2303c((Throwable) arrayList.get(0));
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        if (this.f28776b) {
            return;
        }
        synchronized (this) {
            if (this.f28776b) {
                return;
            }
            this.f28776b = true;
            C7058f<AbstractC6928b> c7058f = this.f28775a;
            this.f28775a = null;
            m2428d(c7058f);
        }
    }

    /* renamed from: e */
    public boolean m2427e() {
        return this.f28776b;
    }
}
