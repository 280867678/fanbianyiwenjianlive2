package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class ObservableTimer extends Observable<Long> {

    /* renamed from: b */
    public final AbstractC6211s f21225b;

    /* renamed from: c */
    public final long f21226c;

    /* renamed from: d */
    public final TimeUnit f21227d;

    /* loaded from: classes2.dex */
    public static final class TimerObserver extends AtomicReference<Disposable> implements Disposable, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public final Observer<? super Long> downstream;

        public TimerObserver(Observer<? super Long> rVar) {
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
            if (!isDisposed()) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }

        public void setResource(Disposable bVar) {
            DisposableHelper.trySet(this, bVar);
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        this.f21226c = j;
        this.f21227d = timeUnit;
        this.f21225b = sVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Long> rVar) {
        TimerObserver timerObserver = new TimerObserver(rVar);
        rVar.onSubscribe(timerObserver);
        timerObserver.setResource(this.f21225b.mo451a(timerObserver, this.f21226c, this.f21227d));
    }
}
