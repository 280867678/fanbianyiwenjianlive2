package p067e.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.exceptions.CompositeException;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.p508z.Exceptions;
import retrofit2.Response;

/* renamed from: e.t.a.i.o0.e */
/* loaded from: classes2.dex */
public final class ResultObservable<T> extends Observable<C6042d<T>> {

    /* renamed from: b */
    public final Observable<Response<T>> f20303b;

    /* compiled from: ResultObservable.java */
    /* renamed from: e.t.a.i.o0.e$a */
    /* loaded from: classes2.dex */
    public static class C6043a<R> implements Observer<Response<R>> {

        /* renamed from: b */
        public final Observer<? super C6042d<R>> f20304b;

        public C6043a(Observer<? super C6042d<R>> rVar) {
            this.f20304b = rVar;
        }

        /* renamed from: a */
        public void onNext(Response<R> response) {
            this.f20304b.onNext(C6042d.m1152a(response));
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20304b.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            try {
                this.f20304b.onNext(C6042d.m1153a(th));
                this.f20304b.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f20304b.onError(th2);
                } catch (Throwable th3) {
                    Exceptions.m440b(th3);
                    RxJavaPlugins.m586b(new CompositeException(th2, th3));
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            this.f20304b.onSubscribe(bVar);
        }
    }

    public ResultObservable(Observable<Response<T>> mVar) {
        this.f20303b = mVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super C6042d<T>> rVar) {
        this.f20303b.mo118a(new C6043a(rVar));
    }
}
