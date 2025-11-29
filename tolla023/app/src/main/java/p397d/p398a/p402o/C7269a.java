package p397d.p398a.p402o;

import java.util.ArrayList;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p405r.p406a.AbstractC7290a;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p416h.C7393c;
import p397d.p398a.p405r.p416h.C7400f;

/* renamed from: d.a.o.a */
/* loaded from: classes2.dex */
public final class C7269a implements AbstractC7270b, AbstractC7290a {

    /* renamed from: a */
    C7400f<AbstractC7270b> f29533a;

    /* renamed from: b */
    volatile boolean f29534b;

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
        C7310b.m2528d(abstractC7270b, "disposable is null");
        if (!this.f29534b) {
            synchronized (this) {
                if (!this.f29534b) {
                    C7400f<AbstractC7270b> c7400f = this.f29533a;
                    if (c7400f == null) {
                        c7400f = new C7400f<>();
                        this.f29533a = c7400f;
                    }
                    c7400f.m2428a(abstractC7270b);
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
        C7310b.m2528d(abstractC7270b, "disposables is null");
        if (this.f29534b) {
            return false;
        }
        synchronized (this) {
            if (this.f29534b) {
                return false;
            }
            C7400f<AbstractC7270b> c7400f = this.f29533a;
            if (c7400f != null && c7400f.m2424e(abstractC7270b)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: d */
    void m2557d(C7400f<AbstractC7270b> c7400f) {
        Object[] m2427b;
        if (c7400f == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c7400f.m2427b()) {
            if (obj instanceof AbstractC7270b) {
                try {
                    ((AbstractC7270b) obj).dispose();
                } catch (Throwable th) {
                    C7279b.m2543b(th);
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
            throw new C7274a(arrayList);
        }
        throw C7393c.m2432c((Throwable) arrayList.get(0));
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        if (this.f29534b) {
            return;
        }
        synchronized (this) {
            if (this.f29534b) {
                return;
            }
            this.f29534b = true;
            C7400f<AbstractC7270b> c7400f = this.f29533a;
            this.f29533a = null;
            m2557d(c7400f);
        }
    }

    /* renamed from: e */
    public boolean m2556e() {
        return this.f29534b;
    }
}
