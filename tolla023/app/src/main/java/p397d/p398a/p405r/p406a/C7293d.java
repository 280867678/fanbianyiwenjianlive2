package p397d.p398a.p405r.p406a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p416h.C7393c;

/* renamed from: d.a.r.a.d */
/* loaded from: classes2.dex */
public final class C7293d implements AbstractC7270b, AbstractC7290a {

    /* renamed from: a */
    List<AbstractC7270b> f29540a;

    /* renamed from: b */
    volatile boolean f29541b;

    @Override // p397d.p398a.p405r.p406a.AbstractC7290a
    /* renamed from: a */
    public boolean mo2541a(AbstractC7270b abstractC7270b) {
        if (mo2539c(abstractC7270b)) {
            abstractC7270b.dispose();
            return true;
        }
        return false;
    }

    @Override // p397d.p398a.p405r.p406a.AbstractC7290a
    /* renamed from: b */
    public boolean mo2540b(AbstractC7270b abstractC7270b) {
        C7310b.m2528d(abstractC7270b, "d is null");
        if (!this.f29541b) {
            synchronized (this) {
                if (!this.f29541b) {
                    List list = this.f29540a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f29540a = list;
                    }
                    list.add(abstractC7270b);
                    return true;
                }
            }
        }
        abstractC7270b.dispose();
        return false;
    }

    @Override // p397d.p398a.p405r.p406a.AbstractC7290a
    /* renamed from: c */
    public boolean mo2539c(AbstractC7270b abstractC7270b) {
        C7310b.m2528d(abstractC7270b, "Disposable item is null");
        if (this.f29541b) {
            return false;
        }
        synchronized (this) {
            if (this.f29541b) {
                return false;
            }
            List<AbstractC7270b> list = this.f29540a;
            if (list != null && list.remove(abstractC7270b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void m2538d(List<AbstractC7270b> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = null;
        for (AbstractC7270b abstractC7270b : list) {
            try {
                abstractC7270b.dispose();
            } catch (Throwable th) {
                C7279b.m2543b(th);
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
            throw new C7274a(arrayList);
        }
        throw C7393c.m2432c((Throwable) arrayList.get(0));
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        if (this.f29541b) {
            return;
        }
        synchronized (this) {
            if (this.f29541b) {
                return;
            }
            this.f29541b = true;
            List<AbstractC7270b> list = this.f29540a;
            this.f29540a = null;
            m2538d(list);
        }
    }
}
