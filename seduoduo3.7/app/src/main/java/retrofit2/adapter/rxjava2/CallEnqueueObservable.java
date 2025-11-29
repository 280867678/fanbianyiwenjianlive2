package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes3.dex */
public final class CallEnqueueObservable<T> extends Observable<Response<T>> {

    /* renamed from: a */
    public final Call<T> f44625a;

    public CallEnqueueObservable(Call<T> call) {
        this.f44625a = call;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Response<T>> observer) {
        Call<T> clone = this.f44625a.clone();
        CallCallback callCallback = new CallCallback(clone, observer);
        observer.mo119a((Disposable) callCallback);
        if (!callCallback.mo123d()) {
            clone.mo232a(callCallback);
        }
    }

    /* loaded from: classes3.dex */
    private static final class CallCallback<T> implements Disposable, Callback<T> {

        /* renamed from: a */
        public final Call<?> f44626a;

        /* renamed from: b */
        public final Observer<? super Response<T>> f44627b;

        /* renamed from: c */
        public volatile boolean f44628c;

        /* renamed from: d */
        public boolean f44629d = false;

        public CallCallback(Call<?> call, Observer<? super Response<T>> observer) {
            this.f44626a = call;
            this.f44627b = observer;
        }

        @Override // retrofit2.Callback
        /* renamed from: a */
        public void mo125a(Call<T> call, Response<T> response) {
            if (!this.f44628c) {
                try {
                    this.f44627b.mo118a((Observer<? super Response<T>>) response);
                    if (!this.f44628c) {
                        this.f44629d = true;
                        this.f44627b.mo115c();
                    }
                } catch (Throwable th) {
                    if (this.f44629d) {
                        RxJavaPlugins.m4582b(th);
                    } else if (!this.f44628c) {
                        try {
                            this.f44627b.mo117a(th);
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            RxJavaPlugins.m4582b(new CompositeException(th, th2));
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f44628c;
        }

        @Override // retrofit2.Callback
        /* renamed from: a */
        public void mo126a(Call<T> call, Throwable th) {
            if (!call.mo235C()) {
                try {
                    this.f44627b.mo117a(th);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    RxJavaPlugins.m4582b(new CompositeException(th, th2));
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f44628c = true;
            this.f44626a.cancel();
        }
    }
}
