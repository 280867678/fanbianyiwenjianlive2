package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFromArray<T> extends Flowable<T> {

    /* renamed from: b */
    public final T[] f36400b;

    /* loaded from: classes2.dex */
    static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {

        /* renamed from: d */
        public final ConditionalSubscriber<? super T> f36401d;

        public ArrayConditionalSubscription(ConditionalSubscriber<? super T> conditionalSubscriber, T[] tArr) {
            super(tArr);
            this.f36401d = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* renamed from: a */
        public void mo5432a(long j) {
            T[] tArr = this.f36403a;
            int length = tArr.length;
            int i = this.f36404b;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36401d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i == length) {
                        if (i != length) {
                            j2 = get();
                            if (j3 == j2) {
                                this.f36404b = i;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.f36405c) {
                            conditionalSubscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36405c) {
                        T t = tArr[i];
                        if (t == null) {
                            conditionalSubscriber.mo290a((Throwable) new NullPointerException("The element at index " + i + " is null"));
                            return;
                        }
                        if (conditionalSubscriber.mo4858b(t)) {
                            j3++;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* renamed from: b */
        public void mo5431b() {
            T[] tArr = this.f36403a;
            int length = tArr.length;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36401d;
            for (int i = this.f36404b; i != length; i++) {
                if (!this.f36405c) {
                    T t = tArr[i];
                    if (t == null) {
                        conditionalSubscriber.mo290a((Throwable) new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    conditionalSubscriber.mo4858b(t);
                } else {
                    return;
                }
            }
            if (!this.f36405c) {
                conditionalSubscriber.mo288c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ArraySubscription<T> extends BaseArraySubscription<T> {

        /* renamed from: d */
        public final Subscriber<? super T> f36402d;

        public ArraySubscription(Subscriber<? super T> subscriber, T[] tArr) {
            super(tArr);
            this.f36402d = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* renamed from: a */
        public void mo5432a(long j) {
            T[] tArr = this.f36403a;
            int length = tArr.length;
            int i = this.f36404b;
            Subscriber<? super T> subscriber = this.f36402d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i == length) {
                        if (i != length) {
                            j2 = get();
                            if (j3 == j2) {
                                this.f36404b = i;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.f36405c) {
                            subscriber.mo288c();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.f36405c) {
                        T t = tArr[i];
                        if (t == null) {
                            subscriber.mo290a((Throwable) new NullPointerException("The element at index " + i + " is null"));
                            return;
                        }
                        subscriber.mo291a((Subscriber<? super T>) t);
                        j3++;
                        i++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* renamed from: b */
        public void mo5431b() {
            T[] tArr = this.f36403a;
            int length = tArr.length;
            Subscriber<? super T> subscriber = this.f36402d;
            for (int i = this.f36404b; i != length; i++) {
                if (!this.f36405c) {
                    T t = tArr[i];
                    if (t == null) {
                        subscriber.mo290a((Throwable) new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    subscriber.mo291a((Subscriber<? super T>) t);
                } else {
                    return;
                }
            }
            if (!this.f36405c) {
                subscriber.mo288c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {

        /* renamed from: a */
        public final T[] f36403a;

        /* renamed from: b */
        public int f36404b;

        /* renamed from: c */
        public volatile boolean f36405c;

        public BaseArraySubscription(T[] tArr) {
            this.f36403a = tArr;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public final int mo4461a(int i) {
            return i & 1;
        }

        /* renamed from: a */
        public abstract void mo5432a(long j);

        /* renamed from: b */
        public abstract void mo5431b();

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4693a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    mo5431b();
                } else {
                    mo5432a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f36405c = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f36404b = this.f36403a.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f36404b == this.f36403a.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final T poll() {
            int i = this.f36404b;
            T[] tArr = this.f36403a;
            if (i == tArr.length) {
                return null;
            }
            this.f36404b = i + 1;
            T t = tArr[i];
            ObjectHelper.m5573a((Object) t, "array element is null");
            return t;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo289a((Subscription) new ArrayConditionalSubscription((ConditionalSubscriber) subscriber, this.f36400b));
        } else {
            subscriber.mo289a((Subscription) new ArraySubscription(subscriber, this.f36400b));
        }
    }
}
