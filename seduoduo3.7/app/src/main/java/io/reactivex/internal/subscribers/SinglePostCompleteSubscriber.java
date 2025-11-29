package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public final Subscriber<? super R> f39774a;

    /* renamed from: b */
    public Subscription f39775b;

    /* renamed from: c */
    public R f39776c;

    /* renamed from: d */
    public long f39777d;

    public SinglePostCompleteSubscriber(Subscriber<? super R> subscriber) {
        this.f39774a = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f39775b, subscription)) {
            this.f39775b = subscription;
            this.f39774a.mo289a((Subscription) this);
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public final void mo287c(long j) {
        long j2;
        if (SubscriptionHelper.m4703b(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.f39774a.mo291a((Subscriber<? super R>) ((R) this.f39776c));
                        this.f39774a.mo288c();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, BackpressureHelper.m4694a(j2, j)));
            this.f39775b.mo287c(j);
        }
    }

    public void cancel() {
        this.f39775b.cancel();
    }

    /* renamed from: d */
    public final void m4724d(R r) {
        long j = this.f39777d;
        if (j != 0) {
            BackpressureHelper.m4690c(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                mo4723e(r);
                return;
            } else if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(-9223372036854775807L);
                this.f39774a.mo291a((Subscriber<? super R>) r);
                this.f39774a.mo288c();
                return;
            } else {
                this.f39776c = r;
                if (!compareAndSet(0L, Long.MIN_VALUE)) {
                    this.f39776c = null;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public void mo4723e(R r) {
    }
}
