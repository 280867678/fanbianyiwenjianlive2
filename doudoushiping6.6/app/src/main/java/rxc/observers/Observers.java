package rxc.observers;

import rxc.Observer;
import rxc.exceptions.OnErrorNotImplementedException;
import rxc.functions.Action0;
import rxc.functions.Action1;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class Observers {
    private static final Observer<Object> EMPTY = new Observer<Object>() { // from class: rxc.observers.Observers.1
        @Override // rxc.Observer
        public final void onCompleted() {
        }

        @Override // rxc.Observer
        public final void onNext(Object obj) {
        }

        @Override // rxc.Observer
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };

    private Observers() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <T> Observer<T> empty() {
        return (Observer<T>) EMPTY;
    }

    public static <T> Observer<T> create(final Action1<? super T> action1) {
        if (action1 != null) {
            return new Observer<T>() { // from class: rxc.observers.Observers.2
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

    public static <T> Observer<T> create(final Action1<? super T> action1, final Action1<Throwable> action12) {
        if (action1 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4D70965382E8618767CA2BC3C2DFE5330FC3732D73288545"));
        } else if (action12 != null) {
            return new Observer<T>() { // from class: rxc.observers.Observers.3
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

    public static <T> Observer<T> create(final Action1<? super T> action1, final Action1<Throwable> action12, final Action0 action0) {
        if (action1 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4D70965382E8618767CA2BC3C2DFE5330FC3732D73288545"));
        } else if (action12 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("DA6A85337BD4146CB6C2EA637E2A874D2431F9C93BACB0C3"));
        } else if (action0 != null) {
            return new Observer<T>() { // from class: rxc.observers.Observers.4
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
}
