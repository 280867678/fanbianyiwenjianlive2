package tencent.p048as;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Completable;
import tencent.p578rr.CompletableObserver;
import tencent.p578rr.CompletableSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.as.c */
/* loaded from: classes.dex */
public final class CompletableObserveOn extends Completable {

    /* renamed from: a */
    public final CompletableSource f5644a;

    /* renamed from: b */
    public final AbstractC5237j f5645b;

    /* compiled from: CompletableObserveOn.java */
    /* renamed from: tencent.as.c$a */
    /* loaded from: classes.dex */
    public static final class RunnableC0966a extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        public final CompletableObserver downstream;
        public Throwable error;
        public final AbstractC5237j scheduler;

        public RunnableC0966a(CompletableObserver bVar, AbstractC5237j jVar) {
            this.downstream = bVar;
            this.scheduler = jVar;
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: a */
        public void mo28a(Throwable th) {
            this.error = th;
            DisposableHelper.m1734g(this, this.scheduler.mo3716b(this));
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: b */
        public void mo27b() {
            DisposableHelper.m1734g(this, this.scheduler.mo3716b(this));
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: c */
        public void mo26c(Disposable bVar) {
            if (DisposableHelper.m1733h(this, bVar)) {
                this.downstream.mo26c(this);
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.downstream.mo28a(th);
                return;
            }
            this.downstream.mo27b();
        }
    }

    public CompletableObserveOn(CompletableSource cVar, AbstractC5237j jVar) {
        this.f5644a = cVar;
        this.f5645b = jVar;
    }

    @Override // tencent.p578rr.Completable
    /* renamed from: c */
    public void mo3730c(CompletableObserver bVar) {
        ((Completable) this.f5644a).m3731b(new RunnableC0966a(bVar, this.f5645b));
    }
}
