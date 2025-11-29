package p067e.slzhibo.library.utils.rxjava2adapter;

import com.slzhibo.library.utils.rxjava2adapter.HttpException;
import io.reactivex.exceptions.CompositeException;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.p508z.Exceptions;
import retrofit2.Response;

/* renamed from: e.t.a.i.o0.a */
/* loaded from: classes2.dex */
public final class BodyObservable<T> extends Observable<T> {

    /* renamed from: b */
    public final Observable<Response<T>> f20292b;

    /* compiled from: BodyObservable.java */
    /* renamed from: e.t.a.i.o0.a$a */
    /* loaded from: classes2.dex */
    public static class C6039a<R> implements Observer<Response<R>> {

        /* renamed from: b */
        public final Observer<? super R> f20293b;

        /* renamed from: c */
        public boolean f20294c;

        public C6039a(Observer<? super R> rVar) {
            this.f20293b = rVar;
        }

        /* renamed from: a */
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.f20293b.onNext(response.body());
                return;
            }
            this.f20294c = true;
            HttpException httpException = new HttpException(response);
            try {
                this.f20293b.onError(httpException);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                RxJavaPlugins.m586b(new CompositeException(httpException, th));
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f20294c) {
                this.f20293b.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (!this.f20294c) {
                this.f20293b.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.m586b(assertionError);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            this.f20293b.onSubscribe(bVar);
        }
    }

    public BodyObservable(Observable<Response<T>> mVar) {
        this.f20292b = mVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20292b.mo118a(new C6039a(rVar));
    }
}
