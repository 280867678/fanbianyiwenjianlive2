package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DefaultObserver;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class BlockingObservableMostRecent<T> implements Iterable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f37923a;

    /* renamed from: b */
    public final T f37924b;

    /* loaded from: classes2.dex */
    static final class MostRecentObserver<T> extends DefaultObserver<T> {

        /* renamed from: b */
        public volatile Object f37925b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class Iterator implements java.util.Iterator<T> {

            /* renamed from: a */
            public Object f37926a;

            public Iterator() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f37926a = MostRecentObserver.this.f37925b;
                return !NotificationLite.m4653c(this.f37926a);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f37926a == null) {
                        this.f37926a = MostRecentObserver.this.f37925b;
                    }
                    if (NotificationLite.m4653c(this.f37926a)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.m4652d(this.f37926a)) {
                        T t = (T) this.f37926a;
                        NotificationLite.m4657b(t);
                        return t;
                    } else {
                        throw ExceptionHelper.m4673b(NotificationLite.m4662a(this.f37926a));
                    }
                } finally {
                    this.f37926a = null;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public MostRecentObserver(T t) {
            NotificationLite.m4651e(t);
            this.f37925b = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37925b = NotificationLite.m4659a(th);
        }

        /* renamed from: b */
        public MostRecentObserver<T>.Iterator m5137b() {
            return new Iterator();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37925b = NotificationLite.m4654c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            NotificationLite.m4651e(t);
            this.f37925b = t;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        MostRecentObserver mostRecentObserver = new MostRecentObserver(this.f37924b);
        this.f37923a.mo4970a(mostRecentObserver);
        return mostRecentObserver.m5137b();
    }
}
