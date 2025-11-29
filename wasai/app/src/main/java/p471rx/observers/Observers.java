package p471rx.observers;

import p471rx.Observer;
import p471rx.exceptions.OnErrorNotImplementedException;
import p471rx.functions.Action0;
import p471rx.functions.Action1;

/* renamed from: rx.observers.Observers */
/* loaded from: classes2.dex */
public final class Observers {
    private static final Observer<Object> EMPTY = new Observer<Object>() { // from class: rx.observers.Observers.1
        @Override // p471rx.Observer
        public final void onCompleted() {
        }

        @Override // p471rx.Observer
        public final void onNext(Object obj) {
        }

        @Override // p471rx.Observer
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };

    private Observers() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Observer<T> empty() {
        return (Observer<T>) EMPTY;
    }

    public static <T> Observer<T> create(final Action1<? super T> action1) {
        if (action1 != null) {
            return new Observer<T>() { // from class: rx.observers.Observers.2
                @Override // p471rx.Observer
                public final void onCompleted() {
                }

                @Override // p471rx.Observer
                public final void onError(Throwable th) {
                    throw new OnErrorNotImplementedException(th);
                }

                @Override // p471rx.Observer
                public final void onNext(T t) {
                    Action1.this.call(t);
                }
            };
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public static <T> Observer<T> create(final Action1<? super T> action1, final Action1<Throwable> action12) {
        if (action1 == null) {
            throw new IllegalArgumentException("onNext can not be null");
        } else if (action12 != null) {
            return new Observer<T>() { // from class: rx.observers.Observers.3
                @Override // p471rx.Observer
                public final void onCompleted() {
                }

                @Override // p471rx.Observer
                public final void onError(Throwable th) {
                    Action1.this.call(th);
                }

                @Override // p471rx.Observer
                public final void onNext(T t) {
                    action1.call(t);
                }
            };
        } else {
            throw new IllegalArgumentException("onError can not be null");
        }
    }

    public static <T> Observer<T> create(final Action1<? super T> action1, final Action1<Throwable> action12, final Action0 action0) {
        if (action1 == null) {
            throw new IllegalArgumentException("onNext can not be null");
        } else if (action12 == null) {
            throw new IllegalArgumentException("onError can not be null");
        } else if (action0 != null) {
            return new Observer<T>() { // from class: rx.observers.Observers.4
                @Override // p471rx.Observer
                public final void onCompleted() {
                    Action0.this.call();
                }

                @Override // p471rx.Observer
                public final void onError(Throwable th) {
                    action12.call(th);
                }

                @Override // p471rx.Observer
                public final void onNext(T t) {
                    action1.call(t);
                }
            };
        } else {
            throw new IllegalArgumentException("onComplete can not be null");
        }
    }
}
