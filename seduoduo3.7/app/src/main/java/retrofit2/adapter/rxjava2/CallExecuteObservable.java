package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

/* loaded from: classes3.dex */
public final class CallExecuteObservable<T> extends Observable<Response<T>> {

    /* renamed from: a */
    public final Call<T> f44630a;

    /* loaded from: classes3.dex */
    private static final class CallDisposable implements Disposable {

        /* renamed from: a */
        public final Call<?> f44631a;

        /* renamed from: b */
        public volatile boolean f44632b;

        public CallDisposable(Call<?> call) {
            this.f44631a = call;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f44632b = true;
            this.f44631a.cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f44632b;
        }
    }

    public CallExecuteObservable(Call<T> call) {
        this.f44630a = call;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Response<T>> observer) {
        boolean z;
        Throwable th;
        Call<T> clone = this.f44630a.clone();
        CallDisposable callDisposable = new CallDisposable(clone);
        observer.mo119a((Disposable) callDisposable);
        if (!callDisposable.mo123d()) {
            try {
                Response<T> execute = clone.execute();
                if (!callDisposable.mo123d()) {
                    observer.mo118a((Observer<? super Response<T>>) execute);
                }
                if (!callDisposable.mo123d()) {
                    try {
                        observer.mo115c();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        Exceptions.m5628b(th);
                        if (z) {
                            RxJavaPlugins.m4582b(th);
                        } else if (!callDisposable.mo123d()) {
                            try {
                                observer.mo117a(th);
                            } catch (Throwable th3) {
                                Exceptions.m5628b(th3);
                                RxJavaPlugins.m4582b(new CompositeException(th, th3));
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
    }
}
