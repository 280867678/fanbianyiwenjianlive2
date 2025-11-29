package p397d.p398a.p405r.p409d;

import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p408c.AbstractC7312a;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.d.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7315a<T, R> implements AbstractC7256j<T>, AbstractC7312a<R> {

    /* renamed from: a */
    protected final AbstractC7256j<? super R> f29556a;

    /* renamed from: b */
    protected AbstractC7270b f29557b;

    /* renamed from: c */
    protected AbstractC7312a<T> f29558c;

    /* renamed from: d */
    protected boolean f29559d;

    /* renamed from: e */
    protected int f29560e;

    public AbstractC7315a(AbstractC7256j<? super R> abstractC7256j) {
        this.f29556a = abstractC7256j;
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: a */
    public void mo248a(Throwable th) {
        if (this.f29559d) {
            C7403a.m2403p(th);
            return;
        }
        this.f29559d = true;
        this.f29556a.mo248a(th);
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: b */
    public final void mo247b(AbstractC7270b abstractC7270b) {
        if (EnumC7291b.validate(this.f29557b, abstractC7270b)) {
            this.f29557b = abstractC7270b;
            if (abstractC7270b instanceof AbstractC7312a) {
                this.f29558c = (AbstractC7312a) abstractC7270b;
            }
            if (!m2525e()) {
                return;
            }
            this.f29556a.mo247b(this);
            m2526d();
        }
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public void clear() {
        this.f29558c.clear();
    }

    /* renamed from: d */
    protected void m2526d() {
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        this.f29557b.dispose();
    }

    /* renamed from: e */
    protected boolean m2525e() {
        return true;
    }

    /* renamed from: f */
    public final void m2524f(Throwable th) {
        C7279b.m2543b(th);
        this.f29557b.dispose();
        mo248a(th);
    }

    /* renamed from: g */
    public final int m2523g(int i) {
        AbstractC7312a<T> abstractC7312a = this.f29558c;
        if (abstractC7312a == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = abstractC7312a.requestFusion(i);
        if (requestFusion != 0) {
            this.f29560e = requestFusion;
        }
        return requestFusion;
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public boolean isEmpty() {
        return this.f29558c.isEmpty();
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p397d.p398a.AbstractC7256j
    public void onComplete() {
        if (this.f29559d) {
            return;
        }
        this.f29559d = true;
        this.f29556a.onComplete();
    }
}
