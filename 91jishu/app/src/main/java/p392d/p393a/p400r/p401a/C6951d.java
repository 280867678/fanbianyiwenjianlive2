package p392d.p393a.p400r.p401a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p411h.C7051c;

/* renamed from: d.a.r.a.d */
/* loaded from: classes2.dex */
public final class C6951d implements AbstractC6928b, AbstractC6948a {

    /* renamed from: a */
    List<AbstractC6928b> f28782a;

    /* renamed from: b */
    volatile boolean f28783b;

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
        C6968b.m2399d(abstractC6928b, "d is null");
        if (!this.f28783b) {
            synchronized (this) {
                if (!this.f28783b) {
                    List list = this.f28782a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f28782a = list;
                    }
                    list.add(abstractC6928b);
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
        C6968b.m2399d(abstractC6928b, "Disposable item is null");
        if (this.f28783b) {
            return false;
        }
        synchronized (this) {
            if (this.f28783b) {
                return false;
            }
            List<AbstractC6928b> list = this.f28782a;
            if (list != null && list.remove(abstractC6928b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void m2409d(List<AbstractC6928b> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = null;
        for (AbstractC6928b abstractC6928b : list) {
            try {
                abstractC6928b.dispose();
            } catch (Throwable th) {
                C6937b.m2414b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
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
        if (this.f28783b) {
            return;
        }
        synchronized (this) {
            if (this.f28783b) {
                return;
            }
            this.f28783b = true;
            List<AbstractC6928b> list = this.f28782a;
            this.f28782a = null;
            m2409d(list);
        }
    }
}
