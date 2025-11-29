package f.a.b0.e.b;

import f.a.a0.j;
import f.a.b0.c.h;
import f.a.g;

/* compiled from: FlowableFilter.java */
/* loaded from: classes2.dex */
public final class f<T> extends f.a.b0.e.b.a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final j<? super T> f14320d;

    /* compiled from: FlowableFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends f.a.b0.h.a<T, T> {

        /* renamed from: g  reason: collision with root package name */
        public final j<? super T> f14321g;

        public a(f.a.b0.c.a<? super T> aVar, j<? super T> jVar) {
            super(aVar);
            this.f14321g = jVar;
        }

        @Override // f.a.b0.c.a
        public boolean a(T t) {
            if (this.f14485e) {
                return false;
            }
            if (this.f14486f != 0) {
                return this.f14482b.a(null);
            }
            try {
                return this.f14321g.test(t) && this.f14482b.a(t);
            } catch (Throwable th) {
                a(th);
                return true;
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!a((a<T>) t)) {
                this.f14483c.request(1L);
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            h<T> hVar = this.f14484d;
            j<? super T> jVar = this.f14321g;
            while (true) {
                T poll = hVar.poll();
                if (poll == null) {
                    return null;
                }
                if (jVar.test(poll)) {
                    return poll;
                }
                if (this.f14486f == 2) {
                    hVar.request(1L);
                }
            }
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    /* compiled from: FlowableFilter.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends f.a.b0.h.b<T, T> implements f.a.b0.c.a<T> {

        /* renamed from: g  reason: collision with root package name */
        public final j<? super T> f14322g;

        public b(h.b.b<? super T> bVar, j<? super T> jVar) {
            super(bVar);
            this.f14322g = jVar;
        }

        @Override // f.a.b0.c.a
        public boolean a(T t) {
            if (this.f14490e) {
                return false;
            }
            if (this.f14491f != 0) {
                this.f14487b.onNext(null);
                return true;
            }
            try {
                boolean test = this.f14322g.test(t);
                if (test) {
                    this.f14487b.onNext(t);
                }
                return test;
            } catch (Throwable th) {
                a(th);
                return true;
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!a((b<T>) t)) {
                this.f14488c.request(1L);
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            h<T> hVar = this.f14489d;
            j<? super T> jVar = this.f14322g;
            while (true) {
                T poll = hVar.poll();
                if (poll == null) {
                    return null;
                }
                if (jVar.test(poll)) {
                    return poll;
                }
                if (this.f14491f == 2) {
                    hVar.request(1L);
                }
            }
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    public f(f.a.f<T> fVar, j<? super T> jVar) {
        super(fVar);
        this.f14320d = jVar;
    }

    @Override // f.a.f
    public void b(h.b.b<? super T> bVar) {
        if (bVar instanceof f.a.b0.c.a) {
            this.f14285c.a((g) new a((f.a.b0.c.a) bVar, this.f14320d));
        } else {
            this.f14285c.a((g) new b(bVar, this.f14320d));
        }
    }
}
