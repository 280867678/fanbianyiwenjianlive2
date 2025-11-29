package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p403c.AbstractC6970a;
import p392d.p393a.p400r.p403c.AbstractC6972c;
import p392d.p393a.p400r.p404d.AbstractC6974b;
import p392d.p393a.p400r.p409f.C7022a;
import p392d.p393a.p400r.p410g.C7043k;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.e.c.i */
/* loaded from: classes2.dex */
public final class C6995i<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final AbstractC6915k f28843b;

    /* renamed from: c */
    final boolean f28844c;

    /* renamed from: d */
    final int f28845d;

    /* renamed from: d.a.r.e.c.i$a */
    /* loaded from: classes2.dex */
    static final class RunnableC6996a<T> extends AbstractC6974b<T> implements AbstractC6914j<T>, Runnable {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28846a;

        /* renamed from: b */
        final AbstractC6915k.AbstractC6917b f28847b;

        /* renamed from: c */
        final boolean f28848c;

        /* renamed from: d */
        final int f28849d;

        /* renamed from: e */
        AbstractC6972c<T> f28850e;

        /* renamed from: f */
        AbstractC6928b f28851f;

        /* renamed from: g */
        Throwable f28852g;

        /* renamed from: h */
        volatile boolean f28853h;

        /* renamed from: i */
        volatile boolean f28854i;

        /* renamed from: j */
        int f28855j;

        /* renamed from: k */
        boolean f28856k;

        RunnableC6996a(AbstractC6914j<? super T> abstractC6914j, AbstractC6915k.AbstractC6917b abstractC6917b, boolean z, int i) {
            this.f28846a = abstractC6914j;
            this.f28847b = abstractC6917b;
            this.f28848c = z;
            this.f28849d = i;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            if (this.f28853h) {
                C7061a.m2274p(th);
                return;
            }
            this.f28852g = th;
            this.f28853h = true;
            m2382g();
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            if (EnumC6949b.validate(this.f28851f, abstractC6928b)) {
                this.f28851f = abstractC6928b;
                if (abstractC6928b instanceof AbstractC6970a) {
                    AbstractC6970a abstractC6970a = (AbstractC6970a) abstractC6928b;
                    int requestFusion = abstractC6970a.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f28855j = requestFusion;
                        this.f28850e = abstractC6970a;
                        this.f28853h = true;
                        this.f28846a.mo215b(this);
                        m2382g();
                        return;
                    } else if (requestFusion == 2) {
                        this.f28855j = requestFusion;
                        this.f28850e = abstractC6970a;
                        this.f28846a.mo215b(this);
                        return;
                    }
                }
                this.f28850e = new C7022a(this.f28849d);
                this.f28846a.mo215b(this);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            if (this.f28853h) {
                return;
            }
            if (this.f28855j != 2) {
                this.f28850e.offer(t);
            }
            m2382g();
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6972c
        public void clear() {
            this.f28850e.clear();
        }

        /* renamed from: d */
        boolean m2385d(boolean z, boolean z2, AbstractC6914j<? super T> abstractC6914j) {
            if (this.f28854i) {
                this.f28850e.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f28852g;
                if (this.f28848c) {
                    if (!z2) {
                        return false;
                    }
                    this.f28854i = true;
                    if (th != null) {
                        abstractC6914j.mo216a(th);
                    } else {
                        abstractC6914j.onComplete();
                    }
                    this.f28847b.dispose();
                    return true;
                } else if (th != null) {
                    this.f28854i = true;
                    this.f28850e.clear();
                    abstractC6914j.mo216a(th);
                    this.f28847b.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.f28854i = true;
                    abstractC6914j.onComplete();
                    this.f28847b.dispose();
                    return true;
                }
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (!this.f28854i) {
                this.f28854i = true;
                this.f28851f.dispose();
                this.f28847b.dispose();
                if (this.f28856k || getAndIncrement() != 0) {
                    return;
                }
                this.f28850e.clear();
            }
        }

        /* renamed from: e */
        void m2384e() {
            int i = 1;
            while (!this.f28854i) {
                boolean z = this.f28853h;
                Throwable th = this.f28852g;
                if (this.f28848c || !z || th == null) {
                    this.f28846a.mo214c(null);
                    if (z) {
                        this.f28854i = true;
                        Throwable th2 = this.f28852g;
                        if (th2 != null) {
                            this.f28846a.mo216a(th2);
                        } else {
                            this.f28846a.onComplete();
                        }
                    } else {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                } else {
                    this.f28854i = true;
                    this.f28846a.mo216a(this.f28852g);
                }
                this.f28847b.dispose();
                return;
            }
        }

        /* renamed from: f */
        void m2383f() {
            AbstractC6972c<T> abstractC6972c = this.f28850e;
            AbstractC6914j<? super T> abstractC6914j = this.f28846a;
            int i = 1;
            while (!m2385d(this.f28853h, abstractC6972c.isEmpty(), abstractC6914j)) {
                while (true) {
                    boolean z = this.f28853h;
                    try {
                        Object obj = (T) abstractC6972c.poll();
                        boolean z2 = obj == null;
                        if (m2385d(z, z2, abstractC6914j)) {
                            return;
                        }
                        if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            abstractC6914j.mo214c(obj);
                        }
                    } catch (Throwable th) {
                        C6937b.m2414b(th);
                        this.f28854i = true;
                        this.f28851f.dispose();
                        abstractC6972c.clear();
                        abstractC6914j.mo216a(th);
                        this.f28847b.dispose();
                        return;
                    }
                }
            }
        }

        /* renamed from: g */
        void m2382g() {
            if (getAndIncrement() == 0) {
                this.f28847b.mo2312b(this);
            }
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6972c
        public boolean isEmpty() {
            return this.f28850e.isEmpty();
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            if (this.f28853h) {
                return;
            }
            this.f28853h = true;
            m2382g();
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6972c
        public T poll() {
            return this.f28850e.poll();
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6971b
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.f28856k = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f28856k) {
                m2384e();
            } else {
                m2383f();
            }
        }
    }

    public C6995i(AbstractC6912h<T> abstractC6912h, AbstractC6915k abstractC6915k, boolean z, int i) {
        super(abstractC6912h);
        this.f28843b = abstractC6915k;
        this.f28844c = z;
        this.f28845d = i;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        AbstractC6915k abstractC6915k = this.f28843b;
        if (abstractC6915k instanceof C7043k) {
            this.f28815a.mo2376d(abstractC6914j);
            return;
        }
        this.f28815a.mo2376d(new RunnableC6996a(abstractC6914j, abstractC6915k.mo2317a(), this.f28844c, this.f28845d));
    }
}
