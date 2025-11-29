package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class AsyncProcessor<T> extends FlowableProcessor<T> {
    static final AsyncProcessor$AsyncSubscription[] EMPTY = new AsyncProcessor$AsyncSubscription[0];
    static final AsyncProcessor$AsyncSubscription[] TERMINATED = new AsyncProcessor$AsyncSubscription[0];
    Throwable error;
    final AtomicReference<AsyncProcessor$AsyncSubscription<T>[]> subscribers = new AtomicReference(EMPTY);
    T value;

    @CheckReturnValue
    @NonNull
    public static <T> AsyncProcessor<T> create() {
        return new AsyncProcessor();
    }

    AsyncProcessor() {
    }

    public void onSubscribe(Subscription subscription) {
        if (this.subscribers.get() == TERMINATED) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    public void onNext(T t) {
        ObjectHelper.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.subscribers.get() != TERMINATED) {
            this.value = t;
        }
    }

    public void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.subscribers.get();
        Object obj2 = TERMINATED;
        if (obj == obj2) {
            RxJavaPlugins.onError(th);
            return;
        }
        this.value = null;
        this.error = th;
        for (AsyncProcessor$AsyncSubscription onError : (AsyncProcessor$AsyncSubscription[]) this.subscribers.getAndSet(obj2)) {
            onError.onError(th);
        }
    }

    public void onComplete() {
        Object obj = this.subscribers.get();
        Object obj2 = TERMINATED;
        if (obj != obj2) {
            obj = this.value;
            AsyncProcessor$AsyncSubscription[] asyncProcessor$AsyncSubscriptionArr = (AsyncProcessor$AsyncSubscription[]) this.subscribers.getAndSet(obj2);
            int i = 0;
            if (obj == null) {
                int length = asyncProcessor$AsyncSubscriptionArr.length;
                while (i < length) {
                    asyncProcessor$AsyncSubscriptionArr[i].onComplete();
                    i++;
                }
            } else {
                int length2 = asyncProcessor$AsyncSubscriptionArr.length;
                while (i < length2) {
                    asyncProcessor$AsyncSubscriptionArr[i].complete(obj);
                    i++;
                }
            }
        }
    }

    public boolean hasSubscribers() {
        return ((AsyncProcessor$AsyncSubscription[]) this.subscribers.get()).length != 0;
    }

    public boolean hasThrowable() {
        return this.subscribers.get() == TERMINATED && this.error != null;
    }

    public boolean hasComplete() {
        return this.subscribers.get() == TERMINATED && this.error == null;
    }

    @Nullable
    public Throwable getThrowable() {
        return this.subscribers.get() == TERMINATED ? this.error : null;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription asyncProcessor$AsyncSubscription = new AsyncProcessor$AsyncSubscription(subscriber, this);
        subscriber.onSubscribe(asyncProcessor$AsyncSubscription);
        if (!add(asyncProcessor$AsyncSubscription)) {
            Throwable th = this.error;
            if (th != null) {
                subscriber.onError(th);
                return;
            }
            subscriber = this.value;
            if (subscriber != null) {
                asyncProcessor$AsyncSubscription.complete(subscriber);
            } else {
                asyncProcessor$AsyncSubscription.onComplete();
            }
        } else if (asyncProcessor$AsyncSubscription.isCancelled() != null) {
            remove(asyncProcessor$AsyncSubscription);
        }
    }

    boolean add(AsyncProcessor$AsyncSubscription<T> asyncProcessor$AsyncSubscription) {
        AsyncProcessor$AsyncSubscription[] asyncProcessor$AsyncSubscriptionArr;
        Object obj;
        do {
            asyncProcessor$AsyncSubscriptionArr = (AsyncProcessor$AsyncSubscription[]) this.subscribers.get();
            if (asyncProcessor$AsyncSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = asyncProcessor$AsyncSubscriptionArr.length;
            obj = new AsyncProcessor$AsyncSubscription[(length + 1)];
            System.arraycopy(asyncProcessor$AsyncSubscriptionArr, 0, obj, 0, length);
            obj[length] = asyncProcessor$AsyncSubscription;
        } while (!this.subscribers.compareAndSet(asyncProcessor$AsyncSubscriptionArr, obj));
        return true;
    }

    void remove(AsyncProcessor$AsyncSubscription<T> asyncProcessor$AsyncSubscription) {
        AsyncProcessor$AsyncSubscription[] asyncProcessor$AsyncSubscriptionArr;
        Object obj;
        do {
            asyncProcessor$AsyncSubscriptionArr = (AsyncProcessor$AsyncSubscription[]) this.subscribers.get();
            int length = asyncProcessor$AsyncSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (asyncProcessor$AsyncSubscriptionArr[i2] == asyncProcessor$AsyncSubscription) {
                        i = i2;
                        break;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        obj = EMPTY;
                    } else {
                        Object obj2 = new AsyncProcessor$AsyncSubscription[(length - 1)];
                        System.arraycopy(asyncProcessor$AsyncSubscriptionArr, 0, obj2, 0, i);
                        System.arraycopy(asyncProcessor$AsyncSubscriptionArr, i + 1, obj2, i, (length - i) - 1);
                        obj = obj2;
                    }
                } else {
                    return;
                }
            }
            return;
        } while (!this.subscribers.compareAndSet(asyncProcessor$AsyncSubscriptionArr, obj));
    }

    public boolean hasValue() {
        return this.subscribers.get() == TERMINATED && this.value != null;
    }

    @Nullable
    public T getValue() {
        return this.subscribers.get() == TERMINATED ? this.value : null;
    }

    @Deprecated
    public Object[] getValues() {
        if (getValue() == null) {
            return new Object[0];
        }
        return new Object[]{getValue()};
    }

    @Deprecated
    public T[] getValues(T[] tArr) {
        Object value = getValue();
        if (value == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = Arrays.copyOf(tArr, 1);
        }
        tArr[0] = value;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }
}
