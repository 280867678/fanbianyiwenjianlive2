package io.reactivex.internal.operators.flowable;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Flowable;
import io1.reactivex.p484b0.p495g.TrampolineScheduler;
import io1.reactivex.p484b0.p497i.BackpressureHelper;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableIntervalRange extends Flowable<Long> {

    /* renamed from: c */
    public final AbstractC6211s f21140c;

    /* renamed from: d */
    public final long f21141d;

    /* renamed from: e */
    public final long f21142e;

    /* renamed from: f */
    public final long f21143f;

    /* renamed from: g */
    public final long f21144g;

    /* renamed from: h */
    public final TimeUnit f21145h;

    /* loaded from: classes2.dex */
    public static final class IntervalRangeSubscriber extends AtomicLong implements AbstractC6273c, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public long count;
        public final Subscriber<? super Long> downstream;
        public final long end;
        public final AtomicReference<Disposable> resource = new AtomicReference<>();

        public IntervalRangeSubscriber(Subscriber<? super Long> bVar, long j, long j2) {
            this.downstream = bVar;
            this.count = j;
            this.end = j2;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.m627a(this, j);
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
                Subscriber<? super Long> bVar = this.downstream;
                bVar.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
                DisposableHelper.dispose(this.resource);
            }
        }

        public void setResource(Disposable bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }

    public FlowableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC6211s sVar) {
        this.f21143f = j3;
        this.f21144g = j4;
        this.f21145h = timeUnit;
        this.f21140c = sVar;
        this.f21141d = j;
        this.f21142e = j2;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super Long> bVar) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(bVar, this.f21141d, this.f21142e);
        bVar.onSubscribe(intervalRangeSubscriber);
        AbstractC6211s sVar = this.f21140c;
        if (sVar instanceof TrampolineScheduler) {
            AbstractC6211s.AbstractC6214c a = sVar.mo452a();
            intervalRangeSubscriber.setResource(a);
            a.m463a(intervalRangeSubscriber, this.f21143f, this.f21144g, this.f21145h);
            return;
        }
        intervalRangeSubscriber.setResource(sVar.mo466a(intervalRangeSubscriber, this.f21143f, this.f21144g, this.f21145h));
    }
}
