package f.a.b0.e.d;

import f.a.a0.h;
import f.a.b0.b.b;
import f.a.r;

/* compiled from: ObservableMap.java */
/* loaded from: classes2.dex */
public final class p<T, U> extends f.a.b0.e.d.a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    public final h<? super T, ? extends U> f14378c;

    /* compiled from: ObservableMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends f.a.b0.d.a<T, U> {

        /* renamed from: g  reason: collision with root package name */
        public final h<? super T, ? extends U> f14379g;

        public a(r<? super U> rVar, h<? super T, ? extends U> hVar) {
            super(rVar);
            this.f14379g = hVar;
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14278e) {
                if (this.f14279f != 0) {
                    this.f14275b.onNext(null);
                    return;
                }
                try {
                    Object apply = this.f14379g.apply(t);
                    b.a(apply, "The mapper function returned a null value.");
                    this.f14275b.onNext(apply);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // f.a.b0.c.k
        public U poll() throws Exception {
            T poll = this.f14277d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f14379g.apply(poll);
            b.a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    public p(f.a.p<T> pVar, h<? super T, ? extends U> hVar) {
        super(pVar);
        this.f14378c = hVar;
    }

    @Override // f.a.m
    public void b(r<? super U> rVar) {
        this.f14330b.a(new a(rVar, this.f14378c));
    }
}
