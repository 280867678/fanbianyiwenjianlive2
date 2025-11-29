package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class UnicastProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public final SpscLinkedArrayQueue<T> f39996b;

    /* renamed from: c */
    public final AtomicReference<Runnable> f39997c;

    /* renamed from: d */
    public final boolean f39998d;

    /* renamed from: e */
    public volatile boolean f39999e;

    /* renamed from: f */
    public Throwable f40000f;

    /* renamed from: g */
    public final AtomicReference<Subscriber<? super T>> f40001g;

    /* renamed from: h */
    public volatile boolean f40002h;

    /* renamed from: i */
    public final AtomicBoolean f40003i;

    /* renamed from: j */
    public final BasicIntQueueSubscription<T> f40004j;

    /* renamed from: k */
    public final AtomicLong f40005k;

    /* renamed from: l */
    public boolean f40006l;

    /* loaded from: classes2.dex */
    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        public UnicastQueueSubscription() {
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f40006l = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(UnicastProcessor.this.f40005k, j);
                UnicastProcessor.this.m4531n();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!UnicastProcessor.this.f40002h) {
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                unicastProcessor.f40002h = true;
                unicastProcessor.m4532m();
                UnicastProcessor unicastProcessor2 = UnicastProcessor.this;
                if (!unicastProcessor2.f40006l && unicastProcessor2.f40004j.getAndIncrement() == 0) {
                    UnicastProcessor.this.f39996b.clear();
                    UnicastProcessor.this.f40001g.lazySet(null);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            UnicastProcessor.this.f39996b.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return UnicastProcessor.this.f39996b.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            return UnicastProcessor.this.f39996b.poll();
        }
    }

    public UnicastProcessor(int i) {
        this(i, null, true);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> UnicastProcessor<T> m4539a(int i, Runnable runnable) {
        ObjectHelper.m5573a(runnable, "onTerminate");
        return new UnicastProcessor<>(i, runnable);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public static <T> UnicastProcessor<T> m4537b(int i) {
        return new UnicastProcessor<>(i);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: l */
    public static <T> UnicastProcessor<T> m4533l() {
        return new UnicastProcessor<>(Flowable.m5733e());
    }

    /* renamed from: c */
    public void m4535c(Subscriber<? super T> subscriber) {
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f39996b;
        int i = 1;
        boolean z = !this.f39998d;
        while (!this.f40002h) {
            boolean z2 = this.f39999e;
            if (!z || !z2 || this.f40000f == null) {
                subscriber.mo291a((Subscriber<? super T>) null);
                if (z2) {
                    this.f40001g.lazySet(null);
                    Throwable th = this.f40000f;
                    if (th != null) {
                        subscriber.mo290a(th);
                        return;
                    } else {
                        subscriber.mo288c();
                        return;
                    }
                } else {
                    i = this.f40004j.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueue.clear();
                this.f40001g.lazySet(null);
                subscriber.mo290a(this.f40000f);
                return;
            }
        }
        spscLinkedArrayQueue.clear();
        this.f40001g.lazySet(null);
    }

    /* renamed from: d */
    public void m4534d(Subscriber<? super T> subscriber) {
        int i;
        long j;
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f39996b;
        boolean z = !this.f39998d;
        int i2 = 1;
        while (true) {
            long j2 = this.f40005k.get();
            long j3 = 0;
            while (true) {
                i = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                if (i == 0) {
                    j = j3;
                    break;
                }
                boolean z2 = this.f39999e;
                T poll = spscLinkedArrayQueue.poll();
                boolean z3 = poll == null;
                j = j3;
                if (!m4538a(z, z2, z3, subscriber, spscLinkedArrayQueue)) {
                    if (z3) {
                        break;
                    }
                    subscriber.mo291a((Subscriber<? super T>) poll);
                    j3 = 1 + j;
                } else {
                    return;
                }
            }
            if (i != 0 || !m4538a(z, this.f39999e, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                if (!(j == 0 || j2 == Long.MAX_VALUE)) {
                    this.f40005k.addAndGet(-j);
                }
                i2 = this.f40004j.addAndGet(-i2);
                if (i2 == 0) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    public void m4532m() {
        Runnable andSet = this.f39997c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    /* renamed from: n */
    public void m4531n() {
        if (this.f40004j.getAndIncrement() == 0) {
            int i = 1;
            Subscriber<? super T> subscriber = this.f40001g.get();
            while (subscriber == null) {
                i = this.f40004j.addAndGet(-i);
                if (i != 0) {
                    subscriber = this.f40001g.get();
                } else {
                    return;
                }
            }
            if (this.f40006l) {
                m4535c((Subscriber) subscriber);
            } else {
                m4534d((Subscriber) subscriber);
            }
        }
    }

    public UnicastProcessor(int i, Runnable runnable) {
        this(i, runnable, true);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (this.f40003i.get() || !this.f40003i.compareAndSet(false, true)) {
            EmptySubscription.m4718a(new IllegalStateException("This processor allows only a single Subscriber"), subscriber);
            return;
        }
        subscriber.mo289a((Subscription) this.f40004j);
        this.f40001g.set(subscriber);
        if (this.f40002h) {
            this.f40001g.lazySet(null);
        } else {
            m4531n();
        }
    }

    public UnicastProcessor(int i, Runnable runnable, boolean z) {
        ObjectHelper.m5576a(i, "capacityHint");
        this.f39996b = new SpscLinkedArrayQueue<>(i);
        this.f39997c = new AtomicReference<>(runnable);
        this.f39998d = z;
        this.f40001g = new AtomicReference<>();
        this.f40003i = new AtomicBoolean();
        this.f40004j = new UnicastQueueSubscription();
        this.f40005k = new AtomicLong();
    }

    /* renamed from: a */
    public boolean m4538a(boolean z, boolean z2, boolean z3, Subscriber<? super T> subscriber, SpscLinkedArrayQueue<T> spscLinkedArrayQueue) {
        if (this.f40002h) {
            spscLinkedArrayQueue.clear();
            this.f40001g.lazySet(null);
            return true;
        } else if (!z2) {
            return false;
        } else {
            if (z && this.f40000f != null) {
                spscLinkedArrayQueue.clear();
                this.f40001g.lazySet(null);
                subscriber.mo290a(this.f40000f);
                return true;
            } else if (!z3) {
                return false;
            } else {
                Throwable th = this.f40000f;
                this.f40001g.lazySet(null);
                if (th != null) {
                    subscriber.mo290a(th);
                } else {
                    subscriber.mo288c();
                }
                return true;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39999e || this.f40002h) {
            subscription.cancel();
        } else {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f39999e && !this.f40002h) {
            this.f39996b.offer(t);
            m4531n();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39999e && !this.f40002h) {
            this.f39999e = true;
            m4532m();
            m4531n();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39999e || this.f40002h) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40000f = th;
        this.f39999e = true;
        m4532m();
        m4531n();
    }
}
