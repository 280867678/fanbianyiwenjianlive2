package p067e.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.exceptions.CompositeException;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.p508z.Exceptions;
import retrofit2.Call;
import retrofit2.Response;

/* renamed from: e.t.a.i.o0.c */
/* loaded from: classes2.dex */
public final class CallExecuteObservable<T> extends Observable<Response<T>> {

    /* renamed from: b */
    public final Call<T> f20300b;

    /* compiled from: CallExecuteObservable.java */
    /* renamed from: e.t.a.i.o0.c$a */
    /* loaded from: classes2.dex */
    public static final class C6041a implements Disposable {

        /* renamed from: b */
        public final Call<?> f20301b;

        /* renamed from: c */
        public volatile boolean f20302c;

        public C6041a(Call<?> call) {
            this.f20301b = call;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20302c = true;
            this.f20301b.cancel();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20302c;
        }
    }

    public CallExecuteObservable(Call<T> call) {
        this.f20300b = call;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Response<T>> rVar) {
        boolean z;
        Throwable th;
        Call<T> clone = this.f20300b.clone();
        C6041a aVar = new C6041a(clone);
        rVar.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            try {
                Response<T> execute = clone.execute();
                if (!aVar.isDisposed()) {
                    rVar.onNext(execute);
                }
                if (!aVar.isDisposed()) {
                    try {
                        rVar.onComplete();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        Exceptions.m440b(th);
                        if (z) {
                            RxJavaPlugins.m586b(th);
                        } else if (!aVar.isDisposed()) {
                            try {
                                rVar.onError(th);
                            } catch (Throwable th3) {
                                Exceptions.m440b(th3);
                                RxJavaPlugins.m586b(new CompositeException(th, th3));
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
