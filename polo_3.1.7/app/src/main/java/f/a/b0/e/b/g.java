package f.a.b0.e.b;

import f.a.f;
import f.a.m;
import f.a.r;
import h.b.b;
import h.b.c;

/* compiled from: FlowableFromObservable.java */
/* loaded from: classes2.dex */
public final class g<T> extends f<T> {

    /* renamed from: c  reason: collision with root package name */
    public final m<T> f14323c;

    /* compiled from: FlowableFromObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, c {

        /* renamed from: b  reason: collision with root package name */
        public final b<? super T> f14324b;

        /* renamed from: c  reason: collision with root package name */
        public f.a.y.b f14325c;

        public a(b<? super T> bVar) {
            this.f14324b = bVar;
        }

        @Override // h.b.c
        public void cancel() {
            this.f14325c.dispose();
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14324b.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14324b.onError(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.f14324b.onNext(t);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            this.f14325c = bVar;
            this.f14324b.onSubscribe(this);
        }

        @Override // h.b.c
        public void request(long j) {
        }
    }

    public g(m<T> mVar) {
        this.f14323c = mVar;
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        this.f14323c.a((r) new a(bVar));
    }
}
