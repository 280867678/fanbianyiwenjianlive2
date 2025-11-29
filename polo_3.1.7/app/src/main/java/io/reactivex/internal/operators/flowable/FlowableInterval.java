package io.reactivex.internal.operators.flowable;

import f.a.b0.g.j;
import f.a.f;
import f.a.s;
import h.b.b;
import h.b.c;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FlowableInterval extends f<Long> {

    /* renamed from: c  reason: collision with root package name */
    public final s f14819c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14820d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14821e;

    /* renamed from: f  reason: collision with root package name */
    public final TimeUnit f14822f;

    /* loaded from: classes2.dex */
    public static final class IntervalSubscriber extends AtomicLong implements c, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public long count;
        public final b<? super Long> downstream;
        public final AtomicReference<f.a.y.b> resource = new AtomicReference<>();

        public IntervalSubscriber(b<? super Long> bVar) {
            this.downstream = bVar;
        }

        @Override // h.b.c
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        @Override // h.b.c
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                f.a.b0.i.b.a(this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.resource.get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (get() != 0) {
                b<? super Long> bVar = this.downstream;
                long j = this.count;
                this.count = j + 1;
                bVar.onNext(Long.valueOf(j));
                f.a.b0.i.b.b(this, 1L);
                return;
            }
            b<? super Long> bVar2 = this.downstream;
            bVar2.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
            DisposableHelper.dispose(this.resource);
        }

        public void setResource(f.a.y.b bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }

    public FlowableInterval(long j, long j2, TimeUnit timeUnit, s sVar) {
        this.f14820d = j;
        this.f14821e = j2;
        this.f14822f = timeUnit;
        this.f14819c = sVar;
    }

    @Override // f.a.f
    public void b(b<? super Long> bVar) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(bVar);
        bVar.onSubscribe(intervalSubscriber);
        s sVar = this.f14819c;
        if (sVar instanceof j) {
            s.c a2 = sVar.a();
            intervalSubscriber.setResource(a2);
            a2.a(intervalSubscriber, this.f14820d, this.f14821e, this.f14822f);
            return;
        }
        intervalSubscriber.setResource(sVar.a(intervalSubscriber, this.f14820d, this.f14821e, this.f14822f));
    }
}
