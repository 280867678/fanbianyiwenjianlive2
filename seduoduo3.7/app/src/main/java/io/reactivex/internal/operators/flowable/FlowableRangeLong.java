package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRangeLong extends Flowable<Long> {

    /* renamed from: b */
    public final long f36756b;

    /* renamed from: c */
    public final long f36757c;

    /* loaded from: classes2.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {

        /* renamed from: a */
        public final long f36758a;

        /* renamed from: b */
        public long f36759b;

        /* renamed from: c */
        public volatile boolean f36760c;

        public BaseRangeSubscription(long j, long j2) {
            this.f36759b = j;
            this.f36758a = j2;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public final int mo4461a(int i) {
            return i & 1;
        }

        /* renamed from: a */
        public abstract void mo5350a(long j);

        /* renamed from: b */
        public abstract void mo5349b();

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4693a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    mo5349b();
                } else {
                    mo5350a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f36760c = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f36759b = this.f36758a;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f36759b == this.f36758a;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final Long poll() {
            long j = this.f36759b;
            if (j == this.f36758a) {
                return null;
            }
            this.f36759b = 1 + j;
            return Long.valueOf(j);
        }
    }

    /* loaded from: classes2.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {

        /* renamed from: d */
        public final ConditionalSubscriber<? super Long> f36761d;

        public RangeConditionalSubscription(ConditionalSubscriber<? super Long> conditionalSubscriber, long j, long j2) {
            super(j, j2);
            this.f36761d = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* renamed from: a */
        public void mo5350a(long j) {
            long j2 = this.f36758a;
            long j3 = this.f36759b;
            ConditionalSubscriber<? super Long> conditionalSubscriber = this.f36761d;
            long j4 = j3;
            long j5 = j;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j5 || j4 == j2) {
                        if (j4 != j2) {
                            j5 = get();
                            if (j6 == j5) {
                                this.f36759b = j4;
                                j5 = addAndGet(-j6);
                            }
                        } else if (!this.f36760c) {
                            conditionalSubscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36760c) {
                        if (conditionalSubscriber.mo4858b(Long.valueOf(j4))) {
                            j6++;
                        }
                        j4++;
                    } else {
                        return;
                    }
                }
            } while (j5 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* renamed from: b */
        public void mo5349b() {
            long j = this.f36758a;
            ConditionalSubscriber<? super Long> conditionalSubscriber = this.f36761d;
            for (long j2 = this.f36759b; j2 != j; j2++) {
                if (!this.f36760c) {
                    conditionalSubscriber.mo4858b(Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.f36760c) {
                conditionalSubscriber.mo288c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class RangeSubscription extends BaseRangeSubscription {

        /* renamed from: d */
        public final Subscriber<? super Long> f36762d;

        public RangeSubscription(Subscriber<? super Long> subscriber, long j, long j2) {
            super(j, j2);
            this.f36762d = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* renamed from: a */
        public void mo5350a(long j) {
            long j2 = this.f36758a;
            long j3 = this.f36759b;
            Subscriber<? super Long> subscriber = this.f36762d;
            long j4 = j3;
            long j5 = j;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j5 || j4 == j2) {
                        if (j4 != j2) {
                            j5 = get();
                            if (j6 == j5) {
                                this.f36759b = j4;
                                j5 = addAndGet(-j6);
                            }
                        } else if (!this.f36760c) {
                            subscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36760c) {
                        subscriber.mo291a((Subscriber<? super Long>) Long.valueOf(j4));
                        j6++;
                        j4++;
                    } else {
                        return;
                    }
                }
            } while (j5 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* renamed from: b */
        public void mo5349b() {
            long j = this.f36758a;
            Subscriber<? super Long> subscriber = this.f36762d;
            for (long j2 = this.f36759b; j2 != j; j2++) {
                if (!this.f36760c) {
                    subscriber.mo291a((Subscriber<? super Long>) Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.f36760c) {
                subscriber.mo288c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Long> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo289a((Subscription) new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.f36756b, this.f36757c));
        } else {
            subscriber.mo289a((Subscription) new RangeSubscription(subscriber, this.f36756b, this.f36757c));
        }
    }
}
