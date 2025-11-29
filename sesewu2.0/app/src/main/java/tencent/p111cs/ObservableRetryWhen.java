package tencent.p111cs;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p300is.AtomicThrowable;
import tencent.p331js.RxJavaPlugins;
import tencent.p393ls.PublishSubject;
import tencent.p393ls.SerializedSubject;
import tencent.p393ls.Subject;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5961d;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.cs.j */
/* loaded from: classes.dex */
public final class ObservableRetryWhen<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final AbstractC5961d<? super Observable<Throwable>, ? extends ObservableSource<?>> f7094b;

    /* compiled from: ObservableRetryWhen.java */
    /* renamed from: tencent.cs.j$a */
    /* loaded from: classes.dex */
    public static final class C1446a<T> extends AtomicInteger implements AbstractC5236i<T>, Disposable {
        private static final long serialVersionUID = 802743776666017014L;
        public volatile boolean active;
        public final AbstractC5236i<? super T> downstream;
        public final Subject<Throwable> signaller;
        public final ObservableSource<T> source;
        public final AtomicInteger wip = new AtomicInteger();
        public final AtomicThrowable error = new AtomicThrowable();
        public final C1446a<T>.C1447a inner = new C1447a();
        public final AtomicReference<Disposable> upstream = new AtomicReference<>();

        /* compiled from: ObservableRetryWhen.java */
        /* renamed from: tencent.cs.j$a$a */
        /* loaded from: classes.dex */
        public final class C1447a extends AtomicReference<Disposable> implements AbstractC5236i<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            public C1447a() {
            }

            @Override // tencent.p578rr.AbstractC5236i
            /* renamed from: a */
            public void mo25a(Throwable th) {
                C1446a aVar = C1446a.this;
                DisposableHelper.m1736a(aVar.upstream);
                AbstractC5236i<? super T> iVar = aVar.downstream;
                AtomicThrowable bVar = aVar.error;
                if (!bVar.m8071a(th)) {
                    RxJavaPlugins.m7678m(th);
                } else if (aVar.getAndIncrement() == 0) {
                    iVar.mo25a(bVar.m8070b());
                }
            }

            @Override // tencent.p578rr.AbstractC5236i
            /* renamed from: b */
            public void mo24b() {
                C1446a aVar = C1446a.this;
                DisposableHelper.m1736a(aVar.upstream);
                AbstractC5236i<? super T> iVar = aVar.downstream;
                AtomicThrowable bVar = aVar.error;
                if (aVar.getAndIncrement() == 0) {
                    Throwable b = bVar.m8070b();
                    if (b != null) {
                        iVar.mo25a(b);
                    } else {
                        iVar.mo24b();
                    }
                }
            }

            @Override // tencent.p578rr.AbstractC5236i
            /* renamed from: c */
            public void mo23c(Disposable bVar) {
                DisposableHelper.m1733h(this, bVar);
            }

            @Override // tencent.p578rr.AbstractC5236i
            /* renamed from: d */
            public void mo22d(Object obj) {
                C1446a.this.m9314e();
            }
        }

        public C1446a(AbstractC5236i<? super T> iVar, Subject<Throwable> cVar, ObservableSource<T> hVar) {
            this.downstream = iVar;
            this.signaller = cVar;
            this.source = hVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            DisposableHelper.m1734g(this.upstream, null);
            this.active = false;
            this.signaller.mo22d(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            DisposableHelper.m1736a(this.inner);
            C4209e.m5274e(this.downstream, this, this.error);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            DisposableHelper.m1734g(this.upstream, bVar);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            AbstractC5236i<? super T> iVar = this.downstream;
            AtomicThrowable bVar = this.error;
            if (get() == 0 && compareAndSet(0, 1)) {
                iVar.mo22d(t);
                if (decrementAndGet() != 0) {
                    Throwable b = bVar.m8070b();
                    if (b != null) {
                        iVar.mo25a(b);
                    } else {
                        iVar.mo24b();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m9314e() {
            if (this.wip.getAndIncrement() == 0) {
                while (!mo20i()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.mo3717f(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this.upstream);
            DisposableHelper.m1736a(this.inner);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(this.upstream.get());
        }
    }

    public ObservableRetryWhen(ObservableSource<T> hVar, AbstractC5961d<? super Observable<Throwable>, ? extends ObservableSource<?>> dVar) {
        super(hVar);
        this.f7094b = dVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        Subject aVar = new PublishSubject();
        if (!(aVar instanceof SerializedSubject)) {
            aVar = new SerializedSubject(aVar);
        }
        try {
            ObservableSource<?> apply = this.f7094b.apply(aVar);
            Objects.requireNonNull(apply, "The handler returned a null ObservableSource");
            ObservableSource<?> hVar = apply;
            C1446a aVar2 = new C1446a(iVar, aVar, this.f7073a);
            iVar.mo23c(aVar2);
            hVar.mo3717f(aVar2.inner);
            aVar2.m9314e();
        } catch (Throwable th) {
            C4209e.m5271h(th);
            iVar.mo23c(EmptyDisposable.INSTANCE);
            iVar.mo25a(th);
        }
    }
}
