package f.a.b0.e.b;

import f.a.a0.h;
import f.a.f;
import f.a.g;

/* compiled from: FlowableMap.java */
/* loaded from: classes2.dex */
public final class i<T, U> extends f.a.b0.e.b.a<T, U> {

    /* renamed from: d  reason: collision with root package name */
    public final h<? super T, ? extends U> f14327d;

    /* compiled from: FlowableMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends f.a.b0.h.a<T, U> {

        /* renamed from: g  reason: collision with root package name */
        public final h<? super T, ? extends U> f14328g;

        public a(f.a.b0.c.a<? super U> aVar, h<? super T, ? extends U> hVar) {
            super(aVar);
            this.f14328g = hVar;
        }

        @Override // f.a.b0.c.a
        public boolean a(T t) {
            if (this.f14485e) {
                return false;
            }
            try {
                Object apply = this.f14328g.apply(t);
                f.a.b0.b.b.a(apply, "The mapper function returned a null value.");
                return this.f14482b.a(apply);
            } catch (Throwable th) {
                a(th);
                return true;
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.f14485e) {
                if (this.f14486f != 0) {
                    this.f14482b.onNext(null);
                    return;
                }
                try {
                    Object apply = this.f14328g.apply(t);
                    f.a.b0.b.b.a(apply, "The mapper function returned a null value.");
                    this.f14482b.onNext(apply);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // f.a.b0.c.k
        public U poll() throws Exception {
            T poll = this.f14484d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f14328g.apply(poll);
            f.a.b0.b.b.a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    /* compiled from: FlowableMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends f.a.b0.h.b<T, U> {

        /* renamed from: g  reason: collision with root package name */
        public final h<? super T, ? extends U> f14329g;

        public b(h.b.b<? super U> bVar, h<? super T, ? extends U> hVar) {
            super(bVar);
            this.f14329g = hVar;
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.f14490e) {
                if (this.f14491f != 0) {
                    this.f14487b.onNext(null);
                    return;
                }
                try {
                    Object apply = this.f14329g.apply(t);
                    f.a.b0.b.b.a(apply, "The mapper function returned a null value.");
                    this.f14487b.onNext(apply);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // f.a.b0.c.k
        public U poll() throws Exception {
            T poll = this.f14489d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f14329g.apply(poll);
            f.a.b0.b.b.a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    public i(f<T> fVar, h<? super T, ? extends U> hVar) {
        super(fVar);
        this.f14327d = hVar;
    }

    @Override // f.a.f
    public void b(h.b.b<? super U> bVar) {
        if (bVar instanceof f.a.b0.c.a) {
            this.f14285c.a((g) new a((f.a.b0.c.a) bVar, this.f14327d));
        } else {
            this.f14285c.a((g) new b(bVar, this.f14327d));
        }
    }
}
