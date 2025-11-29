package p471rx.observers;

import p471rx.CompletableSubscriber;
import p471rx.Subscription;
import p471rx.exceptions.CompositeException;
import p471rx.exceptions.Exceptions;
import p471rx.exceptions.OnCompletedFailedException;
import p471rx.exceptions.OnErrorFailedException;
import p471rx.plugins.RxJavaHooks;

/* renamed from: rx.observers.SafeCompletableSubscriber */
/* loaded from: classes2.dex */
public final class SafeCompletableSubscriber implements CompletableSubscriber, Subscription {
    final CompletableSubscriber actual;
    boolean done;

    /* renamed from: s */
    Subscription f26459s;

    public SafeCompletableSubscriber(CompletableSubscriber completableSubscriber) {
        this.actual = completableSubscriber;
    }

    @Override // p471rx.CompletableSubscriber
    public void onCompleted() {
        if (!this.done) {
            this.done = true;
            try {
                this.actual.onCompleted();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                throw new OnCompletedFailedException(th);
            }
        }
    }

    @Override // p471rx.CompletableSubscriber
    public void onError(Throwable th) {
        RxJavaHooks.onError(th);
        if (!this.done) {
            this.done = true;
            try {
                this.actual.onError(th);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                throw new OnErrorFailedException(new CompositeException(th, th2));
            }
        }
    }

    @Override // p471rx.CompletableSubscriber
    public void onSubscribe(Subscription subscription) {
        this.f26459s = subscription;
        try {
            this.actual.onSubscribe(this);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            subscription.unsubscribe();
            onError(th);
        }
    }

    @Override // p471rx.Subscription
    public void unsubscribe() {
        this.f26459s.unsubscribe();
    }

    @Override // p471rx.Subscription
    public boolean isUnsubscribed() {
        return this.done || this.f26459s.isUnsubscribed();
    }
}
