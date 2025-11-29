package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Callable<U> f35947c;

    /* renamed from: d */
    public final Publisher<? extends Open> f35948d;

    /* renamed from: e */
    public final Function<? super Open, ? extends Publisher<? extends Close>> f35949e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final BufferBoundarySubscriber<T, C, ?, ?> f35965a;

        /* renamed from: b */
        public final long f35966b;

        public BufferCloseSubscriber(BufferBoundarySubscriber<T, C, ?, ?> bufferBoundarySubscriber, long j) {
            this.f35965a = bufferBoundarySubscriber;
            this.f35966b = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f35965a.m5521a(this, this.f35966b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                subscription.cancel();
                this.f35965a.m5521a(this, this.f35966b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f35965a.m5523a(this, th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(subscriber, this.f35948d, this.f35949e, this.f35947c);
        subscriber.mo289a((Subscription) bufferBoundarySubscriber);
        this.f35855b.m5745a((FlowableSubscriber) bufferBoundarySubscriber);
    }

    /* loaded from: classes2.dex */
    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super C> f35950a;

        /* renamed from: b */
        public final Callable<C> f35951b;

        /* renamed from: c */
        public final Publisher<? extends Open> f35952c;

        /* renamed from: d */
        public final Function<? super Open, ? extends Publisher<? extends Close>> f35953d;

        /* renamed from: i */
        public volatile boolean f35958i;

        /* renamed from: k */
        public volatile boolean f35960k;

        /* renamed from: l */
        public long f35961l;

        /* renamed from: n */
        public long f35963n;

        /* renamed from: j */
        public final SpscLinkedArrayQueue<C> f35959j = new SpscLinkedArrayQueue<>(Flowable.m5733e());

        /* renamed from: e */
        public final CompositeDisposable f35954e = new CompositeDisposable();

        /* renamed from: f */
        public final AtomicLong f35955f = new AtomicLong();

        /* renamed from: g */
        public final AtomicReference<Subscription> f35956g = new AtomicReference<>();

        /* renamed from: m */
        public Map<Long, C> f35962m = new LinkedHashMap();

        /* renamed from: h */
        public final AtomicThrowable f35957h = new AtomicThrowable();

        /* loaded from: classes2.dex */
        static final class BufferOpenSubscriber<Open> extends AtomicReference<Subscription> implements FlowableSubscriber<Open>, Disposable {

            /* renamed from: a */
            public final BufferBoundarySubscriber<?, ?, Open, ?> f35964a;

            public BufferOpenSubscriber(BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber) {
                this.f35964a = bufferBoundarySubscriber;
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo289a(Subscription subscription) {
                SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                lazySet(SubscriptionHelper.CANCELLED);
                this.f35964a.m5522a((BufferOpenSubscriber) this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return get() == SubscriptionHelper.CANCELLED;
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(Open open) {
                this.f35964a.m5519c((BufferBoundarySubscriber<?, ?, Open, ?>) open);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.f35964a.m5523a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                SubscriptionHelper.m4709a(this);
            }
        }

        public BufferBoundarySubscriber(Subscriber<? super C> subscriber, Publisher<? extends Open> publisher, Function<? super Open, ? extends Publisher<? extends Close>> function, Callable<C> callable) {
            this.f35950a = subscriber;
            this.f35951b = callable;
            this.f35952c = publisher;
            this.f35953d = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f35956g, subscription)) {
                BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
                this.f35954e.mo5602b(bufferOpenSubscriber);
                this.f35952c.mo292a(bufferOpenSubscriber);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
            if (r8 != 0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005b, code lost:
            if (r12.f35960k == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
            r3.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
            if (r12.f35958i == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
            if (r12.f35957h.get() == null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
            r3.clear();
            r2.mo290a(r12.f35957h.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
            if (r3.isEmpty() == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0080, code lost:
            r2.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0084, code lost:
            r12.f35963n = r0;
            r5 = addAndGet(-r5);
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5520b() {
            /*
                r12 = this;
                int r0 = r12.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                long r0 = r12.f35963n
                org.reactivestreams.Subscriber<? super C extends java.util.Collection<? super T>> r2 = r12.f35950a
                io.reactivex.internal.queue.SpscLinkedArrayQueue<C extends java.util.Collection<? super T>> r3 = r12.f35959j
                r4 = 1
                r5 = 1
            Lf:
                java.util.concurrent.atomic.AtomicLong r6 = r12.f35955f
                long r6 = r6.get()
            L15:
                int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                if (r8 == 0) goto L57
                boolean r9 = r12.f35960k
                if (r9 == 0) goto L21
                r3.clear()
                return
            L21:
                boolean r9 = r12.f35958i
                if (r9 == 0) goto L3a
                io.reactivex.internal.util.AtomicThrowable r10 = r12.f35957h
                java.lang.Object r10 = r10.get()
                if (r10 == 0) goto L3a
                r3.clear()
                io.reactivex.internal.util.AtomicThrowable r0 = r12.f35957h
                java.lang.Throwable r0 = r0.m4695b()
                r2.mo290a(r0)
                return
            L3a:
                java.lang.Object r10 = r3.poll()
                java.util.Collection r10 = (java.util.Collection) r10
                if (r10 != 0) goto L44
                r11 = 1
                goto L45
            L44:
                r11 = 0
            L45:
                if (r9 == 0) goto L4d
                if (r11 == 0) goto L4d
                r2.mo288c()
                return
            L4d:
                if (r11 == 0) goto L50
                goto L57
            L50:
                r2.mo291a(r10)
                r8 = 1
                long r0 = r0 + r8
                goto L15
            L57:
                if (r8 != 0) goto L84
                boolean r6 = r12.f35960k
                if (r6 == 0) goto L61
                r3.clear()
                return
            L61:
                boolean r6 = r12.f35958i
                if (r6 == 0) goto L84
                io.reactivex.internal.util.AtomicThrowable r6 = r12.f35957h
                java.lang.Object r6 = r6.get()
                if (r6 == 0) goto L7a
                r3.clear()
                io.reactivex.internal.util.AtomicThrowable r0 = r12.f35957h
                java.lang.Throwable r0 = r0.m4695b()
                r2.mo290a(r0)
                return
            L7a:
                boolean r6 = r3.isEmpty()
                if (r6 == 0) goto L84
                r2.mo288c()
                return
            L84:
                r12.f35963n = r0
                int r5 = -r5
                int r5 = r12.addAndGet(r5)
                if (r5 != 0) goto Lf
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBufferBoundary.BufferBoundarySubscriber.m5520b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f35954e.mo124a();
            synchronized (this) {
                Map<Long, C> map = this.f35962m;
                if (map != null) {
                    for (C c : map.values()) {
                        this.f35959j.offer(c);
                    }
                    this.f35962m = null;
                    this.f35958i = true;
                    m5520b();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (SubscriptionHelper.m4709a(this.f35956g)) {
                this.f35960k = true;
                this.f35954e.mo124a();
                synchronized (this) {
                    this.f35962m = null;
                }
                if (getAndIncrement() != 0) {
                    this.f35959j.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            synchronized (this) {
                Map<Long, C> map = this.f35962m;
                if (map != null) {
                    for (C c : map.values()) {
                        c.add(t);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35957h.m4696a(th)) {
                this.f35954e.mo124a();
                synchronized (this) {
                    this.f35962m = null;
                }
                this.f35958i = true;
                m5520b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f35955f, j);
            m5520b();
        }

        /* renamed from: c */
        public void m5519c(Open open) {
            try {
                C call = this.f35951b.call();
                ObjectHelper.m5573a(call, "The bufferSupplier returned a null Collection");
                C c = call;
                Publisher<? extends Close> apply = this.f35953d.apply(open);
                ObjectHelper.m5573a(apply, "The bufferClose returned a null Publisher");
                Publisher<? extends Close> publisher = apply;
                long j = this.f35961l;
                this.f35961l = 1 + j;
                synchronized (this) {
                    Map<Long, C> map = this.f35962m;
                    if (map != null) {
                        map.put(Long.valueOf(j), c);
                        BufferCloseSubscriber bufferCloseSubscriber = new BufferCloseSubscriber(this, j);
                        this.f35954e.mo5602b(bufferCloseSubscriber);
                        publisher.mo292a(bufferCloseSubscriber);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                SubscriptionHelper.m4709a(this.f35956g);
                mo290a(th);
            }
        }

        /* renamed from: a */
        public void m5522a(BufferOpenSubscriber<Open> bufferOpenSubscriber) {
            this.f35954e.mo5601c(bufferOpenSubscriber);
            if (this.f35954e.m5643c() == 0) {
                SubscriptionHelper.m4709a(this.f35956g);
                this.f35958i = true;
                m5520b();
            }
        }

        /* renamed from: a */
        public void m5521a(BufferCloseSubscriber<T, C> bufferCloseSubscriber, long j) {
            boolean z;
            this.f35954e.mo5601c(bufferCloseSubscriber);
            if (this.f35954e.m5643c() == 0) {
                SubscriptionHelper.m4709a(this.f35956g);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                if (this.f35962m != null) {
                    this.f35959j.offer(this.f35962m.remove(Long.valueOf(j)));
                    if (z) {
                        this.f35958i = true;
                    }
                    m5520b();
                }
            }
        }

        /* renamed from: a */
        public void m5523a(Disposable disposable, Throwable th) {
            SubscriptionHelper.m4709a(this.f35956g);
            this.f35954e.mo5601c(disposable);
            mo290a(th);
        }
    }
}
