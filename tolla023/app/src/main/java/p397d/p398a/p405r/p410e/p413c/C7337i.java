package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p408c.AbstractC7312a;
import p397d.p398a.p405r.p408c.AbstractC7314c;
import p397d.p398a.p405r.p409d.AbstractC7316b;
import p397d.p398a.p405r.p414f.C7364a;
import p397d.p398a.p405r.p415g.C7385k;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.e.c.i */
/* loaded from: classes2.dex */
public final class C7337i<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final AbstractC7257k f29601b;

    /* renamed from: c */
    final boolean f29602c;

    /* renamed from: d */
    final int f29603d;

    /* renamed from: d.a.r.e.c.i$a */
    /* loaded from: classes2.dex */
    static final class RunnableC7338a<T> extends AbstractC7316b<T> implements AbstractC7256j<T>, Runnable {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29604a;

        /* renamed from: b */
        final AbstractC7257k.AbstractC7259b f29605b;

        /* renamed from: c */
        final boolean f29606c;

        /* renamed from: d */
        final int f29607d;

        /* renamed from: e */
        AbstractC7314c<T> f29608e;

        /* renamed from: f */
        AbstractC7270b f29609f;

        /* renamed from: g */
        Throwable f29610g;

        /* renamed from: h */
        volatile boolean f29611h;

        /* renamed from: i */
        volatile boolean f29612i;

        /* renamed from: j */
        int f29613j;

        /* renamed from: k */
        boolean f29614k;

        RunnableC7338a(AbstractC7256j<? super T> abstractC7256j, AbstractC7257k.AbstractC7259b abstractC7259b, boolean z, int i) {
            this.f29604a = abstractC7256j;
            this.f29605b = abstractC7259b;
            this.f29606c = z;
            this.f29607d = i;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            if (this.f29611h) {
                C7403a.m2403p(th);
                return;
            }
            this.f29610g = th;
            this.f29611h = true;
            m2511g();
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            if (EnumC7291b.validate(this.f29609f, abstractC7270b)) {
                this.f29609f = abstractC7270b;
                if (abstractC7270b instanceof AbstractC7312a) {
                    AbstractC7312a abstractC7312a = (AbstractC7312a) abstractC7270b;
                    int requestFusion = abstractC7312a.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f29613j = requestFusion;
                        this.f29608e = abstractC7312a;
                        this.f29611h = true;
                        this.f29604a.mo247b(this);
                        m2511g();
                        return;
                    } else if (requestFusion == 2) {
                        this.f29613j = requestFusion;
                        this.f29608e = abstractC7312a;
                        this.f29604a.mo247b(this);
                        return;
                    }
                }
                this.f29608e = new C7364a(this.f29607d);
                this.f29604a.mo247b(this);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            if (this.f29611h) {
                return;
            }
            if (this.f29613j != 2) {
                this.f29608e.offer(t);
            }
            m2511g();
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7314c
        public void clear() {
            this.f29608e.clear();
        }

        /* renamed from: d */
        boolean m2514d(boolean z, boolean z2, AbstractC7256j<? super T> abstractC7256j) {
            if (this.f29612i) {
                this.f29608e.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f29610g;
                if (this.f29606c) {
                    if (!z2) {
                        return false;
                    }
                    this.f29612i = true;
                    if (th != null) {
                        abstractC7256j.mo248a(th);
                    } else {
                        abstractC7256j.onComplete();
                    }
                    this.f29605b.dispose();
                    return true;
                } else if (th != null) {
                    this.f29612i = true;
                    this.f29608e.clear();
                    abstractC7256j.mo248a(th);
                    this.f29605b.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.f29612i = true;
                    abstractC7256j.onComplete();
                    this.f29605b.dispose();
                    return true;
                }
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (!this.f29612i) {
                this.f29612i = true;
                this.f29609f.dispose();
                this.f29605b.dispose();
                if (this.f29614k || getAndIncrement() != 0) {
                    return;
                }
                this.f29608e.clear();
            }
        }

        /* renamed from: e */
        void m2513e() {
            int i = 1;
            while (!this.f29612i) {
                boolean z = this.f29611h;
                Throwable th = this.f29610g;
                if (this.f29606c || !z || th == null) {
                    this.f29604a.mo246c(null);
                    if (z) {
                        this.f29612i = true;
                        Throwable th2 = this.f29610g;
                        if (th2 != null) {
                            this.f29604a.mo248a(th2);
                        } else {
                            this.f29604a.onComplete();
                        }
                    } else {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                } else {
                    this.f29612i = true;
                    this.f29604a.mo248a(this.f29610g);
                }
                this.f29605b.dispose();
                return;
            }
        }

        /* renamed from: f */
        void m2512f() {
            AbstractC7314c<T> abstractC7314c = this.f29608e;
            AbstractC7256j<? super T> abstractC7256j = this.f29604a;
            int i = 1;
            while (!m2514d(this.f29611h, abstractC7314c.isEmpty(), abstractC7256j)) {
                while (true) {
                    boolean z = this.f29611h;
                    try {
                        Object obj = (T) abstractC7314c.poll();
                        boolean z2 = obj == null;
                        if (m2514d(z, z2, abstractC7256j)) {
                            return;
                        }
                        if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            abstractC7256j.mo246c(obj);
                        }
                    } catch (Throwable th) {
                        C7279b.m2543b(th);
                        this.f29612i = true;
                        this.f29609f.dispose();
                        abstractC7314c.clear();
                        abstractC7256j.mo248a(th);
                        this.f29605b.dispose();
                        return;
                    }
                }
            }
        }

        /* renamed from: g */
        void m2511g() {
            if (getAndIncrement() == 0) {
                this.f29605b.mo2441b(this);
            }
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7314c
        public boolean isEmpty() {
            return this.f29608e.isEmpty();
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            if (this.f29611h) {
                return;
            }
            this.f29611h = true;
            m2511g();
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7314c
        public T poll() {
            return this.f29608e.poll();
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7313b
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.f29614k = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f29614k) {
                m2513e();
            } else {
                m2512f();
            }
        }
    }

    public C7337i(AbstractC7254h<T> abstractC7254h, AbstractC7257k abstractC7257k, boolean z, int i) {
        super(abstractC7254h);
        this.f29601b = abstractC7257k;
        this.f29602c = z;
        this.f29603d = i;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        AbstractC7257k abstractC7257k = this.f29601b;
        if (abstractC7257k instanceof C7385k) {
            this.f29573a.mo2505d(abstractC7256j);
            return;
        }
        this.f29573a.mo2505d(new RunnableC7338a(abstractC7256j, abstractC7257k.mo2446a(), this.f29602c, this.f29603d));
    }
}
