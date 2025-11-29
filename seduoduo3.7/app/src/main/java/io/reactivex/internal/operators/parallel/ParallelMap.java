package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelMap<T, R> extends ParallelFlowable<R> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39264a;

    /* renamed from: b */
    public final Function<? super T, ? extends R> f39265b;

    /* loaded from: classes2.dex */
    static final class ParallelMapConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final ConditionalSubscriber<? super R> f39266a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f39267b;

        /* renamed from: c */
        public Subscription f39268c;

        /* renamed from: d */
        public boolean f39269d;

        public ParallelMapConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber, Function<? super T, ? extends R> function) {
            this.f39266a = conditionalSubscriber;
            this.f39267b = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39268c, subscription)) {
                this.f39268c = subscription;
                this.f39266a.mo289a((Subscription) this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (this.f39269d) {
                return false;
            }
            try {
                R apply = this.f39267b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null value");
                return this.f39266a.mo4858b(apply);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                cancel();
                mo290a(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39268c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39268c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39269d) {
                this.f39269d = true;
                this.f39266a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39269d) {
                try {
                    R apply = this.f39267b.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper returned a null value");
                    this.f39266a.mo291a((ConditionalSubscriber<? super R>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39269d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39269d = true;
            this.f39266a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelMapSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f39270a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f39271b;

        /* renamed from: c */
        public Subscription f39272c;

        /* renamed from: d */
        public boolean f39273d;

        public ParallelMapSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function) {
            this.f39270a = subscriber;
            this.f39271b = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39272c, subscription)) {
                this.f39272c = subscription;
                this.f39270a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39272c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39272c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39273d) {
                this.f39273d = true;
                this.f39270a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39273d) {
                try {
                    R apply = this.f39271b.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper returned a null value");
                    this.f39270a.mo291a((Subscriber<? super R>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39273d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39273d = true;
            this.f39270a.mo290a(th);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super R>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super R> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelMapConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39265b);
                } else {
                    subscriberArr2[i] = new ParallelMapSubscriber(subscriber, this.f39265b);
                }
            }
            this.f39264a.mo4607a(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39264a.mo4608a();
    }
}
