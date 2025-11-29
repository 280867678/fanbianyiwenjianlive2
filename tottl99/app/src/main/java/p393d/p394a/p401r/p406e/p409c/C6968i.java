package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p404c.AbstractC6943a;
import p393d.p394a.p401r.p404c.AbstractC6945c;
import p393d.p394a.p401r.p405d.AbstractC6947b;
import p393d.p394a.p401r.p410f.C6995a;
import p393d.p394a.p401r.p411g.C7016k;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.e.c.i */
/* loaded from: classes2.dex */
public final class C6968i<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final AbstractC6888k f25994b;

    /* renamed from: c */
    final boolean f25995c;

    /* renamed from: d */
    final int f25996d;

    /* renamed from: d.a.r.e.c.i$a */
    /* loaded from: classes2.dex */
    static final class RunnableC6969a<T> extends AbstractC6947b<T> implements AbstractC6887j<T>, Runnable {

        /* renamed from: a */
        final AbstractC6887j<? super T> f25997a;

        /* renamed from: b */
        final AbstractC6888k.AbstractC6890b f25998b;

        /* renamed from: c */
        final boolean f25999c;

        /* renamed from: d */
        final int f26000d;

        /* renamed from: e */
        AbstractC6945c<T> f26001e;

        /* renamed from: f */
        AbstractC6901b f26002f;

        /* renamed from: g */
        Throwable f26003g;

        /* renamed from: h */
        volatile boolean f26004h;

        /* renamed from: i */
        volatile boolean f26005i;

        /* renamed from: j */
        int f26006j;

        /* renamed from: k */
        boolean f26007k;

        RunnableC6969a(AbstractC6887j<? super T> abstractC6887j, AbstractC6888k.AbstractC6890b abstractC6890b, boolean z, int i) {
            this.f25997a = abstractC6887j;
            this.f25998b = abstractC6890b;
            this.f25999c = z;
            this.f26000d = i;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            if (this.f26004h) {
                C7034a.m30179p(th);
                return;
            }
            this.f26003g = th;
            this.f26004h = true;
            mo24684g();
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            if (EnumC6922b.validate(this.f26002f, abstractC6901b)) {
                this.f26002f = abstractC6901b;
                if (abstractC6901b instanceof AbstractC6943a) {
                    AbstractC6943a abstractC6943a = (AbstractC6943a) abstractC6901b;
                    int requestFusion = abstractC6943a.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f26006j = requestFusion;
                        this.f26001e = abstractC6943a;
                        this.f26004h = true;
                        this.f25997a.mo10573b(this);
                        mo24684g();
                        return;
                    } else if (requestFusion == 2) {
                        this.f26006j = requestFusion;
                        this.f26001e = abstractC6943a;
                        this.f25997a.mo10573b(this);
                        return;
                    }
                }
                this.f26001e = new C6995a(this.f26000d);
                this.f25997a.mo10573b(this);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            if (this.f26004h) {
                return;
            }
            if (this.f26006j != 2) {
                this.f26001e.offer(t);
            }
            mo24684g();
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6945c
        public void clear() {
            this.f26001e.clear();
        }

        /* renamed from: d */
        boolean mo24681d(boolean z, boolean z2, AbstractC6887j<? super T> abstractC6887j) {
            if (this.f26005i) {
                this.f26001e.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f26003g;
                if (this.f25999c) {
                    if (!z2) {
                        return false;
                    }
                    this.f26005i = true;
                    if (th != null) {
                        abstractC6887j.mo10572a(th);
                    } else {
                        abstractC6887j.onComplete();
                    }
                    this.f25998b.dispose();
                    return true;
                } else if (th != null) {
                    this.f26005i = true;
                    this.f26001e.clear();
                    abstractC6887j.mo10572a(th);
                    this.f25998b.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.f26005i = true;
                    abstractC6887j.onComplete();
                    this.f25998b.dispose();
                    return true;
                }
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (!this.f26005i) {
                this.f26005i = true;
                this.f26002f.dispose();
                this.f25998b.dispose();
                if (this.f26007k || getAndIncrement() != 0) {
                    return;
                }
                this.f26001e.clear();
            }
        }

        /* renamed from: e */
        void mo24682e() {
            int i = 1;
            while (!this.f26005i) {
                boolean z = this.f26004h;
                Throwable th = this.f26003g;
                if (this.f25999c || !z || th == null) {
                    this.f25997a.mo10574c(null);
                    if (z) {
                        this.f26005i = true;
                        Throwable th2 = this.f26003g;
                        if (th2 != null) {
                            this.f25997a.mo10572a(th2);
                        } else {
                            this.f25997a.onComplete();
                        }
                    } else {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                } else {
                    this.f26005i = true;
                    this.f25997a.mo10572a(this.f26003g);
                }
                this.f25998b.dispose();
                return;
            }
        }

        /* renamed from: f */
        void mo24683f() {
            AbstractC6945c<T> abstractC6945c = this.f26001e;
            AbstractC6887j<? super T> abstractC6887j = this.f25997a;
            int i = 1;
            while (!mo24681d(this.f26004h, abstractC6945c.isEmpty(), abstractC6887j)) {
                while (true) {
                    boolean z = this.f26004h;
                    try {
                        Object obj = (T) abstractC6945c.poll();
                        boolean z2 = obj == null;
                        if (mo24681d(z, z2, abstractC6887j)) {
                            return;
                        }
                        if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            abstractC6887j.mo10574c(obj);
                        }
                    } catch (Throwable th) {
                        C6910b.m29955b(th);
                        this.f26005i = true;
                        this.f26002f.dispose();
                        abstractC6945c.clear();
                        abstractC6887j.mo10572a(th);
                        this.f25998b.dispose();
                        return;
                    }
                }
            }
        }

        /* renamed from: g */
        void mo24684g() {
            if (getAndIncrement() == 0) {
                this.f25998b.mo24620b(this);
            }
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6945c
        public boolean isEmpty() {
            return this.f26001e.isEmpty();
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            if (this.f26004h) {
                return;
            }
            this.f26004h = true;
            mo24684g();
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6945c
        public T poll() {
            return this.f26001e.poll();
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6944b
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.f26007k = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26007k) {
                mo24682e();
            } else {
                mo24683f();
            }
        }
    }

    public C6968i(AbstractC6885h<T> abstractC6885h, AbstractC6888k abstractC6888k, boolean z, int i) {
        super(abstractC6885h);
        this.f25994b = abstractC6888k;
        this.f25995c = z;
        this.f25996d = i;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        AbstractC6888k abstractC6888k = this.f25994b;
        if (abstractC6888k instanceof C7016k) {
            this.f25966a.mo24598d(abstractC6887j);
            return;
        }
        this.f25966a.mo24598d(new RunnableC6969a(abstractC6887j, abstractC6888k.mo24614a(), this.f25995c, this.f25996d));
    }
}
