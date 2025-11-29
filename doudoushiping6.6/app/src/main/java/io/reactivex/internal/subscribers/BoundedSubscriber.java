package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.AbstractC18554f;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class BoundedSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<T>, AbstractC18554f, AbstractC20361d {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;
    final AbstractC17773g<? super T> onNext;
    final AbstractC17773g<? super AbstractC20361d> onSubscribe;

    public BoundedSubscriber(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17773g<? super AbstractC20361d> gVar3, int i) {
        this.onNext = gVar;
        this.onError = gVar2;
        this.onComplete = aVar;
        this.onSubscribe = gVar3;
        this.bufferSize = i;
        this.limit = i - (i >> 2);
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dVar.cancel();
                onError(th);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
                int i = this.consumed + 1;
                if (i == this.limit) {
                    this.consumed = 0;
                    get().request(this.limit);
                } else {
                    this.consumed = i;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (get() != SubscriptionHelper.CANCELLED) {
            lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                C17793a.m17090a(new CompositeException(th, th2));
            }
        } else {
            C17793a.m17090a(th);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (get() != SubscriptionHelper.CANCELLED) {
            lazySet(SubscriptionHelper.CANCELLED);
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
        cancel();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        get().request(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.observers.AbstractC18554f
    public boolean hasCustomOnError() {
        return this.onError != Functions.f56469f;
    }
}
