package tencent.p111cs;

import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.cs.q */
/* loaded from: classes.dex */
public final class ObservableUnsubscribeOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final AbstractC5237j f7109b;

    /* compiled from: ObservableUnsubscribeOn.java */
    /* renamed from: tencent.cs.q$a */
    /* loaded from: classes.dex */
    public static final class C1453a<T> extends AtomicBoolean implements AbstractC5236i<T>, Disposable {
        private static final long serialVersionUID = 1015244841293359600L;
        public final AbstractC5236i<? super T> downstream;
        public final AbstractC5237j scheduler;
        public Disposable upstream;

        /* compiled from: ObservableUnsubscribeOn.java */
        /* renamed from: tencent.cs.q$a$a */
        /* loaded from: classes.dex */
        public final class RunnableC1454a implements Runnable {
            public RunnableC1454a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1453a.this.upstream.mo21f();
            }
        }

        public C1453a(AbstractC5236i<? super T> iVar, AbstractC5237j jVar) {
            this.downstream = iVar;
            this.scheduler = jVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (get()) {
                RxJavaPlugins.m7678m(th);
            } else {
                this.downstream.mo25a(th);
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            if (!get()) {
                this.downstream.mo24b();
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            if (DisposableHelper.m1732j(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.mo23c(this);
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            if (!get()) {
                this.downstream.mo22d(t);
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (compareAndSet(false, true)) {
                this.scheduler.mo3716b(new RunnableC1454a());
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return get();
        }
    }

    public ObservableUnsubscribeOn(ObservableSource<T> hVar, AbstractC5237j jVar) {
        super(hVar);
        this.f7109b = jVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        this.f7073a.mo3717f(new C1453a(iVar, this.f7109b));
    }
}
