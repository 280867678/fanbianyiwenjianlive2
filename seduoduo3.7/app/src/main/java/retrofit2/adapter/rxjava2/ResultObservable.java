package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* loaded from: classes3.dex */
public final class ResultObservable<T> extends Observable<Result<T>> {

    /* renamed from: a */
    public final Observable<Response<T>> f44635a;

    /* loaded from: classes3.dex */
    private static class ResultObserver<R> implements Observer<Response<R>> {

        /* renamed from: a */
        public final Observer<? super Result<R>> f44636a;

        public ResultObserver(Observer<? super Result<R>> observer) {
            this.f44636a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo118a(Object obj) {
            m116a((Response) ((Response) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f44636a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f44636a.mo119a(disposable);
        }

        /* renamed from: a */
        public void m116a(Response<R> response) {
            this.f44636a.mo118a((Observer<? super Result<R>>) Result.m121a(response));
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            try {
                this.f44636a.mo118a((Observer<? super Result<R>>) Result.m122a(th));
                this.f44636a.mo115c();
            } catch (Throwable th2) {
                try {
                    this.f44636a.mo117a(th2);
                } catch (Throwable th3) {
                    Exceptions.m5628b(th3);
                    RxJavaPlugins.m4582b(new CompositeException(th2, th3));
                }
            }
        }
    }

    public ResultObservable(Observable<Response<T>> observable) {
        this.f44635a = observable;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Result<T>> observer) {
        this.f44635a.mo4970a(new ResultObserver(observer));
    }
}
