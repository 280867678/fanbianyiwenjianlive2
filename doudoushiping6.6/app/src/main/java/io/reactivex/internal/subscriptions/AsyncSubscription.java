package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class AsyncSubscription extends AtomicLong implements AbstractC17789b, AbstractC20361d {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<AbstractC20361d> actual;
    final AtomicReference<AbstractC17789b> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    public AsyncSubscription(AbstractC17789b bVar) {
        this();
        this.resource.lazySet(bVar);
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.actual, this, j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean setResource(AbstractC17789b bVar) {
        return DisposableHelper.set(this.resource, bVar);
    }

    public boolean replaceResource(AbstractC17789b bVar) {
        return DisposableHelper.replace(this.resource, bVar);
    }

    public void setSubscription(AbstractC20361d dVar) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, dVar);
    }
}
