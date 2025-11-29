package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableTimer extends AbstractC18536j<Long> {

    /* renamed from: b */
    final AbstractC17743ah f57046b;

    /* renamed from: c */
    final long f57047c;

    /* renamed from: d */
    final TimeUnit f57048d;

    public FlowableTimer(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f57047c = j;
        this.f57048d = timeUnit;
        this.f57046b = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Long> cVar) {
        TimerSubscriber timerSubscriber = new TimerSubscriber(cVar);
        cVar.onSubscribe(timerSubscriber);
        timerSubscriber.setResource(this.f57046b.mo16609a(timerSubscriber, this.f57047c, this.f57048d));
    }

    /* loaded from: classes.dex */
    static final class TimerSubscriber extends AtomicReference<AbstractC17789b> implements Runnable, AbstractC20361d {
        private static final long serialVersionUID = -2809475196591179431L;
        final AbstractC20360c<? super Long> actual;
        volatile boolean requested;

        TimerSubscriber(AbstractC20360c<? super Long> cVar) {
            this.actual = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                this.requested = true;
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (this.requested) {
                this.actual.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.actual.onComplete();
                return;
            }
            lazySet(EmptyDisposable.INSTANCE);
            this.actual.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.trySet(this, bVar);
        }
    }
}
