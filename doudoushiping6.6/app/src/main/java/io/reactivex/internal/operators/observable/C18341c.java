package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.AbstractC18549a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.observable.c */
/* loaded from: classes3.dex */
public final class C18341c<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58345a;

    /* renamed from: b */
    final T f58346b;

    public C18341c(AbstractC17740ae<T> aeVar, T t) {
        this.f58345a = aeVar;
        this.f58346b = t;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        C18342a aVar = new C18342a(this.f58346b);
        this.f58345a.subscribe(aVar);
        return aVar.m16701a();
    }

    /* renamed from: io.reactivex.internal.operators.observable.c$a */
    /* loaded from: classes.dex */
    static final class C18342a<T> extends AbstractC18549a<T> {

        /* renamed from: a */
        volatile Object f58347a;

        C18342a(T t) {
            this.f58347a = NotificationLite.next(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58347a = NotificationLite.complete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58347a = NotificationLite.error(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58347a = NotificationLite.next(t);
        }

        /* renamed from: a */
        public C18342a<T>.C18343a m16701a() {
            return new C18343a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.observable.c$a$a */
        /* loaded from: classes.dex */
        public final class C18343a implements Iterator<T> {

            /* renamed from: b */
            private Object f58349b;

            C18343a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f58349b = C18342a.this.f58347a;
                return !NotificationLite.isComplete(this.f58349b);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f58349b == null) {
                        this.f58349b = C18342a.this.f58347a;
                    }
                    if (NotificationLite.isComplete(this.f58349b)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.isError(this.f58349b)) {
                        return (T) NotificationLite.getValue(this.f58349b);
                    } else {
                        throw ExceptionHelper.m16589a(NotificationLite.getError(this.f58349b));
                    }
                } finally {
                    this.f58349b = null;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }
    }
}
