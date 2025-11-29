package rxc.observers;

import rxc.Observer;
import rxc.Subscriber;
import rxc.exceptions.OnErrorNotImplementedException;
import rxc.functions.Action0;
import rxc.functions.Action1;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class Subscribers {
    private Subscribers() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <T> Subscriber<T> empty() {
        return from(Observers.empty());
    }

    public static <T> Subscriber<T> from(final Observer<? super T> observer) {
        return new Subscriber<T>() { // from class: rxc.observers.Subscribers.1
            @Override // rxc.Observer
            public void onCompleted() {
                Observer.this.onCompleted();
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                Observer.this.onError(th);
            }

            @Override // rxc.Observer
            public void onNext(T t) {
                Observer.this.onNext(t);
            }
        };
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1) {
        if (action1 != null) {
            return new Subscriber<T>() { // from class: rxc.observers.Subscribers.2
                @Override // rxc.Observer
                public final void onCompleted() {
                }

                @Override // rxc.Observer
                public final void onError(Throwable th) {
                    throw new OnErrorNotImplementedException(th);
                }

                @Override // rxc.Observer
                public final void onNext(T t) {
                    Action1.this.call(t);
                }
            };
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("4D70965382E8618767CA2BC3C2DFE5330FC3732D73288545"));
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1, final Action1<Throwable> action12) {
        if (action1 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4D70965382E8618767CA2BC3C2DFE5330FC3732D73288545"));
        } else if (action12 != null) {
            return new Subscriber<T>() { // from class: rxc.observers.Subscribers.3
                @Override // rxc.Observer
                public final void onCompleted() {
                }

                @Override // rxc.Observer
                public final void onError(Throwable th) {
                    Action1.this.call(th);
                }

                @Override // rxc.Observer
                public final void onNext(T t) {
                    action1.call(t);
                }
            };
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("DA6A85337BD4146CB6C2EA637E2A874D2431F9C93BACB0C3"));
        }
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1, final Action1<Throwable> action12, final Action0 action0) {
        if (action1 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4D70965382E8618767CA2BC3C2DFE5330FC3732D73288545"));
        } else if (action12 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("DA6A85337BD4146CB6C2EA637E2A874D2431F9C93BACB0C3"));
        } else if (action0 != null) {
            return new Subscriber<T>() { // from class: rxc.observers.Subscribers.4
                @Override // rxc.Observer
                public final void onCompleted() {
                    Action0.this.call();
                }

                @Override // rxc.Observer
                public final void onError(Throwable th) {
                    action12.call(th);
                }

                @Override // rxc.Observer
                public final void onNext(T t) {
                    action1.call(t);
                }
            };
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("9A540E28B456DD93983A817AE80F3163DC1EC8E57EE83AB9BD3CC753B7507EC1"));
        }
    }

    public static <T> Subscriber<T> wrap(final Subscriber<? super T> subscriber) {
        return new Subscriber<T>(subscriber) { // from class: rxc.observers.Subscribers.5
            @Override // rxc.Observer
            public void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rxc.Observer
            public void onNext(T t) {
                subscriber.onNext(t);
            }
        };
    }
}
