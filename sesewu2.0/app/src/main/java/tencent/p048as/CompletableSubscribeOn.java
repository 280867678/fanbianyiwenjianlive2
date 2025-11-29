package tencent.p048as;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Completable;
import tencent.p578rr.CompletableObserver;
import tencent.p578rr.CompletableSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.SequentialDisposable;

/* renamed from: tencent.as.d */
/* loaded from: classes.dex */
public final class CompletableSubscribeOn extends Completable {

    /* renamed from: a */
    public final CompletableSource f5646a;

    /* renamed from: b */
    public final AbstractC5237j f5647b;

    /* compiled from: CompletableSubscribeOn.java */
    /* renamed from: tencent.as.d$a */
    /* loaded from: classes.dex */
    public static final class RunnableC0967a extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final CompletableObserver downstream;
        public final CompletableSource source;
        public final SequentialDisposable task = new SequentialDisposable();

        public RunnableC0967a(CompletableObserver bVar, CompletableSource cVar) {
            this.downstream = bVar;
            this.source = cVar;
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: a */
        public void mo28a(Throwable th) {
            this.downstream.mo28a(th);
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: b */
        public void mo27b() {
            this.downstream.mo27b();
        }

        @Override // tencent.p578rr.CompletableObserver
        /* renamed from: c */
        public void mo26c(Disposable bVar) {
            DisposableHelper.m1733h(this, bVar);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this);
            this.task.mo21f();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            ((Completable) this.source).m3731b(this);
        }
    }

    public CompletableSubscribeOn(CompletableSource cVar, AbstractC5237j jVar) {
        this.f5646a = cVar;
        this.f5647b = jVar;
    }

    @Override // tencent.p578rr.Completable
    /* renamed from: c */
    public void mo3730c(CompletableObserver bVar) {
        RunnableC0967a aVar = new RunnableC0967a(bVar, this.f5646a);
        bVar.mo26c(aVar);
        DisposableHelper.m1734g(aVar.task, this.f5647b.mo3716b(aVar));
    }
}
