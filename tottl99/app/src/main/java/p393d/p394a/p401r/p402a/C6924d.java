package p393d.p394a.p401r.p402a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p412h.C7024c;

/* renamed from: d.a.r.a.d */
/* loaded from: classes2.dex */
public final class C6924d implements AbstractC6901b, AbstractC6921a {

    /* renamed from: a */
    List<AbstractC6901b> f25933a;

    /* renamed from: b */
    volatile boolean f25934b;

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
        C6941b.m29982d(abstractC6901b, "d is null");
        if (!this.f25934b) {
            synchronized (this) {
                if (!this.f25934b) {
                    List list = this.f25933a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f25933a = list;
                    }
                    list.add(abstractC6901b);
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
        C6941b.m29982d(abstractC6901b, "Disposable item is null");
        if (this.f25934b) {
            return false;
        }
        synchronized (this) {
            if (this.f25934b) {
                return false;
            }
            List<AbstractC6901b> list = this.f25933a;
            if (list != null && list.remove(abstractC6901b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void mo24654d(List<AbstractC6901b> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = null;
        for (AbstractC6901b abstractC6901b : list) {
            try {
                abstractC6901b.dispose();
            } catch (Throwable th) {
                C6910b.m29955b(th);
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
            throw new C6905a(arrayList);
        }
        throw C7024c.m30150c((Throwable) arrayList.get(0));
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        if (this.f25934b) {
            return;
        }
        synchronized (this) {
            if (this.f25934b) {
                return;
            }
            this.f25934b = true;
            List<AbstractC6901b> list = this.f25933a;
            this.f25933a = null;
            mo24654d(list);
        }
    }
}
