package io.reactivex.processors;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MulticastProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public static final MulticastSubscription[] f39935b = new MulticastSubscription[0];

    /* renamed from: c */
    public static final MulticastSubscription[] f39936c = new MulticastSubscription[0];

    /* renamed from: d */
    public final AtomicInteger f39937d;

    /* renamed from: e */
    public final AtomicReference<Subscription> f39938e;

    /* renamed from: f */
    public final AtomicReference<MulticastSubscription<T>[]> f39939f;

    /* renamed from: g */
    public final AtomicBoolean f39940g;

    /* renamed from: h */
    public final int f39941h;

    /* renamed from: i */
    public final int f39942i;

    /* renamed from: j */
    public final boolean f39943j;

    /* renamed from: k */
    public volatile SimpleQueue<T> f39944k;

    /* renamed from: l */
    public volatile boolean f39945l;

    /* renamed from: m */
    public volatile Throwable f39946m;

    /* renamed from: n */
    public int f39947n;

    /* renamed from: o */
    public int f39948o;

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4706a(this.f39938e, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int a = queueSubscription.mo4461a(3);
                if (a == 1) {
                    this.f39948o = a;
                    this.f39944k = queueSubscription;
                    this.f39945l = true;
                    m4561l();
                    return;
                } else if (a == 2) {
                    this.f39948o = a;
                    this.f39944k = queueSubscription;
                    subscription.mo287c(this.f39941h);
                    return;
                }
            }
            this.f39944k = new SpscArrayQueue(this.f39941h);
            subscription.mo287c(this.f39941h);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        Throwable th;
        MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) multicastSubscription);
        if (m4563a((MulticastSubscription) multicastSubscription)) {
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                m4562b(multicastSubscription);
            } else {
                m4561l();
            }
        } else if ((this.f39940g.get() || !this.f39943j) && (th = this.f39946m) != null) {
            subscriber.mo290a(th);
        } else {
            subscriber.mo288c();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (this.f39940g.compareAndSet(false, true)) {
            this.f39945l = true;
            m4561l();
        }
    }

    /* renamed from: l */
    public void m4561l() {
        int i;
        boolean z;
        T t;
        if (this.f39937d.getAndIncrement() == 0) {
            AtomicReference<MulticastSubscription<T>[]> atomicReference = this.f39939f;
            int i2 = this.f39947n;
            int i3 = this.f39942i;
            int i4 = this.f39948o;
            int i5 = 1;
            while (true) {
                SimpleQueue<T> simpleQueue = this.f39944k;
                if (simpleQueue != null) {
                    MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference.get();
                    if (multicastSubscriptionArr.length != 0) {
                        int length = multicastSubscriptionArr.length;
                        long j = -1;
                        long j2 = -1;
                        int i6 = 0;
                        while (i6 < length) {
                            MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr[i6];
                            long j3 = multicastSubscription.get();
                            if (j3 >= 0) {
                                if (j2 == j) {
                                    j2 = j3 - multicastSubscription.f39951c;
                                } else {
                                    j2 = Math.min(j2, j3 - multicastSubscription.f39951c);
                                }
                            }
                            i6++;
                            j = -1;
                        }
                        int i7 = i2;
                        while (true) {
                            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                            if (i <= 0) {
                                break;
                            }
                            MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                            if (multicastSubscriptionArr2 == f39936c) {
                                simpleQueue.clear();
                                return;
                            } else if (multicastSubscriptionArr != multicastSubscriptionArr2) {
                                break;
                            } else {
                                try {
                                    z = this.f39945l;
                                    t = simpleQueue.poll();
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    SubscriptionHelper.m4709a(this.f39938e);
                                    t = null;
                                    this.f39946m = th;
                                    this.f39945l = true;
                                    z = true;
                                }
                                boolean z2 = t == null;
                                if (z && z2) {
                                    Throwable th2 = this.f39946m;
                                    if (th2 != null) {
                                        for (MulticastSubscription<T> multicastSubscription2 : atomicReference.getAndSet(f39936c)) {
                                            multicastSubscription2.m4559a(th2);
                                        }
                                        return;
                                    }
                                    for (MulticastSubscription<T> multicastSubscription3 : atomicReference.getAndSet(f39936c)) {
                                        multicastSubscription3.m4558b();
                                    }
                                    return;
                                } else if (z2) {
                                    break;
                                } else {
                                    for (MulticastSubscription<T> multicastSubscription4 : multicastSubscriptionArr) {
                                        multicastSubscription4.m4560a((MulticastSubscription<T>) t);
                                    }
                                    j2--;
                                    if (i4 != 1) {
                                        int i8 = i7 + 1;
                                        if (i8 == i3) {
                                            this.f39938e.get().mo287c(i3);
                                            i7 = 0;
                                        } else {
                                            i7 = i8;
                                        }
                                    }
                                }
                            }
                        }
                        if (i == 0) {
                            MulticastSubscription<T>[] multicastSubscriptionArr3 = atomicReference.get();
                            if (multicastSubscriptionArr3 == f39936c) {
                                simpleQueue.clear();
                                return;
                            } else if (multicastSubscriptionArr != multicastSubscriptionArr3) {
                                i2 = i7;
                            } else if (this.f39945l && simpleQueue.isEmpty()) {
                                Throwable th3 = this.f39946m;
                                if (th3 != null) {
                                    for (MulticastSubscription<T> multicastSubscription5 : atomicReference.getAndSet(f39936c)) {
                                        multicastSubscription5.m4559a(th3);
                                    }
                                    return;
                                }
                                for (MulticastSubscription<T> multicastSubscription6 : atomicReference.getAndSet(f39936c)) {
                                    multicastSubscription6.m4558b();
                                }
                                return;
                            }
                        }
                        i2 = i7;
                    }
                }
                i5 = this.f39937d.addAndGet(-i5);
                if (i5 == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MulticastSubscription<T> extends AtomicLong implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39949a;

        /* renamed from: b */
        public final MulticastProcessor<T> f39950b;

        /* renamed from: c */
        public long f39951c;

        public MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.f39949a = subscriber;
            this.f39950b = multicastProcessor;
        }

        /* renamed from: a */
        public void m4560a(T t) {
            if (get() != Long.MIN_VALUE) {
                this.f39951c++;
                this.f39949a.mo291a((Subscriber<? super T>) t);
            }
        }

        /* renamed from: b */
        public void m4558b() {
            if (get() != Long.MIN_VALUE) {
                this.f39949a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.m4703b(j)) {
                do {
                    j2 = get();
                    if (j2 != Long.MIN_VALUE) {
                        j3 = Long.MAX_VALUE;
                        if (j2 != Long.MAX_VALUE) {
                            long j4 = j2 + j;
                            if (j4 >= 0) {
                                j3 = j4;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } while (!compareAndSet(j2, j3));
                this.f39950b.m4561l();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f39950b.m4562b(this);
            }
        }

        /* renamed from: a */
        public void m4559a(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f39949a.mo290a(th);
            }
        }
    }

    /* renamed from: b */
    public void m4562b(MulticastSubscription<T> multicastSubscription) {
        while (true) {
            MulticastSubscription<T>[] multicastSubscriptionArr = this.f39939f.get();
            int length = multicastSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (multicastSubscriptionArr[i2] == multicastSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length != 1) {
                        MulticastSubscription<T>[] multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                        System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i);
                        System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr2, i, (length - i) - 1);
                        if (this.f39939f.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2)) {
                            return;
                        }
                    } else if (this.f39943j) {
                        if (this.f39939f.compareAndSet(multicastSubscriptionArr, f39936c)) {
                            SubscriptionHelper.m4709a(this.f39938e);
                            this.f39940g.set(true);
                            return;
                        }
                    } else if (this.f39939f.compareAndSet(multicastSubscriptionArr, f39935b)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f39940g.get()) {
            if (this.f39948o == 0) {
                ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                if (!this.f39944k.offer(t)) {
                    SubscriptionHelper.m4709a(this.f39938e);
                    mo290a((Throwable) new MissingBackpressureException());
                    return;
                }
            }
            m4561l();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39940g.compareAndSet(false, true)) {
            this.f39946m = th;
            this.f39945l = true;
            m4561l();
            return;
        }
        RxJavaPlugins.m4582b(th);
    }

    /* renamed from: a */
    public boolean m4563a(MulticastSubscription<T> multicastSubscription) {
        MulticastSubscription<T>[] multicastSubscriptionArr;
        MulticastSubscription<T>[] multicastSubscriptionArr2;
        do {
            multicastSubscriptionArr = this.f39939f.get();
            if (multicastSubscriptionArr == f39936c) {
                return false;
            }
            int length = multicastSubscriptionArr.length;
            multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
            multicastSubscriptionArr2[length] = multicastSubscription;
        } while (!this.f39939f.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
        return true;
    }
}
