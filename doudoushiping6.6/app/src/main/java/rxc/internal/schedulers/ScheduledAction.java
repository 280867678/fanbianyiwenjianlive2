package rxc.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rxc.Subscription;
import rxc.exceptions.OnErrorNotImplementedException;
import rxc.functions.Action0;
import rxc.internal.operators.CryptoBox;
import rxc.internal.util.SubscriptionList;
import rxc.plugins.RxJavaHooks;
import rxc.subscriptions.CompositeSubscription;

/* loaded from: classes6.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, Subscription {
    private static final long serialVersionUID = -3962399486978279857L;
    final Action0 action;
    final SubscriptionList cancel;

    public ScheduledAction(Action0 action0) {
        this.action = action0;
        this.cancel = new SubscriptionList();
    }

    public ScheduledAction(Action0 action0, CompositeSubscription compositeSubscription) {
        this.action = action0;
        this.cancel = new SubscriptionList(new Remover(this, compositeSubscription));
    }

    public ScheduledAction(Action0 action0, SubscriptionList subscriptionList) {
        this.action = action0;
        this.cancel = new SubscriptionList(new Remover2(this, subscriptionList));
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                lazySet(Thread.currentThread());
                this.action.call();
            } catch (OnErrorNotImplementedException e) {
                signalError(new IllegalStateException(CryptoBox.decrypt("09C834454C4204D516BA487FAE44867BAE55B8F0BB9ECD0C8D3BB2E1587431A74C4413F10776174122D6EE4BEEFEFDD6EE9D116466951D5686F81E4EA11AFBE0312EFC0C4122EAB6"), e));
            } catch (Throwable th) {
                signalError(new IllegalStateException(CryptoBox.decrypt("50624D749A4361358D51EEF0D63D8049C5E5454046137A4D1A4991C80E3FE4803B2931220285D13CD3F6B8B234CC5C508B21842FFD0F4B74"), th));
            }
        } finally {
            unsubscribe();
        }
    }

    void signalError(Throwable th) {
        RxJavaHooks.onError(th);
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return this.cancel.isUnsubscribed();
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
        if (!this.cancel.isUnsubscribed()) {
            this.cancel.unsubscribe();
        }
    }

    public void add(Subscription subscription) {
        this.cancel.add(subscription);
    }

    public void add(Future<?> future) {
        this.cancel.add(new FutureCompleter(future));
    }

    public void addParent(CompositeSubscription compositeSubscription) {
        this.cancel.add(new Remover(this, compositeSubscription));
    }

    public void addParent(SubscriptionList subscriptionList) {
        this.cancel.add(new Remover2(this, subscriptionList));
    }

    /* loaded from: classes6.dex */
    final class FutureCompleter implements Subscription {

        /* renamed from: f */
        private final Future<?> f67629f;

        FutureCompleter(Future<?> future) {
            this.f67629f = future;
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            if (ScheduledAction.this.get() != Thread.currentThread()) {
                this.f67629f.cancel(true);
            } else {
                this.f67629f.cancel(false);
            }
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return this.f67629f.isCancelled();
        }
    }

    /* loaded from: classes6.dex */
    final class Remover extends AtomicBoolean implements Subscription {
        private static final long serialVersionUID = 247232374289553518L;
        final CompositeSubscription parent;

        /* renamed from: s */
        final ScheduledAction f67630s;

        public Remover(ScheduledAction scheduledAction, CompositeSubscription compositeSubscription) {
            this.f67630s = scheduledAction;
            this.parent = compositeSubscription;
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return this.f67630s.isUnsubscribed();
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.remove(this.f67630s);
            }
        }
    }

    /* loaded from: classes6.dex */
    final class Remover2 extends AtomicBoolean implements Subscription {
        private static final long serialVersionUID = 247232374289553518L;
        final SubscriptionList parent;

        /* renamed from: s */
        final ScheduledAction f67631s;

        public Remover2(ScheduledAction scheduledAction, SubscriptionList subscriptionList) {
            this.f67631s = scheduledAction;
            this.parent = subscriptionList;
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return this.f67631s.isUnsubscribed();
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.remove(this.f67631s);
            }
        }
    }
}
