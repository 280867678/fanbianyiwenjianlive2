package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18541o<T>, AbstractC20361d {
    private static final long serialVersionUID = -8612022020200669122L;
    final AbstractC20360c<? super T> actual;
    final AtomicReference<AbstractC20361d> subscription = new AtomicReference<>();

    public SubscriberResourceWrapper(AbstractC20360c<? super T> cVar) {
        this.actual = cVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.setOnce(this.subscription, dVar)) {
            this.actual.onSubscribe(this);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        this.actual.onNext(t);
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        DisposableHelper.dispose(this);
        this.actual.onError(th);
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        DisposableHelper.dispose(this);
        this.actual.onComplete();
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.subscription.get().request(j);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        SubscriptionHelper.cancel(this.subscription);
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.subscription.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        dispose();
    }

    public void setResource(AbstractC17789b bVar) {
        DisposableHelper.set(this, bVar);
    }
}
