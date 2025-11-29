package f.a.b0.e.d;

import f.a.a0.j;
import f.a.p;
import f.a.r;

/* compiled from: ObservableFilter.java */
/* loaded from: classes2.dex */
public final class h<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final j<? super T> f14359c;

    /* compiled from: ObservableFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends f.a.b0.d.a<T, T> {

        /* renamed from: g  reason: collision with root package name */
        public final j<? super T> f14360g;

        public a(r<? super T> rVar, j<? super T> jVar) {
            super(rVar);
            this.f14360g = jVar;
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (this.f14279f == 0) {
                try {
                    if (this.f14360g.test(t)) {
                        this.f14275b.onNext(t);
                    }
                } catch (Throwable th) {
                    a(th);
                }
            } else {
                this.f14275b.onNext(null);
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.f14277d.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f14360g.test(poll));
            return poll;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            return a(i2);
        }
    }

    public h(p<T> pVar, j<? super T> jVar) {
        super(pVar);
        this.f14359c = jVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(rVar, this.f14359c));
    }
}
