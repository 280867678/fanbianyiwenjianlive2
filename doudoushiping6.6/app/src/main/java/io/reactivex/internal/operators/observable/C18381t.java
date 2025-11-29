package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.operators.observable.t */
/* loaded from: classes3.dex */
public final class C18381t<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f58474b;

    /* renamed from: c */
    final TimeUnit f58475c;

    /* renamed from: d */
    final AbstractC17743ah f58476d;

    /* renamed from: e */
    final boolean f58477e;

    public C18381t(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        super(aeVar);
        this.f58474b = j;
        this.f58475c = timeUnit;
        this.f58476d = ahVar;
        this.f58477e = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18382a(this.f58477e ? agVar : new C18560l(agVar), this.f58474b, this.f58475c, this.f58476d.mo16608b(), this.f58477e));
    }

    /* renamed from: io.reactivex.internal.operators.observable.t$a */
    /* loaded from: classes.dex */
    static final class C18382a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58478a;

        /* renamed from: b */
        final long f58479b;

        /* renamed from: c */
        final TimeUnit f58480c;

        /* renamed from: d */
        final AbstractC17743ah.AbstractC17746c f58481d;

        /* renamed from: e */
        final boolean f58482e;

        /* renamed from: f */
        AbstractC17789b f58483f;

        C18382a(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar, boolean z) {
            this.f58478a = agVar;
            this.f58479b = j;
            this.f58480c = timeUnit;
            this.f58481d = cVar;
            this.f58482e = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58483f, bVar)) {
                this.f58483f = bVar;
                this.f58478a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58481d.mo16603a(new RunnableC18385c(t), this.f58479b, this.f58480c);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58481d.mo16603a(new RunnableC18384b(th), this.f58482e ? this.f58479b : 0L, this.f58480c);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58481d.mo16603a(new RunnableC18383a(), this.f58479b, this.f58480c);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58483f.dispose();
            this.f58481d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58481d.isDisposed();
        }

        /* renamed from: io.reactivex.internal.operators.observable.t$a$c */
        /* loaded from: classes.dex */
        final class RunnableC18385c implements Runnable {

            /* renamed from: b */
            private final T f58488b;

            RunnableC18385c(T t) {
                this.f58488b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18382a.this.f58478a.onNext((T) this.f58488b);
            }
        }

        /* renamed from: io.reactivex.internal.operators.observable.t$a$b */
        /* loaded from: classes.dex */
        final class RunnableC18384b implements Runnable {

            /* renamed from: b */
            private final Throwable f58486b;

            RunnableC18384b(Throwable th) {
                this.f58486b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C18382a.this.f58478a.onError(this.f58486b);
                } finally {
                    C18382a.this.f58481d.dispose();
                }
            }
        }

        /* renamed from: io.reactivex.internal.operators.observable.t$a$a */
        /* loaded from: classes.dex */
        final class RunnableC18383a implements Runnable {
            RunnableC18383a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C18382a.this.f58478a.onComplete();
                } finally {
                    C18382a.this.f58481d.dispose();
                }
            }
        }
    }
}
