package io.reactivex.internal.operators.flowable;

import android.support.v7.widget.RecyclerView;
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
public final class FlowableIntervalRange extends f<Long> {

    /* renamed from: c  reason: collision with root package name */
    public final s f14823c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14824d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14825e;

    /* renamed from: f  reason: collision with root package name */
    public final long f14826f;

    /* renamed from: g  reason: collision with root package name */
    public final long f14827g;

    /* renamed from: h  reason: collision with root package name */
    public final TimeUnit f14828h;

    /* loaded from: classes2.dex */
    public static final class IntervalRangeSubscriber extends AtomicLong implements c, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public long count;
        public final b<? super Long> downstream;
        public final long end;
        public final AtomicReference<f.a.y.b> resource = new AtomicReference<>();

        public IntervalRangeSubscriber(b<? super Long> bVar, long j, long j2) {
            this.downstream = bVar;
            this.count = j;
            this.end = j2;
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
            if (this.resource.get() != DisposableHelper.DISPOSED) {
                long j = get();
                if (j != 0) {
                    long j2 = this.count;
                    this.downstream.onNext(Long.valueOf(j2));
                    if (j2 == this.end) {
                        if (this.resource.get() != DisposableHelper.DISPOSED) {
                            this.downstream.onComplete();
                        }
                        DisposableHelper.dispose(this.resource);
                        return;
                    }
                    this.count = j2 + 1;
                    if (j != RecyclerView.FOREVER_NS) {
                        decrementAndGet();
                        return;
                    }
                    return;
                }
                b<? super Long> bVar = this.downstream;
                bVar.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
                DisposableHelper.dispose(this.resource);
            }
        }

        public void setResource(f.a.y.b bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }

    public FlowableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, s sVar) {
        this.f14826f = j3;
        this.f14827g = j4;
        this.f14828h = timeUnit;
        this.f14823c = sVar;
        this.f14824d = j;
        this.f14825e = j2;
    }

    @Override // f.a.f
    public void b(b<? super Long> bVar) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(bVar, this.f14824d, this.f14825e);
        bVar.onSubscribe(intervalRangeSubscriber);
        s sVar = this.f14823c;
        if (sVar instanceof j) {
            s.c a2 = sVar.a();
            intervalRangeSubscriber.setResource(a2);
            a2.a(intervalRangeSubscriber, this.f14826f, this.f14827g, this.f14828h);
            return;
        }
        intervalRangeSubscriber.setResource(sVar.a(intervalRangeSubscriber, this.f14826f, this.f14827g, this.f14828h));
    }
}
