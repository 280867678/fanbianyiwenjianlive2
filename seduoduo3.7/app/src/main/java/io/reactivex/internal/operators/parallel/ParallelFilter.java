package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelFilter<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39208a;

    /* renamed from: b */
    public final Predicate<? super T> f39209b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Predicate<? super T> f39210a;

        /* renamed from: b */
        public Subscription f39211b;

        /* renamed from: c */
        public boolean f39212c;

        public BaseFilterSubscriber(Predicate<? super T> predicate) {
            this.f39210a = predicate;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            if (!mo4858b(t) && !this.f39212c) {
                this.f39211b.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            this.f39211b.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f39211b.cancel();
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super T>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super T> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39209b);
                } else {
                    subscriberArr2[i] = new ParallelFilterSubscriber(subscriber, this.f39209b);
                }
            }
            this.f39208a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {

        /* renamed from: d */
        public final ConditionalSubscriber<? super T> f39213d;

        public ParallelFilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
            super(predicate);
            this.f39213d = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39211b, subscription)) {
                this.f39211b = subscription;
                this.f39213d.mo289a((Subscription) this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (!this.f39212c) {
                try {
                    if (this.f39210a.test(t)) {
                        return this.f39213d.mo4858b(t);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39212c) {
                this.f39212c = true;
                this.f39213d.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39212c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39212c = true;
            this.f39213d.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {

        /* renamed from: d */
        public final Subscriber<? super T> f39214d;

        public ParallelFilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            super(predicate);
            this.f39214d = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39211b, subscription)) {
                this.f39211b = subscription;
                this.f39214d.mo289a((Subscription) this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (!this.f39212c) {
                try {
                    if (this.f39210a.test(t)) {
                        this.f39214d.mo291a((Subscriber<? super T>) t);
                        return true;
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39212c) {
                this.f39212c = true;
                this.f39214d.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39212c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39212c = true;
            this.f39214d.mo290a(th);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39208a.mo4608a();
    }
}
