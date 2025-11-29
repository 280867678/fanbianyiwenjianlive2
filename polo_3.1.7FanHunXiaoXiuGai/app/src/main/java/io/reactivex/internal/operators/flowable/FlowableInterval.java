package io.reactivex.internal.operators.flowable;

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
public final class FlowableInterval extends Flowable<Long> {

    /* renamed from: c */
    public final AbstractC6211s f21136c;

    /* renamed from: d */
    public final long f21137d;

    /* renamed from: e */
    public final long f21138e;

    /* renamed from: f */
    public final TimeUnit f21139f;

    /* loaded from: classes2.dex */
    public static final class IntervalSubscriber extends AtomicLong implements AbstractC6273c, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public long count;
        public final Subscriber<? super Long> downstream;
        public final AtomicReference<Disposable> resource = new AtomicReference<>();

        public IntervalSubscriber(Subscriber<? super Long> bVar) {
            this.downstream = bVar;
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
            if (this.resource.get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (get() != 0) {
                Subscriber<? super Long> bVar = this.downstream;
                long j = this.count;
                this.count = j + 1;
                bVar.onNext(Long.valueOf(j));
                BackpressureHelper.m626b(this, 1L);
                return;
            }
            Subscriber<? super Long> bVar2 = this.downstream;
            bVar2.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
            DisposableHelper.dispose(this.resource);
        }

        public void setResource(Disposable bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }

    public FlowableInterval(long j, long j2, TimeUnit timeUnit, AbstractC6211s sVar) {
        this.f21137d = j;
        this.f21138e = j2;
        this.f21139f = timeUnit;
        this.f21136c = sVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super Long> bVar) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(bVar);
        bVar.onSubscribe(intervalSubscriber);
        AbstractC6211s sVar = this.f21136c;
        if (sVar instanceof TrampolineScheduler) {
            AbstractC6211s.AbstractC6214c a = sVar.mo452a();
            intervalSubscriber.setResource(a);
            a.m463a(intervalSubscriber, this.f21137d, this.f21138e, this.f21139f);
            return;
        }
        intervalSubscriber.setResource(sVar.mo466a(intervalSubscriber, this.f21137d, this.f21138e, this.f21139f));
    }
}
