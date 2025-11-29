package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* renamed from: c */
    public final Callable<? extends Publisher<B>> f37265c;

    /* renamed from: d */
    public final int f37266d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Flowable<T>> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new WindowBoundaryMainSubscriber(subscriber, this.f37266d, this.f37265c));
    }

    /* loaded from: classes2.dex */
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public static final WindowBoundaryInnerSubscriber<Object, Object> f37269a = new WindowBoundaryInnerSubscriber<>(null);

        /* renamed from: b */
        public static final Object f37270b = new Object();

        /* renamed from: c */
        public final Subscriber<? super Flowable<T>> f37271c;

        /* renamed from: d */
        public final int f37272d;

        /* renamed from: j */
        public final Callable<? extends Publisher<B>> f37278j;

        /* renamed from: l */
        public Subscription f37280l;

        /* renamed from: m */
        public volatile boolean f37281m;

        /* renamed from: n */
        public UnicastProcessor<T> f37282n;

        /* renamed from: o */
        public long f37283o;

        /* renamed from: e */
        public final AtomicReference<WindowBoundaryInnerSubscriber<T, B>> f37273e = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f37274f = new AtomicInteger(1);

        /* renamed from: g */
        public final MpscLinkedQueue<Object> f37275g = new MpscLinkedQueue<>();

        /* renamed from: h */
        public final AtomicThrowable f37276h = new AtomicThrowable();

        /* renamed from: i */
        public final AtomicBoolean f37277i = new AtomicBoolean();

        /* renamed from: k */
        public final AtomicLong f37279k = new AtomicLong();

        public WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, int i, Callable<? extends Publisher<B>> callable) {
            this.f37271c = subscriber;
            this.f37272d = i;
            this.f37278j = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37280l, subscription)) {
                this.f37280l = subscription;
                this.f37271c.mo289a((Subscription) this);
                this.f37275g.offer(f37270b);
                m5261d();
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5263b() {
            Disposable disposable = (Disposable) this.f37273e.getAndSet(f37269a);
            if (disposable != null && disposable != f37269a) {
                disposable.mo124a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            m5263b();
            this.f37281m = true;
            m5261d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f37277i.compareAndSet(false, true)) {
                m5263b();
                if (this.f37274f.decrementAndGet() == 0) {
                    this.f37280l.cancel();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public void m5261d() {
            if (getAndIncrement() == 0) {
                Subscriber<? super Flowable<T>> subscriber = this.f37271c;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.f37275g;
                AtomicThrowable atomicThrowable = this.f37276h;
                long j = this.f37283o;
                int i = 1;
                while (this.f37274f.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.f37282n;
                    boolean z = this.f37281m;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b == null) {
                                if (unicastProcessor != 0) {
                                    this.f37282n = null;
                                    unicastProcessor.mo288c();
                                }
                                subscriber.mo288c();
                                return;
                            }
                            if (unicastProcessor != 0) {
                                this.f37282n = null;
                                unicastProcessor.mo290a(b);
                            }
                            subscriber.mo290a(b);
                            return;
                        } else if (z2) {
                            this.f37283o = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != f37270b) {
                            unicastProcessor.mo291a((UnicastProcessor<T>) poll);
                        } else {
                            if (unicastProcessor != 0) {
                                this.f37282n = null;
                                unicastProcessor.mo288c();
                            }
                            if (!this.f37277i.get()) {
                                if (j != this.f37279k.get()) {
                                    UnicastProcessor<T> a = UnicastProcessor.m4539a(this.f37272d, this);
                                    this.f37282n = a;
                                    this.f37274f.getAndIncrement();
                                    try {
                                        Publisher<B> call = this.f37278j.call();
                                        ObjectHelper.m5573a(call, "The other Callable returned a null Publisher");
                                        Publisher<B> publisher = call;
                                        WindowBoundaryInnerSubscriber<T, B> windowBoundaryInnerSubscriber = new WindowBoundaryInnerSubscriber<>(this);
                                        if (this.f37273e.compareAndSet(null, windowBoundaryInnerSubscriber)) {
                                            publisher.mo292a(windowBoundaryInnerSubscriber);
                                            j++;
                                            subscriber.mo291a(a);
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        atomicThrowable.m4696a(th);
                                        this.f37281m = true;
                                    }
                                } else {
                                    this.f37280l.cancel();
                                    m5263b();
                                    atomicThrowable.m4696a(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                    this.f37281m = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable b2 = atomicThrowable.m4695b();
                        if (unicastProcessor != 0) {
                            this.f37282n = null;
                            unicastProcessor.mo290a(b2);
                        }
                        subscriber.mo290a(b2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.f37282n = null;
            }
        }

        /* renamed from: e */
        public void m5260e() {
            this.f37280l.cancel();
            this.f37281m = true;
            m5261d();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37274f.decrementAndGet() == 0) {
                this.f37280l.cancel();
            }
        }

        /* renamed from: b */
        public void m5262b(Throwable th) {
            this.f37280l.cancel();
            if (this.f37276h.m4696a(th)) {
                this.f37281m = true;
                m5261d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f37279k, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37275g.offer(t);
            m5261d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            m5263b();
            if (this.f37276h.m4696a(th)) {
                this.f37281m = true;
                m5261d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5264a(WindowBoundaryInnerSubscriber<T, B> windowBoundaryInnerSubscriber) {
            this.f37273e.compareAndSet(windowBoundaryInnerSubscriber, null);
            this.f37275g.offer(f37270b);
            m5261d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, B> f37267b;

        /* renamed from: c */
        public boolean f37268c;

        public WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f37267b = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(B b) {
            if (!this.f37268c) {
                this.f37268c = true;
                mo124a();
                this.f37267b.m5264a((WindowBoundaryInnerSubscriber) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37268c) {
                this.f37268c = true;
                this.f37267b.m5260e();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37268c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37268c = true;
            this.f37267b.m5262b(th);
        }
    }
}
