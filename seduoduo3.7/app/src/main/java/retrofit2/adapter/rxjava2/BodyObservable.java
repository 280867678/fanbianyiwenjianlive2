package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* loaded from: classes3.dex */
public final class BodyObservable<T> extends Observable<T> {

    /* renamed from: a */
    public final Observable<Response<T>> f44622a;

    /* loaded from: classes3.dex */
    private static class BodyObserver<R> implements Observer<Response<R>> {

        /* renamed from: a */
        public final Observer<? super R> f44623a;

        /* renamed from: b */
        public boolean f44624b;

        public BodyObserver(Observer<? super R> observer) {
            this.f44623a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo118a(Object obj) {
            m127a((Response) ((Response) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f44624b) {
                this.f44623a.mo115c();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f44623a.mo119a(disposable);
        }

        /* renamed from: a */
        public void m127a(Response<R> response) {
            if (response.m170c()) {
                this.f44623a.mo118a((Observer<? super R>) response.m174a());
                return;
            }
            this.f44624b = true;
            HttpException httpException = new HttpException(response);
            try {
                this.f44623a.mo117a((Throwable) httpException);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(new CompositeException(httpException, th));
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f44624b) {
                this.f44623a.mo117a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.m4582b(assertionError);
        }
    }

    public BodyObservable(Observable<Response<T>> observable) {
        this.f44622a = observable;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f44622a.mo4970a(new BodyObserver(observer));
    }
}
