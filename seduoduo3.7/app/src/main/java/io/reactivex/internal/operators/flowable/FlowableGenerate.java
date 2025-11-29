package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableGenerate<T, S> extends Flowable<T> {

    /* renamed from: b */
    public final Callable<S> f36420b;

    /* renamed from: c */
    public final BiFunction<S, Emitter<T>, S> f36421c;

    /* renamed from: d */
    public final Consumer<? super S> f36422d;

    /* loaded from: classes2.dex */
    static final class GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36423a;

        /* renamed from: b */
        public final BiFunction<S, ? super Emitter<T>, S> f36424b;

        /* renamed from: c */
        public final Consumer<? super S> f36425c;

        /* renamed from: d */
        public S f36426d;

        /* renamed from: e */
        public volatile boolean f36427e;

        /* renamed from: f */
        public boolean f36428f;

        /* renamed from: g */
        public boolean f36429g;

        public GeneratorSubscription(Subscriber<? super T> subscriber, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
            this.f36423a = subscriber;
            this.f36424b = biFunction;
            this.f36425c = consumer;
            this.f36426d = s;
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5049a(Throwable th) {
            if (this.f36428f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f36428f = true;
            this.f36423a.mo290a(th);
        }

        /* renamed from: b */
        public final void m5427b(S s) {
            try {
                this.f36425c.accept(s);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4693a(this, j) == 0) {
                S s = this.f36426d;
                BiFunction<S, ? super Emitter<T>, S> biFunction = this.f36424b;
                long j2 = j;
                do {
                    long j3 = 0;
                    while (true) {
                        if (j3 == j2) {
                            j2 = get();
                            if (j3 == j2) {
                                this.f36426d = s;
                                j2 = addAndGet(-j3);
                            }
                        } else if (this.f36427e) {
                            this.f36426d = null;
                            m5427b(s);
                            return;
                        } else {
                            this.f36429g = false;
                            try {
                                s = biFunction.apply(s, this);
                                if (this.f36428f) {
                                    this.f36427e = true;
                                    this.f36426d = null;
                                    m5427b(s);
                                    return;
                                }
                                j3++;
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                this.f36427e = true;
                                this.f36426d = null;
                                mo5049a(th);
                                m5427b(s);
                                return;
                            }
                        }
                    }
                } while (j2 != 0);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36427e) {
                this.f36427e = true;
                if (BackpressureHelper.m4693a(this, 1L) == 0) {
                    S s = this.f36426d;
                    this.f36426d = null;
                    m5427b(s);
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        try {
            subscriber.mo289a((Subscription) new GeneratorSubscription(subscriber, this.f36421c, this.f36422d, this.f36420b.call()));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }
}
