package rxc.internal.operators;

import java.util.concurrent.atomic.AtomicBoolean;
import rxc.AsyncEmitter;
import rxc.Completable;
import rxc.CompletableEmitter;
import rxc.CompletableSubscriber;
import rxc.Subscription;
import rxc.exceptions.Exceptions;
import rxc.functions.Action1;
import rxc.internal.operators.OnSubscribeFromEmitter;
import rxc.internal.subscriptions.SequentialSubscription;
import rxc.plugins.RxJavaHooks;

/* loaded from: classes6.dex */
public final class CompletableFromEmitter implements Completable.OnSubscribe {
    final Action1<CompletableEmitter> producer;

    public CompletableFromEmitter(Action1<CompletableEmitter> action1) {
        this.producer = action1;
    }

    public void call(CompletableSubscriber completableSubscriber) {
        FromEmitter fromEmitter = new FromEmitter(completableSubscriber);
        completableSubscriber.onSubscribe(fromEmitter);
        try {
            this.producer.call(fromEmitter);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            fromEmitter.onError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class FromEmitter extends AtomicBoolean implements CompletableEmitter, Subscription {
        private static final long serialVersionUID = 5539301318568668881L;
        final CompletableSubscriber actual;
        final SequentialSubscription resource = new SequentialSubscription();

        public FromEmitter(CompletableSubscriber completableSubscriber) {
            this.actual = completableSubscriber;
        }

        @Override // rxc.CompletableEmitter
        public void onCompleted() {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.onCompleted();
                } finally {
                    this.resource.unsubscribe();
                }
            }
        }

        @Override // rxc.CompletableEmitter
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.onError(th);
                } finally {
                    this.resource.unsubscribe();
                }
            } else {
                RxJavaHooks.onError(th);
            }
        }

        @Override // rxc.CompletableEmitter
        public void setSubscription(Subscription subscription) {
            this.resource.update(subscription);
        }

        @Override // rxc.CompletableEmitter
        public void setCancellation(AsyncEmitter.Cancellable cancellable) {
            setSubscription(new OnSubscribeFromEmitter.CancellableSubscription(cancellable));
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.resource.unsubscribe();
            }
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return get();
        }
    }
}
