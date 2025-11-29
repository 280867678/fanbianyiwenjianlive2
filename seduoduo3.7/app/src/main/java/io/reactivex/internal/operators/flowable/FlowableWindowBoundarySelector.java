package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWindowBoundarySelector<T, B, V> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* renamed from: c */
    public final Publisher<B> f37247c;

    /* renamed from: d */
    public final Function<? super B, ? extends Publisher<V>> f37248d;

    /* renamed from: e */
    public final int f37249e;

    /* loaded from: classes2.dex */
    static final class OperatorWindowBoundaryOpenSubscriber<T, B> extends DisposableSubscriber<B> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, B, ?> f37253b;

        public OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber<T, B, ?> windowBoundaryMainSubscriber) {
            this.f37253b = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(B b) {
            this.f37253b.m5266c((WindowBoundaryMainSubscriber<T, B, ?>) b);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37253b.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37253b.m5267b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowOperation<T, B> {

        /* renamed from: a */
        public final UnicastProcessor<T> f37263a;

        /* renamed from: b */
        public final B f37264b;

        public WindowOperation(UnicastProcessor<T> unicastProcessor, B b) {
            this.f37263a = unicastProcessor;
            this.f37264b = b;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Flowable<T>> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new WindowBoundaryMainSubscriber(new SerializedSubscriber(subscriber), this.f37247c, this.f37248d, this.f37249e));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class OperatorWindowBoundaryCloseSubscriber<T, V> extends DisposableSubscriber<V> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, ?, V> f37250b;

        /* renamed from: c */
        public final UnicastProcessor<T> f37251c;

        /* renamed from: d */
        public boolean f37252d;

        public OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber<T, ?, V> windowBoundaryMainSubscriber, UnicastProcessor<T> unicastProcessor) {
            this.f37250b = windowBoundaryMainSubscriber;
            this.f37251c = unicastProcessor;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(V v) {
            m4458f();
            mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37252d) {
                this.f37252d = true;
                this.f37250b.m5268a((OperatorWindowBoundaryCloseSubscriber) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37252d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37252d = true;
            this.f37250b.m5267b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WindowBoundaryMainSubscriber<T, B, V> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {

        /* renamed from: h */
        public final Publisher<B> f37254h;

        /* renamed from: i */
        public final Function<? super B, ? extends Publisher<V>> f37255i;

        /* renamed from: j */
        public final int f37256j;

        /* renamed from: l */
        public Subscription f37258l;

        /* renamed from: m */
        public final AtomicReference<Disposable> f37259m = new AtomicReference<>();

        /* renamed from: o */
        public final AtomicLong f37261o = new AtomicLong();

        /* renamed from: p */
        public final AtomicBoolean f37262p = new AtomicBoolean();

        /* renamed from: k */
        public final CompositeDisposable f37257k = new CompositeDisposable();

        /* renamed from: n */
        public final List<UnicastProcessor<T>> f37260n = new ArrayList();

        public WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, Publisher<B> publisher, Function<? super B, ? extends Publisher<V>> function, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.f37254h = publisher;
            this.f37255i = function;
            this.f37256j = i;
            this.f37261o.lazySet(1L);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37258l, subscription)) {
                this.f37258l = subscription;
                this.f39767c.mo289a((Subscription) this);
                if (!this.f37262p.get()) {
                    OperatorWindowBoundaryOpenSubscriber operatorWindowBoundaryOpenSubscriber = new OperatorWindowBoundaryOpenSubscriber(this);
                    if (this.f37259m.compareAndSet(null, operatorWindowBoundaryOpenSubscriber)) {
                        subscription.mo287c(Long.MAX_VALUE);
                        this.f37254h.mo292a(operatorWindowBoundaryOpenSubscriber);
                    }
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public boolean mo4637a(Subscriber<? super Flowable<T>> subscriber, Object obj) {
            return false;
        }

        /* renamed from: b */
        public void m5267b(Throwable th) {
            this.f37258l.cancel();
            this.f37257k.mo124a();
            DisposableHelper.m5617a(this.f37259m);
            this.f39767c.mo290a(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39770f) {
                this.f39770f = true;
                if (m4726f()) {
                    m5265h();
                }
                if (this.f37261o.decrementAndGet() == 0) {
                    this.f37257k.mo124a();
                }
                this.f39767c.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f37262p.compareAndSet(false, true)) {
                DisposableHelper.m5617a(this.f37259m);
                if (this.f37261o.decrementAndGet() == 0) {
                    this.f37258l.cancel();
                }
            }
        }

        /* renamed from: h */
        public void m5265h() {
            SimpleQueue simpleQueue = this.f39768d;
            Subscriber<? super V> subscriber = this.f39767c;
            List<UnicastProcessor<T>> list = this.f37260n;
            int i = 1;
            while (true) {
                boolean z = this.f39770f;
                T t = (T) simpleQueue.poll();
                boolean z2 = t == null;
                if (z && z2) {
                    m5269a();
                    Throwable th = this.f39771g;
                    if (th != null) {
                        for (UnicastProcessor<T> unicastProcessor : list) {
                            unicastProcessor.mo290a(th);
                        }
                    } else {
                        for (UnicastProcessor<T> unicastProcessor2 : list) {
                            unicastProcessor2.mo288c();
                        }
                    }
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo4639a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (t instanceof WindowOperation) {
                    WindowOperation windowOperation = (WindowOperation) t;
                    UnicastProcessor<T> unicastProcessor3 = windowOperation.f37263a;
                    if (unicastProcessor3 != null) {
                        if (list.remove(unicastProcessor3)) {
                            windowOperation.f37263a.mo288c();
                            if (this.f37261o.decrementAndGet() == 0) {
                                m5269a();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f37262p.get()) {
                        UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37256j);
                        long e = mo4635e();
                        if (e != 0) {
                            list.add(b);
                            subscriber.mo291a(b);
                            if (e != Long.MAX_VALUE) {
                                mo4638a(1L);
                            }
                            try {
                                Publisher<V> apply = this.f37255i.apply((B) windowOperation.f37264b);
                                ObjectHelper.m5573a(apply, "The publisher supplied is null");
                                Publisher<V> publisher = apply;
                                OperatorWindowBoundaryCloseSubscriber operatorWindowBoundaryCloseSubscriber = new OperatorWindowBoundaryCloseSubscriber(this, b);
                                if (this.f37257k.mo5602b(operatorWindowBoundaryCloseSubscriber)) {
                                    this.f37261o.getAndIncrement();
                                    publisher.mo292a(operatorWindowBoundaryCloseSubscriber);
                                }
                            } catch (Throwable th2) {
                                cancel();
                                subscriber.mo290a(th2);
                            }
                        } else {
                            cancel();
                            subscriber.mo290a((Throwable) new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    for (UnicastProcessor<T> unicastProcessor4 : list) {
                        NotificationLite.m4657b(t);
                        unicastProcessor4.mo291a((UnicastProcessor<T>) t);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39770f) {
                if (m4725g()) {
                    for (UnicastProcessor<T> unicastProcessor : this.f37260n) {
                        unicastProcessor.mo291a((UnicastProcessor<T>) t);
                    }
                    if (mo4639a(-1) == 0) {
                        return;
                    }
                } else {
                    SimpleQueue simpleQueue = this.f39768d;
                    NotificationLite.m4651e(t);
                    simpleQueue.offer(t);
                    if (!m4726f()) {
                        return;
                    }
                }
                m5265h();
            }
        }

        /* renamed from: c */
        public void m5266c(B b) {
            this.f39768d.offer(new WindowOperation(null, b));
            if (m4726f()) {
                m5265h();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39770f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39771g = th;
            this.f39770f = true;
            if (m4726f()) {
                m5265h();
            }
            if (this.f37261o.decrementAndGet() == 0) {
                this.f37257k.mo124a();
            }
            this.f39767c.mo290a(th);
        }

        /* renamed from: a */
        public void m5269a() {
            this.f37257k.mo124a();
            DisposableHelper.m5617a(this.f37259m);
        }

        /* renamed from: a */
        public void m5268a(OperatorWindowBoundaryCloseSubscriber<T, V> operatorWindowBoundaryCloseSubscriber) {
            this.f37257k.mo5601c(operatorWindowBoundaryCloseSubscriber);
            this.f39768d.offer(new WindowOperation(operatorWindowBoundaryCloseSubscriber.f37251c, null));
            if (m4726f()) {
                m5265h();
            }
        }
    }
}
