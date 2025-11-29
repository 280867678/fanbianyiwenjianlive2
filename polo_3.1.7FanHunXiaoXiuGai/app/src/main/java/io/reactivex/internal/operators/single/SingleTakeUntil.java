package io.reactivex.internal.operators.single;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.Single;
import io1.reactivex.SingleObserver;
import io1.reactivex.SingleSource;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;
import org1.p534b.Publisher;

/* loaded from: classes2.dex */
public final class SingleTakeUntil<T, U> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f21238a;

    /* renamed from: b */
    public final Publisher<U> f21239b;

    /* loaded from: classes2.dex */
    public static final class TakeUntilMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
        public static final long serialVersionUID = -622603812305745221L;
        public final SingleObserver<? super T> downstream;
        public final TakeUntilOtherSubscriber other = new TakeUntilOtherSubscriber(this);

        public TakeUntilMainObserver(SingleObserver<? super T> uVar) {
            this.downstream = uVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.other.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // p481f.p482a.SingleObserver
        public void onError(Throwable th) {
            this.other.dispose();
            Disposable bVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper || getAndSet(disposableHelper) == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m586b(th);
            } else {
                this.downstream.onError(th);
            }
        }

        @Override // p481f.p482a.SingleObserver
        public void onSubscribe(Disposable bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // p481f.p482a.SingleObserver
        public void onSuccess(T t) {
            this.other.dispose();
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onSuccess(t);
            }
        }

        public void otherError(Throwable th) {
            Disposable andSet;
            Disposable bVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m586b(th);
                return;
            }
            if (andSet != null) {
                andSet.dispose();
            }
            this.downstream.onError(th);
        }
    }

    /* loaded from: classes2.dex */
    public static final class TakeUntilOtherSubscriber extends AtomicReference<AbstractC6273c> implements FlowableSubscriber<Object> {
        public static final long serialVersionUID = 5170026210238877381L;
        public final TakeUntilMainObserver<?> parent;

        public TakeUntilOtherSubscriber(TakeUntilMainObserver<?> takeUntilMainObserver) {
            this.parent = takeUntilMainObserver;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            AbstractC6273c cVar = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (cVar != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.otherError(new CancellationException());
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.otherError(new CancellationException());
            }
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            SubscriptionHelper.setOnce(this, cVar, RecyclerView.FOREVER_NS);
        }
    }

    public SingleTakeUntil(SingleSource<T> vVar, Publisher<U> aVar) {
        this.f21238a = vVar;
        this.f21239b = aVar;
    }

    @Override // p481f.p482a.Single
    /* renamed from: b */
    public void mo107b(SingleObserver<? super T> uVar) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(uVar);
        uVar.onSubscribe(takeUntilMainObserver);
        this.f21239b.mo158a(takeUntilMainObserver.other);
        this.f21238a.mo459a(takeUntilMainObserver);
    }
}
