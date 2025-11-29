package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T> {

    /* renamed from: c */
    public static final CacheSubscription[] f36017c = new CacheSubscription[0];

    /* renamed from: d */
    public static final CacheSubscription[] f36018d = new CacheSubscription[0];

    /* renamed from: e */
    public final AtomicBoolean f36019e;

    /* renamed from: f */
    public final int f36020f;

    /* renamed from: g */
    public final AtomicReference<CacheSubscription<T>[]> f36021g;

    /* renamed from: h */
    public volatile long f36022h;

    /* renamed from: i */
    public final Node<T> f36023i;

    /* renamed from: j */
    public Node<T> f36024j;

    /* renamed from: k */
    public int f36025k;

    /* renamed from: l */
    public Throwable f36026l;

    /* renamed from: m */
    public volatile boolean f36027m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CacheSubscription<T> extends AtomicInteger implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36028a;

        /* renamed from: b */
        public final FlowableCache<T> f36029b;

        /* renamed from: c */
        public final AtomicLong f36030c = new AtomicLong();

        /* renamed from: d */
        public Node<T> f36031d;

        /* renamed from: e */
        public int f36032e;

        /* renamed from: f */
        public long f36033f;

        public CacheSubscription(Subscriber<? super T> subscriber, FlowableCache<T> flowableCache) {
            this.f36028a = subscriber;
            this.f36029b = flowableCache;
            this.f36031d = flowableCache.f36023i;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4691b(this.f36030c, j);
                this.f36029b.m5506c((CacheSubscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f36030c.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f36029b.m5507b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<T> {

        /* renamed from: a */
        public final T[] f36034a;

        /* renamed from: b */
        public volatile Node<T> f36035b;

        public Node(int i) {
            this.f36034a = (T[]) new Object[i];
        }
    }

    /* renamed from: a */
    public void m5508a(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription<T>[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.f36021g.get();
            if (cacheSubscriptionArr != f36018d) {
                int length = cacheSubscriptionArr.length;
                cacheSubscriptionArr2 = new CacheSubscription[length + 1];
                System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
                cacheSubscriptionArr2[length] = cacheSubscription;
            } else {
                return;
            }
        } while (!this.f36021g.compareAndSet(cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        CacheSubscription<T> cacheSubscription = new CacheSubscription<>(subscriber, this);
        subscriber.mo289a((Subscription) cacheSubscription);
        m5508a((CacheSubscription) cacheSubscription);
        if (this.f36019e.get() || !this.f36019e.compareAndSet(false, true)) {
            m5506c((CacheSubscription) cacheSubscription);
        } else {
            this.f35855b.m5745a((FlowableSubscriber) this);
        }
    }

    /* renamed from: c */
    public void m5506c(CacheSubscription<T> cacheSubscription) {
        if (cacheSubscription.getAndIncrement() == 0) {
            long j = cacheSubscription.f36033f;
            int i = cacheSubscription.f36032e;
            Node<T> node = cacheSubscription.f36031d;
            AtomicLong atomicLong = cacheSubscription.f36030c;
            Subscriber<? super T> subscriber = cacheSubscription.f36028a;
            int i2 = this.f36020f;
            Node<T> node2 = node;
            int i3 = i;
            int i4 = 1;
            while (true) {
                boolean z = this.f36027m;
                int i5 = 0;
                boolean z2 = this.f36022h == j;
                if (!z || !z2) {
                    if (!z2) {
                        long j2 = atomicLong.get();
                        if (j2 == Long.MIN_VALUE) {
                            cacheSubscription.f36031d = null;
                            return;
                        } else if (j2 != j) {
                            if (i3 == i2) {
                                node2 = node2.f36035b;
                            } else {
                                i5 = i3;
                            }
                            subscriber.mo291a((Subscriber<? super T>) node2.f36034a[i5]);
                            i3 = i5 + 1;
                            j++;
                        }
                    }
                    cacheSubscription.f36033f = j;
                    cacheSubscription.f36032e = i3;
                    cacheSubscription.f36031d = node2;
                    i4 = cacheSubscription.addAndGet(-i4);
                    if (i4 == 0) {
                        return;
                    }
                } else {
                    cacheSubscription.f36031d = null;
                    Throwable th = this.f36026l;
                    if (th != null) {
                        subscriber.mo290a(th);
                        return;
                    } else {
                        subscriber.mo288c();
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m5507b(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription<T>[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = this.f36021g.get();
            int length = cacheSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (cacheSubscriptionArr[i2] == cacheSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        cacheSubscriptionArr2 = f36017c;
                    } else {
                        CacheSubscription<T>[] cacheSubscriptionArr3 = new CacheSubscription[length - 1];
                        System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr3, 0, i);
                        System.arraycopy(cacheSubscriptionArr, i + 1, cacheSubscriptionArr3, i, (length - i) - 1);
                        cacheSubscriptionArr2 = cacheSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f36021g.compareAndSet(cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        subscription.mo287c(Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        int i = this.f36025k;
        if (i == this.f36020f) {
            Node<T> node = new Node<>(i);
            node.f36034a[0] = t;
            this.f36025k = 1;
            this.f36024j.f36035b = node;
            this.f36024j = node;
        } else {
            this.f36024j.f36034a[i] = t;
            this.f36025k = i + 1;
        }
        this.f36022h++;
        for (CacheSubscription<T> cacheSubscription : this.f36021g.get()) {
            m5506c((CacheSubscription) cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f36027m) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f36026l = th;
        this.f36027m = true;
        for (CacheSubscription<T> cacheSubscription : this.f36021g.getAndSet(f36018d)) {
            m5506c((CacheSubscription) cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        this.f36027m = true;
        for (CacheSubscription<T> cacheSubscription : this.f36021g.getAndSet(f36018d)) {
            m5506c((CacheSubscription) cacheSubscription);
        }
    }
}
