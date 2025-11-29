package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.AbstractC18579a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.flowable.c */
/* loaded from: classes3.dex */
public final class C18063c<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57295a;

    /* renamed from: b */
    final T f57296b;

    public C18063c(AbstractC18536j<T> jVar, T t) {
        this.f57295a = jVar;
        this.f57296b = t;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        C18064a aVar = new C18064a(this.f57296b);
        this.f57295a.m16385a((AbstractC18541o) aVar);
        return aVar.m16825a();
    }

    /* renamed from: io.reactivex.internal.operators.flowable.c$a */
    /* loaded from: classes.dex */
    static final class C18064a<T> extends AbstractC18579a<T> {

        /* renamed from: a */
        volatile Object f57297a;

        C18064a(T t) {
            this.f57297a = NotificationLite.next(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57297a = NotificationLite.complete();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57297a = NotificationLite.error(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57297a = NotificationLite.next(t);
        }

        /* renamed from: a */
        public C18064a<T>.C18065a m16825a() {
            return new C18065a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.c$a$a */
        /* loaded from: classes.dex */
        public final class C18065a implements Iterator<T> {

            /* renamed from: b */
            private Object f57299b;

            C18065a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f57299b = C18064a.this.f57297a;
                return !NotificationLite.isComplete(this.f57299b);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f57299b == null) {
                        this.f57299b = C18064a.this.f57297a;
                    }
                    if (NotificationLite.isComplete(this.f57299b)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.isError(this.f57299b)) {
                        return (T) NotificationLite.getValue(this.f57299b);
                    } else {
                        throw ExceptionHelper.m16589a(NotificationLite.getError(this.f57299b));
                    }
                } finally {
                    this.f57299b = null;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }
    }
}
