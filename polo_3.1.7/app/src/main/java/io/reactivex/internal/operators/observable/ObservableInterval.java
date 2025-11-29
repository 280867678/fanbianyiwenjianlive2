package io.reactivex.internal.operators.observable;

import f.a.b0.g.j;
import f.a.m;
import f.a.r;
import f.a.s;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableInterval extends m<Long> {

    /* renamed from: b  reason: collision with root package name */
    public final s f14871b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14872c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14873d;

    /* renamed from: e  reason: collision with root package name */
    public final TimeUnit f14874e;

    /* loaded from: classes2.dex */
    public static final class IntervalObserver extends AtomicReference<b> implements b, Runnable {
        public static final long serialVersionUID = 346773832286157679L;
        public long count;
        public final r<? super Long> downstream;

        public IntervalObserver(r<? super Long> rVar) {
            this.downstream = rVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                r<? super Long> rVar = this.downstream;
                long j = this.count;
                this.count = 1 + j;
                rVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, s sVar) {
        this.f14872c = j;
        this.f14873d = j2;
        this.f14874e = timeUnit;
        this.f14871b = sVar;
    }

    @Override // f.a.m
    public void b(r<? super Long> rVar) {
        IntervalObserver intervalObserver = new IntervalObserver(rVar);
        rVar.onSubscribe(intervalObserver);
        s sVar = this.f14871b;
        if (sVar instanceof j) {
            s.c a2 = sVar.a();
            intervalObserver.setResource(a2);
            a2.a(intervalObserver, this.f14872c, this.f14873d, this.f14874e);
            return;
        }
        intervalObserver.setResource(sVar.a(intervalObserver, this.f14872c, this.f14873d, this.f14874e));
    }
}
