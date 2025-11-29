package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFromIterable<T> extends Flowable<T> {

    /* renamed from: b */
    public final Iterable<? extends T> f36410b;

    /* loaded from: classes2.dex */
    static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {

        /* renamed from: a */
        public Iterator<? extends T> f36411a;

        /* renamed from: b */
        public volatile boolean f36412b;

        /* renamed from: c */
        public boolean f36413c;

        public BaseRangeSubscription(Iterator<? extends T> it) {
            this.f36411a = it;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public final int mo4461a(int i) {
            return i & 1;
        }

        /* renamed from: a */
        public abstract void mo5429a(long j);

        /* renamed from: b */
        public abstract void mo5428b();

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j) && BackpressureHelper.m4693a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    mo5428b();
                } else {
                    mo5429a(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f36412b = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f36411a = null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f36411a;
            return it == null || !it.hasNext();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public final T poll() {
            Iterator<? extends T> it = this.f36411a;
            if (it == null) {
                return null;
            }
            if (!this.f36413c) {
                this.f36413c = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f36411a.next();
            ObjectHelper.m5573a((Object) next, "Iterator.next() returned a null value");
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {

        /* renamed from: d */
        public final ConditionalSubscriber<? super T> f36414d;

        public IteratorConditionalSubscription(ConditionalSubscriber<? super T> conditionalSubscriber, Iterator<? extends T> it) {
            super(it);
            this.f36414d = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* renamed from: a */
        public void mo5429a(long j) {
            Iterator<? extends T> it = this.f36411a;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36414d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2) {
                        j2 = get();
                        if (j3 == j2) {
                            j2 = addAndGet(-j3);
                        }
                    } else if (!this.f36412b) {
                        try {
                            Object obj = (T) it.next();
                            if (!this.f36412b) {
                                if (obj == null) {
                                    conditionalSubscriber.mo290a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                boolean b = conditionalSubscriber.mo4858b(obj);
                                if (!this.f36412b) {
                                    try {
                                        if (!it.hasNext()) {
                                            if (!this.f36412b) {
                                                conditionalSubscriber.mo288c();
                                                return;
                                            }
                                            return;
                                        } else if (b) {
                                            j3++;
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        conditionalSubscriber.mo290a(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            conditionalSubscriber.mo290a(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* renamed from: b */
        public void mo5428b() {
            Iterator<? extends T> it = this.f36411a;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36414d;
            while (!this.f36412b) {
                try {
                    Object obj = (T) it.next();
                    if (!this.f36412b) {
                        if (obj == null) {
                            conditionalSubscriber.mo290a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        conditionalSubscriber.mo4858b(obj);
                        if (!this.f36412b) {
                            try {
                                if (!it.hasNext()) {
                                    if (!this.f36412b) {
                                        conditionalSubscriber.mo288c();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                conditionalSubscriber.mo290a(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    conditionalSubscriber.mo290a(th2);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {

        /* renamed from: d */
        public final Subscriber<? super T> f36415d;

        public IteratorSubscription(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
            super(it);
            this.f36415d = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* renamed from: a */
        public void mo5429a(long j) {
            Iterator<? extends T> it = this.f36411a;
            Subscriber<? super T> subscriber = this.f36415d;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2) {
                        j2 = get();
                        if (j3 == j2) {
                            j2 = addAndGet(-j3);
                        }
                    } else if (!this.f36412b) {
                        try {
                            Object obj = (T) it.next();
                            if (!this.f36412b) {
                                if (obj == null) {
                                    subscriber.mo290a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                subscriber.mo291a((Subscriber<? super T>) obj);
                                if (!this.f36412b) {
                                    try {
                                        if (it.hasNext()) {
                                            j3++;
                                        } else if (!this.f36412b) {
                                            subscriber.mo288c();
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        subscriber.mo290a(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            subscriber.mo290a(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* renamed from: b */
        public void mo5428b() {
            Iterator<? extends T> it = this.f36411a;
            Subscriber<? super T> subscriber = this.f36415d;
            while (!this.f36412b) {
                try {
                    Object obj = (T) it.next();
                    if (!this.f36412b) {
                        if (obj == null) {
                            subscriber.mo290a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        subscriber.mo291a((Subscriber<? super T>) obj);
                        if (!this.f36412b) {
                            try {
                                if (!it.hasNext()) {
                                    if (!this.f36412b) {
                                        subscriber.mo288c();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                subscriber.mo290a(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    subscriber.mo290a(th2);
                    return;
                }
            }
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.f36410b = iterable;
    }

    /* renamed from: a */
    public static <T> void m5430a(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.m4717a(subscriber);
            } else if (subscriber instanceof ConditionalSubscriber) {
                subscriber.mo289a((Subscription) new IteratorConditionalSubscription((ConditionalSubscriber) subscriber, it));
            } else {
                subscriber.mo289a((Subscription) new IteratorSubscription(subscriber, it));
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        try {
            m5430a(subscriber, this.f36410b.iterator());
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }
}
