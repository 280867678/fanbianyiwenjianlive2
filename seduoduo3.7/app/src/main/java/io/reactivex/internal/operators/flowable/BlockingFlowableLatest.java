package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public final class BlockingFlowableLatest<T> implements Iterable<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f35866a;

    /* loaded from: classes2.dex */
    static final class LatestSubscriberIterator<T> extends DisposableSubscriber<Notification<T>> implements Iterator<T> {

        /* renamed from: b */
        public final Semaphore f35867b = new Semaphore(0);

        /* renamed from: c */
        public final AtomicReference<Notification<T>> f35868c = new AtomicReference<>();

        /* renamed from: d */
        public Notification<T> f35869d;

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo291a(Object obj) {
            m5531a((Notification) ((Notification) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Notification<T> notification = this.f35869d;
            if (notification == null || !notification.m5716e()) {
                Notification<T> notification2 = this.f35869d;
                if ((notification2 == null || notification2.m5715f()) && this.f35869d == null) {
                    try {
                        BlockingHelper.m4688a();
                        this.f35867b.acquire();
                        Notification<T> andSet = this.f35868c.getAndSet(null);
                        this.f35869d = andSet;
                        if (andSet.m5716e()) {
                            throw ExceptionHelper.m4673b(andSet.m5719b());
                        }
                    } catch (InterruptedException e) {
                        mo124a();
                        this.f35869d = Notification.m5720a((Throwable) e);
                        throw ExceptionHelper.m4673b(e);
                    }
                }
                return this.f35869d.m5715f();
            }
            throw ExceptionHelper.m4673b(this.f35869d.m5719b());
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext() || !this.f35869d.m5715f()) {
                throw new NoSuchElementException();
            }
            T c = this.f35869d.m5718c();
            this.f35869d = null;
            return c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        /* renamed from: a */
        public void m5531a(Notification<T> notification) {
            if (this.f35868c.getAndSet(notification) == null) {
                this.f35867b.release();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        LatestSubscriberIterator latestSubscriberIterator = new LatestSubscriberIterator();
        Flowable.m5738a(this.f35866a).m5732f().m5745a((FlowableSubscriber<? super Notification<T>>) latestSubscriberIterator);
        return latestSubscriberIterator;
    }
}
