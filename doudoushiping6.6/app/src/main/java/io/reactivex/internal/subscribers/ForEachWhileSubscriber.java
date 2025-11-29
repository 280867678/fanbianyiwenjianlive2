package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<T> {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;
    final AbstractC17784r<? super T> onNext;

    public ForEachWhileSubscriber(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar, AbstractC17767a aVar) {
        this.onNext = rVar;
        this.onError = gVar;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.done) {
            try {
                if (!this.onNext.test(t)) {
                    dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dispose();
                onError(th);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (this.done) {
            C17793a.m17090a(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(th, th2));
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.done) {
            this.done = true;
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return SubscriptionHelper.isCancelled(get());
    }
}
