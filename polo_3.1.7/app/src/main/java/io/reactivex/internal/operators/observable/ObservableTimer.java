package io.reactivex.internal.operators.observable;

import f.a.m;
import f.a.r;
import f.a.s;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableTimer extends m<Long> {

    /* renamed from: b  reason: collision with root package name */
    public final s f14907b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14908c;

    /* renamed from: d  reason: collision with root package name */
    public final TimeUnit f14909d;

    /* loaded from: classes2.dex */
    public static final class TimerObserver extends AtomicReference<b> implements b, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public final r<? super Long> downstream;

        public TimerObserver(r<? super Long> rVar) {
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
            if (!isDisposed()) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }

        public void setResource(b bVar) {
            DisposableHelper.trySet(this, bVar);
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, s sVar) {
        this.f14908c = j;
        this.f14909d = timeUnit;
        this.f14907b = sVar;
    }

    @Override // f.a.m
    public void b(r<? super Long> rVar) {
        TimerObserver timerObserver = new TimerObserver(rVar);
        rVar.onSubscribe(timerObserver);
        timerObserver.setResource(this.f14907b.a(timerObserver, this.f14908c, this.f14909d));
    }
}
