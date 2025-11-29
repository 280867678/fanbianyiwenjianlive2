package io.reactivex.internal.subscriptions;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public class SubscriptionArbiter extends AtomicInteger implements Subscription {

    /* renamed from: a */
    public Subscription f39794a;

    /* renamed from: b */
    public long f39795b;

    /* renamed from: c */
    public final AtomicReference<Subscription> f39796c = new AtomicReference<>();

    /* renamed from: d */
    public final AtomicLong f39797d = new AtomicLong();

    /* renamed from: e */
    public final AtomicLong f39798e = new AtomicLong();

    /* renamed from: f */
    public final boolean f39799f;

    /* renamed from: g */
    public volatile boolean f39800g;

    /* renamed from: h */
    public boolean f39801h;

    public SubscriptionArbiter(boolean z) {
        this.f39799f = z;
    }

    /* renamed from: b */
    public final void m4714b(Subscription subscription) {
        if (this.f39800g) {
            subscription.cancel();
            return;
        }
        ObjectHelper.m5573a(subscription, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            Subscription andSet = this.f39796c.getAndSet(subscription);
            if (andSet != null && this.f39799f) {
                andSet.cancel();
            }
            m4716b();
            return;
        }
        Subscription subscription2 = this.f39794a;
        if (subscription2 != null && this.f39799f) {
            subscription2.cancel();
        }
        this.f39794a = subscription;
        long j = this.f39795b;
        if (decrementAndGet() != 0) {
            m4713d();
        }
        if (j != 0) {
            subscription.mo287c(j);
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public final void mo287c(long j) {
        if (SubscriptionHelper.m4703b(j) && !this.f39801h) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                BackpressureHelper.m4693a(this.f39797d, j);
                m4716b();
                return;
            }
            long j2 = this.f39795b;
            if (j2 != Long.MAX_VALUE) {
                long a = BackpressureHelper.m4694a(j2, j);
                this.f39795b = a;
                if (a == Long.MAX_VALUE) {
                    this.f39801h = true;
                }
            }
            Subscription subscription = this.f39794a;
            if (decrementAndGet() != 0) {
                m4713d();
            }
            if (subscription != null) {
                subscription.mo287c(j);
            }
        }
    }

    public void cancel() {
        if (!this.f39800g) {
            this.f39800g = true;
            m4716b();
        }
    }

    /* renamed from: d */
    public final void m4713d() {
        Subscription subscription = null;
        long j = 0;
        int i = 1;
        do {
            Subscription subscription2 = this.f39796c.get();
            if (subscription2 != null) {
                subscription2 = this.f39796c.getAndSet(null);
            }
            long j2 = this.f39797d.get();
            if (j2 != 0) {
                j2 = this.f39797d.getAndSet(0L);
            }
            long j3 = this.f39798e.get();
            if (j3 != 0) {
                j3 = this.f39798e.getAndSet(0L);
            }
            Subscription subscription3 = this.f39794a;
            if (this.f39800g) {
                if (subscription3 != null) {
                    subscription3.cancel();
                    this.f39794a = null;
                }
                if (subscription2 != null) {
                    subscription2.cancel();
                }
            } else {
                long j4 = this.f39795b;
                if (j4 != Long.MAX_VALUE) {
                    j4 = BackpressureHelper.m4694a(j4, j2);
                    if (j4 != Long.MAX_VALUE) {
                        long j5 = j4 - j3;
                        if (j5 < 0) {
                            SubscriptionHelper.m4710a(j5);
                            j5 = 0;
                        }
                        j4 = j5;
                    }
                    this.f39795b = j4;
                }
                if (subscription2 != null) {
                    if (subscription3 != null && this.f39799f) {
                        subscription3.cancel();
                    }
                    this.f39794a = subscription2;
                    if (j4 != 0) {
                        j = BackpressureHelper.m4694a(j, j4);
                        subscription = subscription2;
                    }
                } else if (!(subscription3 == null || j2 == 0)) {
                    j = BackpressureHelper.m4694a(j, j2);
                    subscription = subscription3;
                }
            }
            i = addAndGet(-i);
        } while (i != 0);
        if (j != 0) {
            subscription.mo287c(j);
        }
    }

    /* renamed from: e */
    public final boolean m4712e() {
        return this.f39800g;
    }

    /* renamed from: f */
    public final boolean m4711f() {
        return this.f39801h;
    }

    /* renamed from: b */
    public final void m4715b(long j) {
        if (!this.f39801h) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                BackpressureHelper.m4693a(this.f39798e, j);
                m4716b();
                return;
            }
            long j2 = this.f39795b;
            if (j2 != Long.MAX_VALUE) {
                long j3 = j2 - j;
                long j4 = 0;
                if (j3 < 0) {
                    SubscriptionHelper.m4710a(j3);
                } else {
                    j4 = j3;
                }
                this.f39795b = j4;
            }
            if (decrementAndGet() != 0) {
                m4713d();
            }
        }
    }

    /* renamed from: b */
    public final void m4716b() {
        if (getAndIncrement() == 0) {
            m4713d();
        }
    }
}
