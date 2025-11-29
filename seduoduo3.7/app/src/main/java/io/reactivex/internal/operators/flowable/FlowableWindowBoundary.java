package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWindowBoundary<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* renamed from: c */
    public final Publisher<B> f37230c;

    /* renamed from: d */
    public final int f37231d;

    /* loaded from: classes2.dex */
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public static final Object f37234a = new Object();

        /* renamed from: b */
        public final Subscriber<? super Flowable<T>> f37235b;

        /* renamed from: c */
        public final int f37236c;

        /* renamed from: d */
        public final WindowBoundaryInnerSubscriber<T, B> f37237d = new WindowBoundaryInnerSubscriber<>(this);

        /* renamed from: e */
        public final AtomicReference<Subscription> f37238e = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f37239f = new AtomicInteger(1);

        /* renamed from: g */
        public final MpscLinkedQueue<Object> f37240g = new MpscLinkedQueue<>();

        /* renamed from: h */
        public final AtomicThrowable f37241h = new AtomicThrowable();

        /* renamed from: i */
        public final AtomicBoolean f37242i = new AtomicBoolean();

        /* renamed from: j */
        public final AtomicLong f37243j = new AtomicLong();

        /* renamed from: k */
        public volatile boolean f37244k;

        /* renamed from: l */
        public UnicastProcessor<T> f37245l;

        /* renamed from: m */
        public long f37246m;

        public WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, int i) {
            this.f37235b = subscriber;
            this.f37236c = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this.f37238e, subscription, Long.MAX_VALUE);
        }

        /* renamed from: b */
        public void m5272b(Throwable th) {
            SubscriptionHelper.m4709a(this.f37238e);
            if (this.f37241h.m4696a(th)) {
                this.f37244k = true;
                m5273b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37237d.mo124a();
            this.f37244k = true;
            m5273b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f37242i.compareAndSet(false, true)) {
                this.f37237d.mo124a();
                if (this.f37239f.decrementAndGet() == 0) {
                    SubscriptionHelper.m4709a(this.f37238e);
                }
            }
        }

        /* renamed from: d */
        public void m5271d() {
            SubscriptionHelper.m4709a(this.f37238e);
            this.f37244k = true;
            m5273b();
        }

        /* renamed from: e */
        public void m5270e() {
            this.f37240g.offer(f37234a);
            m5273b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37239f.decrementAndGet() == 0) {
                SubscriptionHelper.m4709a(this.f37238e);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37240g.offer(t);
            m5273b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37237d.mo124a();
            if (this.f37241h.m4696a(th)) {
                this.f37244k = true;
                m5273b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f37243j, j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5273b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super Flowable<T>> subscriber = this.f37235b;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f37240g;
                AtomicThrowable atomicThrowable = this.f37241h;
                long j = this.f37246m;
                int i = 1;
                while (this.f37239f.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.f37245l;
                    boolean z = this.f37244k;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b == null) {
                                if (unicastProcessor != 0) {
                                    this.f37245l = null;
                                    unicastProcessor.mo288c();
                                }
                                subscriber.mo288c();
                                return;
                            }
                            if (unicastProcessor != 0) {
                                this.f37245l = null;
                                unicastProcessor.mo290a(b);
                            }
                            subscriber.mo290a(b);
                            return;
                        } else if (z2) {
                            this.f37246m = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != f37234a) {
                            unicastProcessor.mo291a((UnicastProcessor<T>) poll);
                        } else {
                            if (unicastProcessor != 0) {
                                this.f37245l = null;
                                unicastProcessor.mo288c();
                            }
                            if (!this.f37242i.get()) {
                                UnicastProcessor<T> a = UnicastProcessor.m4539a(this.f37236c, this);
                                this.f37245l = a;
                                this.f37239f.getAndIncrement();
                                if (j != this.f37243j.get()) {
                                    j++;
                                    subscriber.mo291a(a);
                                } else {
                                    SubscriptionHelper.m4709a(this.f37238e);
                                    this.f37237d.mo124a();
                                    atomicThrowable.m4696a(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                    this.f37244k = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable b2 = atomicThrowable.m4695b();
                        if (unicastProcessor != 0) {
                            this.f37245l = null;
                            unicastProcessor.mo290a(b2);
                        }
                        subscriber.mo290a(b2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.f37245l = null;
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Flowable<T>> subscriber) {
        WindowBoundaryMainSubscriber windowBoundaryMainSubscriber = new WindowBoundaryMainSubscriber(subscriber, this.f37231d);
        subscriber.mo289a((Subscription) windowBoundaryMainSubscriber);
        windowBoundaryMainSubscriber.m5270e();
        this.f37230c.mo292a(windowBoundaryMainSubscriber.f37237d);
        this.f35855b.m5745a((FlowableSubscriber) windowBoundaryMainSubscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, B> f37232b;

        /* renamed from: c */
        public boolean f37233c;

        public WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f37232b = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(B b) {
            if (!this.f37233c) {
                this.f37232b.m5270e();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37233c) {
                this.f37233c = true;
                this.f37232b.m5271d();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37233c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37233c = true;
            this.f37232b.m5272b(th);
        }
    }
}
