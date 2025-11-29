package p393d.p394a.p401r.p405d;

import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p404c.AbstractC6943a;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.d.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6946a<T, R> implements AbstractC6887j<T>, AbstractC6943a<R> {

    /* renamed from: a */
    protected final AbstractC6887j<? super R> f25949a;

    /* renamed from: b */
    protected AbstractC6901b f25950b;

    /* renamed from: c */
    protected AbstractC6943a<T> f25951c;

    /* renamed from: d */
    protected boolean f25952d;

    /* renamed from: e */
    protected int f25953e;

    public AbstractC6946a(AbstractC6887j<? super R> abstractC6887j) {
        this.f25949a = abstractC6887j;
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: a */
    public void mo10572a(Throwable th) {
        if (this.f25952d) {
            C7034a.m30179p(th);
            return;
        }
        this.f25952d = true;
        this.f25949a.mo10572a(th);
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: b */
    public final void mo10573b(AbstractC6901b abstractC6901b) {
        if (EnumC6922b.validate(this.f25950b, abstractC6901b)) {
            this.f25950b = abstractC6901b;
            if (abstractC6901b instanceof AbstractC6943a) {
                this.f25951c = (AbstractC6943a) abstractC6901b;
            }
            if (!mo24669e()) {
                return;
            }
            this.f25949a.mo10573b(this);
            mo24668d();
        }
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public void clear() {
        this.f25951c.clear();
    }

    /* renamed from: d */
    protected void mo24668d() {
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        this.f25950b.dispose();
    }

    /* renamed from: e */
    protected boolean mo24669e() {
        return true;
    }

    /* renamed from: f */
    public final void mo24670f(Throwable th) {
        C6910b.m29955b(th);
        this.f25950b.dispose();
        mo10572a(th);
    }

    /* renamed from: g */
    public final int mo24671g(int i) {
        AbstractC6943a<T> abstractC6943a = this.f25951c;
        if (abstractC6943a == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = abstractC6943a.requestFusion(i);
        if (requestFusion != 0) {
            this.f25953e = requestFusion;
        }
        return requestFusion;
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public boolean isEmpty() {
        return this.f25951c.isEmpty();
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p393d.p394a.AbstractC6887j
    public void onComplete() {
        if (this.f25952d) {
            return;
        }
        this.f25952d = true;
        this.f25949a.onComplete();
    }
}
