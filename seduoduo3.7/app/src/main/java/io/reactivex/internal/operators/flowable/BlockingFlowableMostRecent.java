package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.DefaultSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class BlockingFlowableMostRecent<T> implements Iterable<T> {

    /* renamed from: a */
    public final Flowable<T> f35870a;

    /* renamed from: b */
    public final T f35871b;

    /* loaded from: classes2.dex */
    static final class MostRecentSubscriber<T> extends DefaultSubscriber<T> {

        /* renamed from: b */
        public volatile Object f35872b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class Iterator implements java.util.Iterator<T> {

            /* renamed from: a */
            public Object f35873a;

            public Iterator() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f35873a = MostRecentSubscriber.this.f35872b;
                return !NotificationLite.m4653c(this.f35873a);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f35873a == null) {
                        this.f35873a = MostRecentSubscriber.this.f35872b;
                    }
                    if (NotificationLite.m4653c(this.f35873a)) {
                        throw new NoSuchElementException();
                    } else if (!NotificationLite.m4652d(this.f35873a)) {
                        T t = (T) this.f35873a;
                        NotificationLite.m4657b(t);
                        return t;
                    } else {
                        throw ExceptionHelper.m4673b(NotificationLite.m4662a(this.f35873a));
                    }
                } finally {
                    this.f35873a = null;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public MostRecentSubscriber(T t) {
            NotificationLite.m4651e(t);
            this.f35872b = t;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f35872b = NotificationLite.m4659a(th);
        }

        /* renamed from: b */
        public MostRecentSubscriber<T>.Iterator m5530b() {
            return new Iterator();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f35872b = NotificationLite.m4654c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            NotificationLite.m4651e(t);
            this.f35872b = t;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        MostRecentSubscriber mostRecentSubscriber = new MostRecentSubscriber(this.f35871b);
        this.f35870a.m5745a((FlowableSubscriber) mostRecentSubscriber);
        return mostRecentSubscriber.m5530b();
    }
}
