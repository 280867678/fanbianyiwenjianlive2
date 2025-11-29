package e.t.a.i.o0;

import f.a.m;
import f.a.r;
import f.a.y.b;
import io.reactivex.exceptions.CompositeException;
import retrofit2.Response;

/* compiled from: ResultObservable.java */
/* loaded from: classes2.dex */
public final class e<T> extends m<d<T>> {

    /* renamed from: b  reason: collision with root package name */
    public final m<Response<T>> f14052b;

    /* compiled from: ResultObservable.java */
    /* loaded from: classes2.dex */
    public static class a<R> implements r<Response<R>> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super d<R>> f14053b;

        public a(r<? super d<R>> rVar) {
            this.f14053b = rVar;
        }

        /* renamed from: a */
        public void onNext(Response<R> response) {
            this.f14053b.onNext(d.a(response));
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14053b.onComplete();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            try {
                this.f14053b.onNext(d.a(th));
                this.f14053b.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f14053b.onError(th2);
                } catch (Throwable th3) {
                    f.a.z.a.b(th3);
                    f.a.e0.a.b(new CompositeException(th2, th3));
                }
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            this.f14053b.onSubscribe(bVar);
        }
    }

    public e(m<Response<T>> mVar) {
        this.f14052b = mVar;
    }

    @Override // f.a.m
    public void b(r<? super d<T>> rVar) {
        this.f14052b.a(new a(rVar));
    }
}
