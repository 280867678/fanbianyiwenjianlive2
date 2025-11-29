package rxc.internal.operators;

import java.util.Iterator;
import java.util.NoSuchElementException;
import rxc.Observable;
import rxc.Subscriber;
import rxc.exceptions.Exceptions;

/* loaded from: classes6.dex */
public final class BlockingOperatorMostRecent {
    private BlockingOperatorMostRecent() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <T> Iterable<T> mostRecent(final Observable<? extends T> observable, final T t) {
        return new Iterable<T>() { // from class: rxc.internal.operators.BlockingOperatorMostRecent.1
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                MostRecentObserver mostRecentObserver = new MostRecentObserver(t);
                observable.subscribe((Subscriber) mostRecentObserver);
                return mostRecentObserver.getIterable();
            }
        };
    }

    /* loaded from: classes6.dex */
    final class MostRecentObserver<T> extends Subscriber<T> {

        /* renamed from: nl */
        final NotificationLite<T> f67590nl = NotificationLite.instance();
        volatile Object value;

        MostRecentObserver(T t) {
            this.value = this.f67590nl.next(t);
        }

        @Override // rxc.Observer
        public void onCompleted() {
            this.value = this.f67590nl.completed();
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
            this.value = this.f67590nl.error(th);
        }

        @Override // rxc.Observer
        public void onNext(T t) {
            this.value = this.f67590nl.next(t);
        }

        public Iterator<T> getIterable() {
            return new Iterator<T>() { // from class: rxc.internal.operators.BlockingOperatorMostRecent.MostRecentObserver.1
                private Object buf;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    this.buf = MostRecentObserver.this.value;
                    return !MostRecentObserver.this.f67590nl.isCompleted(this.buf);
                }

                @Override // java.util.Iterator
                public T next() {
                    try {
                        if (this.buf == null) {
                            this.buf = MostRecentObserver.this.value;
                        }
                        if (MostRecentObserver.this.f67590nl.isCompleted(this.buf)) {
                            throw new NoSuchElementException();
                        } else if (!MostRecentObserver.this.f67590nl.isError(this.buf)) {
                            return MostRecentObserver.this.f67590nl.getValue(this.buf);
                        } else {
                            throw Exceptions.propagate(MostRecentObserver.this.f67590nl.getError(this.buf));
                        }
                    } finally {
                        this.buf = null;
                    }
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException(CryptoBox.decrypt("B6A59642431CF9319B18D3ACC63A1941D768AEF9258678AC"));
                }
            };
        }
    }
}
