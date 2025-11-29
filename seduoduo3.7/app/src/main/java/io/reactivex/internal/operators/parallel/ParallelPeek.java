package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelPeek<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39288a;

    /* renamed from: b */
    public final Consumer<? super T> f39289b;

    /* renamed from: c */
    public final Consumer<? super T> f39290c;

    /* renamed from: d */
    public final Consumer<? super Throwable> f39291d;

    /* renamed from: e */
    public final Action f39292e;

    /* renamed from: f */
    public final Action f39293f;

    /* renamed from: g */
    public final Consumer<? super Subscription> f39294g;

    /* renamed from: h */
    public final LongConsumer f39295h;

    /* renamed from: i */
    public final Action f39296i;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super T>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                subscriberArr2[i] = new ParallelPeekSubscriber(subscriberArr[i], this);
            }
            this.f39288a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39297a;

        /* renamed from: b */
        public final ParallelPeek<T> f39298b;

        /* renamed from: c */
        public Subscription f39299c;

        /* renamed from: d */
        public boolean f39300d;

        public ParallelPeekSubscriber(Subscriber<? super T> subscriber, ParallelPeek<T> parallelPeek) {
            this.f39297a = subscriber;
            this.f39298b = parallelPeek;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39299c, subscription)) {
                this.f39299c = subscription;
                try {
                    this.f39298b.f39294g.accept(subscription);
                    this.f39297a.mo289a((Subscription) this);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    subscription.cancel();
                    this.f39297a.mo289a((Subscription) EmptySubscription.INSTANCE);
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            try {
                this.f39298b.f39295h.accept(j);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            this.f39299c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            try {
                this.f39298b.f39296i.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            this.f39299c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39300d) {
                this.f39300d = true;
                try {
                    this.f39298b.f39292e.run();
                    this.f39297a.mo288c();
                    try {
                        this.f39298b.f39293f.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        RxJavaPlugins.m4582b(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f39297a.mo290a(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39300d) {
                try {
                    this.f39298b.f39289b.accept(t);
                    this.f39297a.mo291a((Subscriber<? super T>) t);
                    try {
                        this.f39298b.f39290c.accept(t);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        mo290a(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    mo290a(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39300d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39300d = true;
            try {
                this.f39298b.f39291d.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f39297a.mo290a(th);
            try {
                this.f39298b.f39293f.run();
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(th3);
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39288a.mo4608a();
    }
}
