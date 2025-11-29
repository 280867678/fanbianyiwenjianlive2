package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p489e.p493d.AbstractObservableWithUpstream;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class ObservableSubscribeOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final AbstractC6211s f21218c;

    /* loaded from: classes2.dex */
    public static final class SubscribeOnObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
        public static final long serialVersionUID = 8094547886072529208L;
        public final Observer<? super T> downstream;
        public final AtomicReference<Disposable> upstream = new AtomicReference<>();

        public SubscribeOnObserver(Observer<? super T> rVar) {
            this.downstream = rVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        public void setDisposable(Disposable bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableSubscribeOn$a */
    /* loaded from: classes2.dex */
    public final class RunnableC6353a implements Runnable {

        /* renamed from: b */
        public final SubscribeOnObserver<T> f21219b;

        public RunnableC6353a(SubscribeOnObserver<T> subscribeOnObserver) {
            this.f21219b = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.f20595b.mo118a(this.f21219b);
        }
    }

    public ObservableSubscribeOn(ObservableSource<T> pVar, AbstractC6211s sVar) {
        super(pVar);
        this.f21218c = sVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(rVar);
        rVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.setDisposable(this.f21218c.mo467a(new RunnableC6353a(subscribeOnObserver)));
    }
}
