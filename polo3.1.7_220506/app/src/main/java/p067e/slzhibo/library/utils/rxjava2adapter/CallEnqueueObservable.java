package p067e.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.exceptions.CompositeException;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.p508z.Exceptions;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: e.t.a.i.o0.b */
/* loaded from: classes2.dex */
public final class CallEnqueueObservable<T> extends Observable<Response<T>> {

    /* renamed from: b */
    public final Call<T> f20295b;

    /* compiled from: CallEnqueueObservable.java */
    /* renamed from: e.t.a.i.o0.b$a */
    /* loaded from: classes2.dex */
    public static final class C6040a<T> implements Disposable, Callback<T> {

        /* renamed from: b */
        public final Call<?> f20296b;

        /* renamed from: c */
        public final Observer<? super Response<T>> f20297c;

        /* renamed from: d */
        public volatile boolean f20298d;

        /* renamed from: e */
        public boolean f20299e = false;

        public C6040a(Call<?> call, Observer<? super Response<T>> rVar) {
            this.f20296b = call;
            this.f20297c = rVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20298d = true;
            this.f20296b.cancel();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20298d;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th) {
            if (!call.isCanceled()) {
                try {
                    this.f20297c.onError(th);
                } catch (Throwable th2) {
                    Exceptions.m440b(th2);
                    RxJavaPlugins.m586b(new CompositeException(th, th2));
                }
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<T> call, Response<T> response) {
            if (!this.f20298d) {
                try {
                    this.f20297c.onNext(response);
                    if (!this.f20298d) {
                        this.f20299e = true;
                        this.f20297c.onComplete();
                    }
                } catch (Throwable th) {
                    Exceptions.m440b(th);
                    if (this.f20299e) {
                        RxJavaPlugins.m586b(th);
                    } else if (!this.f20298d) {
                        try {
                            this.f20297c.onError(th);
                        } catch (Throwable th2) {
                            Exceptions.m440b(th2);
                            RxJavaPlugins.m586b(new CompositeException(th, th2));
                        }
                    }
                }
            }
        }
    }

    public CallEnqueueObservable(Call<T> call) {
        this.f20295b = call;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Response<T>> rVar) {
        Call<T> clone = this.f20295b.clone();
        C6040a aVar = new C6040a(clone, rVar);
        rVar.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            clone.enqueue(aVar);
        }
    }
}
