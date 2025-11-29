package rxc.internal.operators;

import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.Single;
import rxc.SingleSubscriber;
import rxc.Subscription;
import rxc.exceptions.Exceptions;
import rxc.functions.FuncN;
import rxc.plugins.RxJavaHooks;
import rxc.subscriptions.CompositeSubscription;

/* loaded from: classes6.dex */
public final class SingleOperatorZip {
    private SingleOperatorZip() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <T, R> Single<R> zip(final Single<? extends T>[] singleArr, final FuncN<? extends R> funcN) {
        return Single.create(new Single.OnSubscribe<R>() { // from class: rxc.internal.operators.SingleOperatorZip.1
            public void call(final SingleSubscriber<? super R> singleSubscriber) {
                Single[] singleArr2 = singleArr;
                if (singleArr2.length == 0) {
                    singleSubscriber.onError(new NoSuchElementException("Can't zip 0 Singles."));
                    return;
                }
                final AtomicInteger atomicInteger = new AtomicInteger(singleArr2.length);
                final AtomicBoolean atomicBoolean = new AtomicBoolean();
                final Object[] objArr = new Object[singleArr.length];
                CompositeSubscription compositeSubscription = new CompositeSubscription();
                singleSubscriber.add(compositeSubscription);
                for (int i = 0; i < singleArr.length && !compositeSubscription.isUnsubscribed() && !atomicBoolean.get(); i++) {
                    final int i2 = i;
                    Subscription subscription = new SingleSubscriber<T>() { // from class: rxc.internal.operators.SingleOperatorZip.1.1
                        @Override // rxc.SingleSubscriber
                        public void onSuccess(T t) {
                            objArr[i2] = t;
                            if (atomicInteger.decrementAndGet() == 0) {
                                try {
                                    singleSubscriber.onSuccess(funcN.call(objArr));
                                } catch (Throwable th) {
                                    Exceptions.throwIfFatal(th);
                                    onError(th);
                                }
                            }
                        }

                        @Override // rxc.SingleSubscriber
                        public void onError(Throwable th) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                singleSubscriber.onError(th);
                            } else {
                                RxJavaHooks.onError(th);
                            }
                        }
                    };
                    compositeSubscription.add(subscription);
                    if (!compositeSubscription.isUnsubscribed() && !atomicBoolean.get()) {
                        singleArr[i].subscribe((SingleSubscriber) subscription);
                    } else {
                        return;
                    }
                }
            }
        });
    }
}
