package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p495g.TrampolineScheduler;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class ObservableInterval extends Observable<Long> {

    /* renamed from: b */
    public final AbstractC6211s f21189b;

    /* renamed from: c */
    public final long f21190c;

    /* renamed from: d */
    public final long f21191d;

    /* renamed from: e */
    public final TimeUnit f21192e;

    /* loaded from: classes2.dex */
    public static final class IntervalObserver extends AtomicReference<Disposable> implements Disposable, Runnable {
        public static final long serialVersionUID = 346773832286157679L;
        public long count;
        public final Observer<? super Long> downstream;

        public IntervalObserver(Observer<? super Long> rVar) {
            this.downstream = rVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                Observer<? super Long> rVar = this.downstream;
                long j = this.count;
                this.count = 1 + j;
                rVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(Disposable bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, AbstractC6211s sVar) {
        this.f21190c = j;
        this.f21191d = j2;
        this.f21192e = timeUnit;
        this.f21189b = sVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Long> rVar) {
        IntervalObserver intervalObserver = new IntervalObserver(rVar);
        rVar.onSubscribe(intervalObserver);
        AbstractC6211s sVar = this.f21189b;
        if (sVar instanceof TrampolineScheduler) {
            AbstractC6211s.AbstractC6214c a = sVar.mo452a();
            intervalObserver.setResource(a);
            a.m463a(intervalObserver, this.f21190c, this.f21191d, this.f21192e);
            return;
        }
        intervalObserver.setResource(sVar.mo466a(intervalObserver, this.f21190c, this.f21191d, this.f21192e));
    }
}
