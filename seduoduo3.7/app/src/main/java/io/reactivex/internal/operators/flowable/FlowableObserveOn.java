package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableObserveOn<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Scheduler f36636c;

    /* renamed from: d */
    public final boolean f36637d;

    /* renamed from: e */
    public final int f36638e;

    /* loaded from: classes2.dex */
    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {

        /* renamed from: n */
        public final ConditionalSubscriber<? super T> f36652n;

        /* renamed from: o */
        public long f36653o;

        public ObserveOnConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.f36652n = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36644f, subscription)) {
                this.f36644f = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f36649k = 1;
                        this.f36645g = queueSubscription;
                        this.f36647i = true;
                        this.f36652n.mo289a((Subscription) this);
                        return;
                    } else if (a == 2) {
                        this.f36649k = 2;
                        this.f36645g = queueSubscription;
                        this.f36652n.mo289a((Subscription) this);
                        subscription.mo287c(this.f36641c);
                        return;
                    }
                }
                this.f36645g = new SpscArrayQueue(this.f36641c);
                this.f36652n.mo289a((Subscription) this);
                subscription.mo287c(this.f36641c);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: d */
        public void mo5371d() {
            int i;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36652n;
            SimpleQueue<T> simpleQueue = this.f36645g;
            long j = this.f36650l;
            long j2 = this.f36653o;
            int i2 = 1;
            while (true) {
                long j3 = this.f36643e.get();
                while (true) {
                    i = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.f36647i;
                    try {
                        Object obj = (T) simpleQueue.poll();
                        boolean z2 = obj == null;
                        if (!m5373a(z, z2, conditionalSubscriber)) {
                            if (z2) {
                                break;
                            }
                            if (conditionalSubscriber.mo4858b(obj)) {
                                j++;
                            }
                            j2++;
                            if (j2 == this.f36642d) {
                                this.f36644f.mo287c(j2);
                                j2 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f36646h = true;
                        this.f36644f.cancel();
                        simpleQueue.clear();
                        conditionalSubscriber.mo290a(th);
                        this.f36639a.mo124a();
                        return;
                    }
                }
                if (i != 0 || !m5373a(this.f36647i, simpleQueue.isEmpty(), conditionalSubscriber)) {
                    int i3 = get();
                    if (i2 == i3) {
                        this.f36650l = j;
                        this.f36653o = j2;
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        i2 = i3;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: e */
        public void mo5370e() {
            int i = 1;
            while (!this.f36646h) {
                boolean z = this.f36647i;
                this.f36652n.mo291a((ConditionalSubscriber<? super T>) null);
                if (z) {
                    this.f36646h = true;
                    Throwable th = this.f36648j;
                    if (th != null) {
                        this.f36652n.mo290a(th);
                    } else {
                        this.f36652n.mo288c();
                    }
                    this.f36639a.mo124a();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: f */
        public void mo5369f() {
            ConditionalSubscriber<? super T> conditionalSubscriber = this.f36652n;
            SimpleQueue<T> simpleQueue = this.f36645g;
            long j = this.f36650l;
            int i = 1;
            while (true) {
                long j2 = this.f36643e.get();
                while (j != j2) {
                    try {
                        Object obj = (T) simpleQueue.poll();
                        if (!this.f36646h) {
                            if (obj == null) {
                                this.f36646h = true;
                                conditionalSubscriber.mo288c();
                                this.f36639a.mo124a();
                                return;
                            } else if (conditionalSubscriber.mo4858b(obj)) {
                                j++;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f36646h = true;
                        this.f36644f.cancel();
                        conditionalSubscriber.mo290a(th);
                        this.f36639a.mo124a();
                        return;
                    }
                }
                if (!this.f36646h) {
                    if (simpleQueue.isEmpty()) {
                        this.f36646h = true;
                        conditionalSubscriber.mo288c();
                        this.f36639a.mo124a();
                        return;
                    }
                    int i2 = get();
                    if (i == i2) {
                        this.f36650l = j;
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        i = i2;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll = this.f36645g.poll();
            if (!(poll == null || this.f36649k == 1)) {
                long j = this.f36653o + 1;
                if (j == this.f36642d) {
                    this.f36653o = 0L;
                    this.f36644f.mo287c(j);
                } else {
                    this.f36653o = j;
                }
            }
            return poll;
        }
    }

    /* loaded from: classes2.dex */
    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements FlowableSubscriber<T> {

        /* renamed from: n */
        public final Subscriber<? super T> f36654n;

        public ObserveOnSubscriber(Subscriber<? super T> subscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.f36654n = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36644f, subscription)) {
                this.f36644f = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f36649k = 1;
                        this.f36645g = queueSubscription;
                        this.f36647i = true;
                        this.f36654n.mo289a((Subscription) this);
                        return;
                    } else if (a == 2) {
                        this.f36649k = 2;
                        this.f36645g = queueSubscription;
                        this.f36654n.mo289a((Subscription) this);
                        subscription.mo287c(this.f36641c);
                        return;
                    }
                }
                this.f36645g = new SpscArrayQueue(this.f36641c);
                this.f36654n.mo289a((Subscription) this);
                subscription.mo287c(this.f36641c);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: d */
        public void mo5371d() {
            int i;
            Subscriber<? super T> subscriber = this.f36654n;
            SimpleQueue<T> simpleQueue = this.f36645g;
            long j = this.f36650l;
            int i2 = 1;
            while (true) {
                long j2 = this.f36643e.get();
                while (true) {
                    i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.f36647i;
                    try {
                        Object obj = (T) simpleQueue.poll();
                        boolean z2 = obj == null;
                        if (!m5373a(z, z2, subscriber)) {
                            if (z2) {
                                break;
                            }
                            subscriber.mo291a((Subscriber<? super T>) obj);
                            j++;
                            if (j == this.f36642d) {
                                if (j2 != Long.MAX_VALUE) {
                                    j2 = this.f36643e.addAndGet(-j);
                                }
                                this.f36644f.mo287c(j);
                                j = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f36646h = true;
                        this.f36644f.cancel();
                        simpleQueue.clear();
                        subscriber.mo290a(th);
                        this.f36639a.mo124a();
                        return;
                    }
                }
                if (i != 0 || !m5373a(this.f36647i, simpleQueue.isEmpty(), subscriber)) {
                    int i3 = get();
                    if (i2 == i3) {
                        this.f36650l = j;
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        i2 = i3;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: e */
        public void mo5370e() {
            int i = 1;
            while (!this.f36646h) {
                boolean z = this.f36647i;
                this.f36654n.mo291a((Subscriber<? super T>) null);
                if (z) {
                    this.f36646h = true;
                    Throwable th = this.f36648j;
                    if (th != null) {
                        this.f36654n.mo290a(th);
                    } else {
                        this.f36654n.mo288c();
                    }
                    this.f36639a.mo124a();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        /* renamed from: f */
        public void mo5369f() {
            Subscriber<? super T> subscriber = this.f36654n;
            SimpleQueue<T> simpleQueue = this.f36645g;
            long j = this.f36650l;
            int i = 1;
            while (true) {
                long j2 = this.f36643e.get();
                while (j != j2) {
                    try {
                        Object obj = (T) simpleQueue.poll();
                        if (!this.f36646h) {
                            if (obj == null) {
                                this.f36646h = true;
                                subscriber.mo288c();
                                this.f36639a.mo124a();
                                return;
                            }
                            subscriber.mo291a((Subscriber<? super T>) obj);
                            j++;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f36646h = true;
                        this.f36644f.cancel();
                        subscriber.mo290a(th);
                        this.f36639a.mo124a();
                        return;
                    }
                }
                if (!this.f36646h) {
                    if (simpleQueue.isEmpty()) {
                        this.f36646h = true;
                        subscriber.mo288c();
                        this.f36639a.mo124a();
                        return;
                    }
                    int i2 = get();
                    if (i == i2) {
                        this.f36650l = j;
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        i = i2;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll = this.f36645g.poll();
            if (!(poll == null || this.f36649k == 1)) {
                long j = this.f36650l + 1;
                if (j == this.f36642d) {
                    this.f36650l = 0L;
                    this.f36644f.mo287c(j);
                } else {
                    this.f36650l = j;
                }
            }
            return poll;
        }
    }

    public FlowableObserveOn(Flowable<T> flowable, Scheduler scheduler, boolean z, int i) {
        super(flowable);
        this.f36636c = scheduler;
        this.f36637d = z;
        this.f36638e = i;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        Scheduler.Worker b = this.f36636c.mo4526b();
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new ObserveOnConditionalSubscriber((ConditionalSubscriber) subscriber, b, this.f36637d, this.f36638e));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new ObserveOnSubscriber(subscriber, b, this.f36637d, this.f36638e));
        }
    }

    /* loaded from: classes2.dex */
    static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>, Runnable {

        /* renamed from: a */
        public final Scheduler.Worker f36639a;

        /* renamed from: b */
        public final boolean f36640b;

        /* renamed from: c */
        public final int f36641c;

        /* renamed from: d */
        public final int f36642d;

        /* renamed from: e */
        public final AtomicLong f36643e = new AtomicLong();

        /* renamed from: f */
        public Subscription f36644f;

        /* renamed from: g */
        public SimpleQueue<T> f36645g;

        /* renamed from: h */
        public volatile boolean f36646h;

        /* renamed from: i */
        public volatile boolean f36647i;

        /* renamed from: j */
        public Throwable f36648j;

        /* renamed from: k */
        public int f36649k;

        /* renamed from: l */
        public long f36650l;

        /* renamed from: m */
        public boolean f36651m;

        public BaseObserveOnSubscriber(Scheduler.Worker worker, boolean z, int i) {
            this.f36639a = worker;
            this.f36640b = z;
            this.f36641c = i;
            this.f36642d = i - (i >> 2);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            if (!this.f36647i) {
                if (this.f36649k == 2) {
                    m5372g();
                    return;
                }
                if (!this.f36645g.offer(t)) {
                    this.f36644f.cancel();
                    this.f36648j = new MissingBackpressureException("Queue is full?!");
                    this.f36647i = true;
                }
                m5372g();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public final void mo288c() {
            if (!this.f36647i) {
                this.f36647i = true;
                m5372g();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (!this.f36646h) {
                this.f36646h = true;
                this.f36644f.cancel();
                this.f36639a.mo124a();
                if (getAndIncrement() == 0) {
                    this.f36645g.clear();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f36645g.clear();
        }

        /* renamed from: d */
        public abstract void mo5371d();

        /* renamed from: e */
        public abstract void mo5370e();

        /* renamed from: f */
        public abstract void mo5369f();

        /* renamed from: g */
        public final void m5372g() {
            if (getAndIncrement() == 0) {
                this.f36639a.mo4525a(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f36645g.isEmpty();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f36651m) {
                mo5370e();
            } else if (this.f36649k == 1) {
                mo5369f();
            } else {
                mo5371d();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36643e, j);
                m5372g();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo290a(Throwable th) {
            if (this.f36647i) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36648j = th;
            this.f36647i = true;
            m5372g();
        }

        /* renamed from: a */
        public final boolean m5373a(boolean z, boolean z2, Subscriber<?> subscriber) {
            if (this.f36646h) {
                clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!this.f36640b) {
                    Throwable th = this.f36648j;
                    if (th != null) {
                        this.f36646h = true;
                        clear();
                        subscriber.mo290a(th);
                        this.f36639a.mo124a();
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.f36646h = true;
                        subscriber.mo288c();
                        this.f36639a.mo124a();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    this.f36646h = true;
                    Throwable th2 = this.f36648j;
                    if (th2 != null) {
                        subscriber.mo290a(th2);
                    } else {
                        subscriber.mo288c();
                    }
                    this.f36639a.mo124a();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public final int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f36651m = true;
            return 2;
        }
    }
}
