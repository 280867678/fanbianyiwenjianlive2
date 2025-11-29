package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class BlockingFlowableIterable<T> implements Iterable<T> {

    /* renamed from: a */
    public final Flowable<T> f35856a;

    /* renamed from: b */
    public final int f35857b;

    /* loaded from: classes2.dex */
    static final class BlockingFlowableIterator<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Iterator<T>, Runnable, Disposable {

        /* renamed from: a */
        public final SpscArrayQueue<T> f35858a;

        /* renamed from: b */
        public final long f35859b;

        /* renamed from: c */
        public final long f35860c;

        /* renamed from: d */
        public final Lock f35861d = new ReentrantLock();

        /* renamed from: e */
        public final Condition f35862e = this.f35861d.newCondition();

        /* renamed from: f */
        public long f35863f;

        /* renamed from: g */
        public volatile boolean f35864g;

        /* renamed from: h */
        public Throwable f35865h;

        public BlockingFlowableIterator(int i) {
            this.f35858a = new SpscArrayQueue<>(i);
            this.f35859b = i;
            this.f35860c = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, this.f35859b);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f35864g = true;
            m5532f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        /* renamed from: f */
        public void m5532f() {
            this.f35861d.lock();
            try {
                this.f35862e.signalAll();
            } finally {
                this.f35861d.unlock();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (true) {
                boolean z = this.f35864g;
                boolean isEmpty = this.f35858a.isEmpty();
                if (z) {
                    Throwable th = this.f35865h;
                    if (th != null) {
                        throw ExceptionHelper.m4673b(th);
                    } else if (isEmpty) {
                        return false;
                    }
                }
                if (!isEmpty) {
                    return true;
                }
                BlockingHelper.m4688a();
                this.f35861d.lock();
                while (!this.f35864g && this.f35858a.isEmpty()) {
                    try {
                        try {
                            this.f35862e.await();
                        } catch (InterruptedException e) {
                            run();
                            throw ExceptionHelper.m4673b(e);
                        }
                    } finally {
                        this.f35861d.unlock();
                    }
                }
            }
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T poll = this.f35858a.poll();
                long j = this.f35863f + 1;
                if (j == this.f35860c) {
                    this.f35863f = 0L;
                    get().mo287c(j);
                } else {
                    this.f35863f = j;
                }
                return poll;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.lang.Runnable
        public void run() {
            SubscriptionHelper.m4709a(this);
            m5532f();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35858a.offer(t)) {
                SubscriptionHelper.m4709a(this);
                mo290a((Throwable) new MissingBackpressureException("Queue full?!"));
                return;
            }
            m5532f();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f35865h = th;
            this.f35864g = true;
            m5532f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        BlockingFlowableIterator blockingFlowableIterator = new BlockingFlowableIterator(this.f35857b);
        this.f35856a.m5745a((FlowableSubscriber) blockingFlowableIterator);
        return blockingFlowableIterator;
    }
}
