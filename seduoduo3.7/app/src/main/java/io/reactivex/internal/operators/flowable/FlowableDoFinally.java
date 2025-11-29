package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDoFinally<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Action f36237c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new DoFinallyConditionalSubscriber((ConditionalSubscriber) subscriber, this.f36237c));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new DoFinallySubscriber(subscriber, this.f36237c));
        }
    }

    /* loaded from: classes2.dex */
    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements ConditionalSubscriber<T> {

        /* renamed from: a */
        public final ConditionalSubscriber<? super T> f36238a;

        /* renamed from: b */
        public final Action f36239b;

        /* renamed from: c */
        public Subscription f36240c;

        /* renamed from: d */
        public QueueSubscription<T> f36241d;

        /* renamed from: e */
        public boolean f36242e;

        public DoFinallyConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Action action) {
            this.f36238a = conditionalSubscriber;
            this.f36239b = action;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36240c, subscription)) {
                this.f36240c = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.f36241d = (QueueSubscription) subscription;
                }
                this.f36238a.mo289a((Subscription) this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            return this.f36238a.mo4858b(t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36238a.mo288c();
            m5468d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36240c.cancel();
            m5468d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36241d.clear();
        }

        /* renamed from: d */
        public void m5468d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f36239b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36241d.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll = this.f36241d.poll();
            if (poll == null && this.f36242e) {
                m5468d();
            }
            return poll;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36240c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36238a.mo291a((ConditionalSubscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36238a.mo290a(th);
            m5468d();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            QueueSubscription<T> queueSubscription = this.f36241d;
            if (queueSubscription == null || (i & 4) != 0) {
                return 0;
            }
            int a = queueSubscription.mo4461a(i);
            if (a != 0) {
                boolean z = true;
                if (a != 1) {
                    z = false;
                }
                this.f36242e = z;
            }
            return a;
        }
    }

    /* loaded from: classes2.dex */
    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36243a;

        /* renamed from: b */
        public final Action f36244b;

        /* renamed from: c */
        public Subscription f36245c;

        /* renamed from: d */
        public QueueSubscription<T> f36246d;

        /* renamed from: e */
        public boolean f36247e;

        public DoFinallySubscriber(Subscriber<? super T> subscriber, Action action) {
            this.f36243a = subscriber;
            this.f36244b = action;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36245c, subscription)) {
                this.f36245c = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.f36246d = (QueueSubscription) subscription;
                }
                this.f36243a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36243a.mo288c();
            m5467d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36245c.cancel();
            m5467d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36246d.clear();
        }

        /* renamed from: d */
        public void m5467d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f36244b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36246d.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll = this.f36246d.poll();
            if (poll == null && this.f36247e) {
                m5467d();
            }
            return poll;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36245c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36243a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36243a.mo290a(th);
            m5467d();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            QueueSubscription<T> queueSubscription = this.f36246d;
            if (queueSubscription == null || (i & 4) != 0) {
                return 0;
            }
            int a = queueSubscription.mo4461a(i);
            if (a != 0) {
                boolean z = true;
                if (a != 1) {
                    z = false;
                }
                this.f36247e = z;
            }
            return a;
        }
    }
}
