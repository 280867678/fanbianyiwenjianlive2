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
public final class FlowableRange extends Flowable<Integer> {

    /* renamed from: b */
    public final int f36749b;

    /* renamed from: c */
    public final int f36750c;

    /* loaded from: classes2.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {

        /* renamed from: a */
        public final int f36751a;

        /* renamed from: b */
        public int f36752b;

        /* renamed from: c */
        public volatile boolean f36753c;

        public BaseRangeSubscription(int i, int i2) {
            this.f36752b = i;
            this.f36751a = i2;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public final int mo4461a(int i) {
            return i & 1;
        }

        /* renamed from: a */
        public abstract void mo5352a(long j);

        /* renamed from: b */
        public abstract void mo5351b();

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4693a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    mo5351b();
                } else {
                    mo5352a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f36753c = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f36752b = this.f36751a;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f36752b == this.f36751a;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final Integer poll() {
            int i = this.f36752b;
            if (i == this.f36751a) {
                return null;
            }
            this.f36752b = i + 1;
            return Integer.valueOf(i);
        }
    }

    /* loaded from: classes2.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {

        /* renamed from: d */
        public final ConditionalSubscriber<? super Integer> f36754d;

        public RangeConditionalSubscription(ConditionalSubscriber<? super Integer> conditionalSubscriber, int i, int i2) {
            super(i, i2);
            this.f36754d = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* renamed from: a */
        public void mo5352a(long j) {
            int i = this.f36751a;
            int i2 = this.f36752b;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.f36754d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i2 == i) {
                        if (i2 != i) {
                            j2 = get();
                            if (j3 == j2) {
                                this.f36752b = i2;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.f36753c) {
                            conditionalSubscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36753c) {
                        if (conditionalSubscriber.mo4858b(Integer.valueOf(i2))) {
                            j3++;
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* renamed from: b */
        public void mo5351b() {
            int i = this.f36751a;
            ConditionalSubscriber<? super Integer> conditionalSubscriber = this.f36754d;
            for (int i2 = this.f36752b; i2 != i; i2++) {
                if (!this.f36753c) {
                    conditionalSubscriber.mo4858b(Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.f36753c) {
                conditionalSubscriber.mo288c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class RangeSubscription extends BaseRangeSubscription {

        /* renamed from: d */
        public final Subscriber<? super Integer> f36755d;

        public RangeSubscription(Subscriber<? super Integer> subscriber, int i, int i2) {
            super(i, i2);
            this.f36755d = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* renamed from: a */
        public void mo5352a(long j) {
            int i = this.f36751a;
            int i2 = this.f36752b;
            Subscriber<? super Integer> subscriber = this.f36755d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i2 == i) {
                        if (i2 != i) {
                            j2 = get();
                            if (j3 == j2) {
                                this.f36752b = i2;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.f36753c) {
                            subscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36753c) {
                        subscriber.mo291a((Subscriber<? super Integer>) Integer.valueOf(i2));
                        j3++;
                        i2++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* renamed from: b */
        public void mo5351b() {
            int i = this.f36751a;
            Subscriber<? super Integer> subscriber = this.f36755d;
            for (int i2 = this.f36752b; i2 != i; i2++) {
                if (!this.f36753c) {
                    subscriber.mo291a((Subscriber<? super Integer>) Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.f36753c) {
                subscriber.mo288c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Integer> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo289a((Subscription) new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.f36749b, this.f36750c));
        } else {
            subscriber.mo289a((Subscription) new RangeSubscription(subscriber, this.f36749b, this.f36750c));
        }
    }
}
