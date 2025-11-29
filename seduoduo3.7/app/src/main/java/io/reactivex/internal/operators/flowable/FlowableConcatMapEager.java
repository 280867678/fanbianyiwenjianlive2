package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f36107c;

    /* renamed from: d */
    public final int f36108d;

    /* renamed from: e */
    public final int f36109e;

    /* renamed from: f */
    public final ErrorMode f36110f;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ConcatMapEagerDelayErrorSubscriber(subscriber, this.f36107c, this.f36108d, this.f36109e, this.f36110f));
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R> {

        /* renamed from: a */
        public final Subscriber<? super R> f36111a;

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<? extends R>> f36112b;

        /* renamed from: c */
        public final int f36113c;

        /* renamed from: d */
        public final int f36114d;

        /* renamed from: e */
        public final ErrorMode f36115e;

        /* renamed from: f */
        public final AtomicThrowable f36116f = new AtomicThrowable();

        /* renamed from: g */
        public final AtomicLong f36117g = new AtomicLong();

        /* renamed from: h */
        public final SpscLinkedArrayQueue<InnerQueuedSubscriber<R>> f36118h;

        /* renamed from: i */
        public Subscription f36119i;

        /* renamed from: j */
        public volatile boolean f36120j;

        /* renamed from: k */
        public volatile boolean f36121k;

        /* renamed from: l */
        public volatile InnerQueuedSubscriber<R> f36122l;

        public ConcatMapEagerDelayErrorSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.f36111a = subscriber;
            this.f36112b = function;
            this.f36113c = i;
            this.f36114d = i2;
            this.f36115e = errorMode;
            this.f36118h = new SpscLinkedArrayQueue<>(Math.min(i2, i));
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36119i, subscription)) {
                this.f36119i = subscription;
                this.f36111a.mo289a((Subscription) this);
                int i = this.f36113c;
                subscription.mo287c(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00cd, code lost:
            r18 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
            if (r17 != 0) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00d3, code lost:
            if (r20.f36120j == false) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00d5, code lost:
            m5488d();
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00d8, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00db, code lost:
            if (r3 != io.reactivex.internal.util.ErrorMode.IMMEDIATE) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00e5, code lost:
            if (r20.f36116f.get() == null) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00e7, code lost:
            r20.f36122l = null;
            r8.cancel();
            m5488d();
            r2.mo290a(r20.f36116f.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00f8, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00f9, code lost:
            r0 = r8.m4737b();
            r12 = r12.isEmpty();
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0101, code lost:
            if (r0 == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0103, code lost:
            if (r12 == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0105, code lost:
            r20.f36122l = null;
            r20.f36119i.mo287c(1);
            r0 = null;
            r18 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0110, code lost:
            r0 = r8;
         */
        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo4730b() {
            /*
                Method dump skipped, instructions count: 315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber.mo4730b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36121k = true;
            mo4730b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36120j) {
                this.f36120j = true;
                this.f36119i.cancel();
                m5487e();
            }
        }

        /* renamed from: d */
        public void m5488d() {
            InnerQueuedSubscriber<R> innerQueuedSubscriber = this.f36122l;
            this.f36122l = null;
            if (innerQueuedSubscriber != null) {
                innerQueuedSubscriber.cancel();
            }
            while (true) {
                InnerQueuedSubscriber<R> poll = this.f36118h.poll();
                if (poll != null) {
                    poll.cancel();
                } else {
                    return;
                }
            }
        }

        /* renamed from: e */
        public void m5487e() {
            if (getAndIncrement() == 0) {
                do {
                    m5488d();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36117g, j);
                mo4730b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            try {
                Publisher<? extends R> apply = this.f36112b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher = apply;
                InnerQueuedSubscriber<R> innerQueuedSubscriber = new InnerQueuedSubscriber<>(this, this.f36114d);
                if (!this.f36120j) {
                    this.f36118h.offer(innerQueuedSubscriber);
                    publisher.mo292a(innerQueuedSubscriber);
                    if (this.f36120j) {
                        innerQueuedSubscriber.cancel();
                        m5487e();
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f36119i.cancel();
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36116f.m4696a(th)) {
                this.f36121k = true;
                mo4730b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* renamed from: a */
        public void mo4732a(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
            if (innerQueuedSubscriber.m4736d().offer(r)) {
                mo4730b();
                return;
            }
            innerQueuedSubscriber.cancel();
            mo4731a((InnerQueuedSubscriber) innerQueuedSubscriber, (Throwable) new MissingBackpressureException());
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* renamed from: a */
        public void mo4731a(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
            if (this.f36116f.m4696a(th)) {
                innerQueuedSubscriber.m4734f();
                if (this.f36115e != ErrorMode.END) {
                    this.f36119i.cancel();
                }
                mo4730b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /* renamed from: a */
        public void mo4733a(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
            innerQueuedSubscriber.m4734f();
            mo4730b();
        }
    }
}
