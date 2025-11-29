package p392d.p393a.p400r.p404d;

import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p403c.AbstractC6970a;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.d.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6973a<T, R> implements AbstractC6914j<T>, AbstractC6970a<R> {

    /* renamed from: a */
    protected final AbstractC6914j<? super R> f28798a;

    /* renamed from: b */
    protected AbstractC6928b f28799b;

    /* renamed from: c */
    protected AbstractC6970a<T> f28800c;

    /* renamed from: d */
    protected boolean f28801d;

    /* renamed from: e */
    protected int f28802e;

    public AbstractC6973a(AbstractC6914j<? super R> abstractC6914j) {
        this.f28798a = abstractC6914j;
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: a */
    public void mo216a(Throwable th) {
        if (this.f28801d) {
            C7061a.m2274p(th);
            return;
        }
        this.f28801d = true;
        this.f28798a.mo216a(th);
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: b */
    public final void mo215b(AbstractC6928b abstractC6928b) {
        if (EnumC6949b.validate(this.f28799b, abstractC6928b)) {
            this.f28799b = abstractC6928b;
            if (abstractC6928b instanceof AbstractC6970a) {
                this.f28800c = (AbstractC6970a) abstractC6928b;
            }
            if (!m2396e()) {
                return;
            }
            this.f28798a.mo215b(this);
            m2397d();
        }
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public void clear() {
        this.f28800c.clear();
    }

    /* renamed from: d */
    protected void m2397d() {
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        this.f28799b.dispose();
    }

    /* renamed from: e */
    protected boolean m2396e() {
        return true;
    }

    /* renamed from: f */
    public final void m2395f(Throwable th) {
        C6937b.m2414b(th);
        this.f28799b.dispose();
        mo216a(th);
    }

    /* renamed from: g */
    public final int m2394g(int i) {
        AbstractC6970a<T> abstractC6970a = this.f28800c;
        if (abstractC6970a == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = abstractC6970a.requestFusion(i);
        if (requestFusion != 0) {
            this.f28802e = requestFusion;
        }
        return requestFusion;
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public boolean isEmpty() {
        return this.f28800c.isEmpty();
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p392d.p393a.AbstractC6914j
    public void onComplete() {
        if (this.f28801d) {
            return;
        }
        this.f28801d = true;
        this.f28798a.onComplete();
    }
}
