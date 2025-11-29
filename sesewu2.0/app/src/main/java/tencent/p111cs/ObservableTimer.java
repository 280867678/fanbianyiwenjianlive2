package tencent.p111cs;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Observable;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.cs.p */
/* loaded from: classes.dex */
public final class ObservableTimer extends Observable<Long> {

    /* renamed from: a */
    public final AbstractC5237j f7106a;

    /* renamed from: b */
    public final long f7107b;

    /* renamed from: c */
    public final TimeUnit f7108c;

    /* compiled from: ObservableTimer.java */
    /* renamed from: tencent.cs.p$a */
    /* loaded from: classes.dex */
    public static final class RunnableC1452a extends AtomicReference<Disposable> implements Disposable, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        public final AbstractC5236i<? super Long> downstream;

        public RunnableC1452a(AbstractC5236i<? super Long> iVar) {
            this.downstream = iVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!mo20i()) {
                this.downstream.mo22d(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.mo24b();
            }
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, AbstractC5237j jVar) {
        this.f7107b = j;
        this.f7108c = timeUnit;
        this.f7106a = jVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super Long> iVar) {
        RunnableC1452a aVar = new RunnableC1452a(iVar);
        iVar.mo23c(aVar);
        Disposable c = this.f7106a.mo3434c(aVar, this.f7107b, this.f7108c);
        if (!aVar.compareAndSet(null, c) && aVar.get() == DisposableHelper.DISPOSED) {
            c.mo21f();
        }
    }
}
