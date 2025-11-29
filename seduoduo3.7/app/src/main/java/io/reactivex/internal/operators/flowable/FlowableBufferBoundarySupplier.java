package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Callable<? extends Publisher<B>> f35967c;

    /* renamed from: d */
    public final Callable<U> f35968d;

    /* loaded from: classes2.dex */
    static final class BufferBoundarySupplierSubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {

        /* renamed from: h */
        public final Callable<U> f35971h;

        /* renamed from: i */
        public final Callable<? extends Publisher<B>> f35972i;

        /* renamed from: j */
        public Subscription f35973j;

        /* renamed from: k */
        public final AtomicReference<Disposable> f35974k = new AtomicReference<>();

        /* renamed from: l */
        public U f35975l;

        public BufferBoundarySupplierSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, Callable<? extends Publisher<B>> callable2) {
            super(subscriber, new MpscLinkedQueue());
            this.f35971h = callable;
            this.f35972i = callable2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo4637a(Subscriber subscriber, Object obj) {
            return m5518a((Subscriber<? super Subscriber>) subscriber, (Subscriber) ((Collection) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            synchronized (this) {
                U u = this.f35975l;
                if (u != null) {
                    this.f35975l = null;
                    this.f39768d.offer(u);
                    this.f39770f = true;
                    if (m4726f()) {
                        QueueDrainHelper.m4630a((SimplePlainQueue) this.f39768d, (Subscriber) this.f39767c, false, (Disposable) this, (QueueDrain) this);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39769e) {
                this.f39769e = true;
                this.f35973j.cancel();
                m5517h();
                if (m4726f()) {
                    this.f39768d.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35974k.get() == DisposableHelper.DISPOSED;
        }

        /* renamed from: h */
        public void m5517h() {
            DisposableHelper.m5617a(this.f35974k);
        }

        /* renamed from: i */
        public void m5516i() {
            try {
                U call = this.f35971h.call();
                ObjectHelper.m5573a(call, "The buffer supplied is null");
                U u = call;
                try {
                    Publisher<B> call2 = this.f35972i.call();
                    ObjectHelper.m5573a(call2, "The boundary publisher supplied is null");
                    Publisher<B> publisher = call2;
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    if (DisposableHelper.m5616a(this.f35974k, bufferBoundarySubscriber)) {
                        synchronized (this) {
                            U u2 = this.f35975l;
                            if (u2 != null) {
                                this.f35975l = u;
                                publisher.mo292a(bufferBoundarySubscriber);
                                m4729a(u2, false, this);
                            }
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f39769e = true;
                    this.f35973j.cancel();
                    this.f39767c.mo290a(th);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                cancel();
                this.f39767c.mo290a(th2);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35973j, subscription)) {
                this.f35973j = subscription;
                Subscriber<? super V> subscriber = this.f39767c;
                try {
                    U call = this.f35971h.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f35975l = call;
                    try {
                        Publisher<B> call2 = this.f35972i.call();
                        ObjectHelper.m5573a(call2, "The boundary publisher supplied is null");
                        Publisher<B> publisher = call2;
                        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                        this.f35974k.set(bufferBoundarySubscriber);
                        subscriber.mo289a((Subscription) this);
                        if (!this.f39769e) {
                            subscription.mo287c(Long.MAX_VALUE);
                            publisher.mo292a(bufferBoundarySubscriber);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f39769e = true;
                        subscription.cancel();
                        EmptySubscription.m4718a(th, subscriber);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f39769e = true;
                    subscription.cancel();
                    EmptySubscription.m4718a(th2, subscriber);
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
            synchronized (this) {
                U u = this.f35975l;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            cancel();
            this.f39767c.mo290a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35973j.cancel();
            m5517h();
        }

        /* renamed from: a */
        public boolean m5518a(Subscriber<? super U> subscriber, U u) {
            this.f39767c.mo291a((Subscriber<? super V>) u);
            return true;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new BufferBoundarySupplierSubscriber(new SerializedSubscriber(subscriber), this.f35968d, this.f35967c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {

        /* renamed from: b */
        public final BufferBoundarySupplierSubscriber<T, U, B> f35969b;

        /* renamed from: c */
        public boolean f35970c;

        public BufferBoundarySubscriber(BufferBoundarySupplierSubscriber<T, U, B> bufferBoundarySupplierSubscriber) {
            this.f35969b = bufferBoundarySupplierSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(B b) {
            if (!this.f35970c) {
                this.f35970c = true;
                m4458f();
                this.f35969b.m5516i();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35970c) {
                this.f35970c = true;
                this.f35969b.m5516i();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35970c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35970c = true;
            this.f35969b.mo290a(th);
        }
    }
}
