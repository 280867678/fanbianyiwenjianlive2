package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17883k;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AbstractC18529j;
import io.reactivex.internal.util.C18533n;
import io.reactivex.observers.C18560l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.m */
/* loaded from: classes3.dex */
public final class C18363m<T, U extends Collection<? super T>> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final long f58403b;

    /* renamed from: c */
    final long f58404c;

    /* renamed from: d */
    final TimeUnit f58405d;

    /* renamed from: e */
    final AbstractC17743ah f58406e;

    /* renamed from: f */
    final Callable<U> f58407f;

    /* renamed from: g */
    final int f58408g;

    /* renamed from: h */
    final boolean f58409h;

    public C18363m(AbstractC17740ae<T> aeVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, Callable<U> callable, int i, boolean z) {
        super(aeVar);
        this.f58403b = j;
        this.f58404c = j2;
        this.f58405d = timeUnit;
        this.f58406e = ahVar;
        this.f58407f = callable;
        this.f58408g = i;
        this.f58409h = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super U> agVar) {
        if (this.f58403b == this.f58404c && this.f58408g == Integer.MAX_VALUE) {
            this.f58049a.subscribe(new RunnableC18365b(new C18560l(agVar), this.f58407f, this.f58403b, this.f58405d, this.f58406e));
            return;
        }
        AbstractC17743ah.AbstractC17746c b = this.f58406e.mo16608b();
        if (this.f58403b == this.f58404c) {
            this.f58049a.subscribe(new RunnableC18364a(new C18560l(agVar), this.f58407f, this.f58403b, this.f58405d, this.f58408g, this.f58409h, b));
        } else {
            this.f58049a.subscribe(new RunnableC18366c(new C18560l(agVar), this.f58407f, this.f58403b, this.f58404c, this.f58405d, b));
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.m$b */
    /* loaded from: classes.dex */
    static final class RunnableC18365b<T, U extends Collection<? super T>> extends AbstractC17883k<T, U, U> implements AbstractC17789b, Runnable {

        /* renamed from: K */
        final Callable<U> f58421K;

        /* renamed from: L */
        final long f58422L;

        /* renamed from: M */
        final TimeUnit f58423M;

        /* renamed from: N */
        final AbstractC17743ah f58424N;

        /* renamed from: O */
        AbstractC17789b f58425O;

        /* renamed from: P */
        U f58426P;

        /* renamed from: Q */
        final AtomicReference<AbstractC17789b> f58427Q = new AtomicReference<>();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16550a(AbstractC17742ag agVar, Object obj) {
            m16687a((AbstractC17742ag<? super AbstractC17742ag>) agVar, (AbstractC17742ag) ((Collection) obj));
        }

        RunnableC18365b(AbstractC17742ag<? super U> agVar, Callable<U> callable, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(agVar, new MpscLinkedQueue());
            this.f58421K = callable;
            this.f58422L = j;
            this.f58423M = timeUnit;
            this.f58424N = ahVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58425O, bVar)) {
                this.f58425O = bVar;
                try {
                    this.f58426P = (U) C17871a.m16931a(this.f58421K.call(), "The buffer supplied is null");
                    this.f56532a.onSubscribe(this);
                    if (!this.f56534c) {
                        AbstractC17743ah ahVar = this.f58424N;
                        long j = this.f58422L;
                        AbstractC17789b a = ahVar.mo16614a(this, j, j, this.f58423M);
                        if (!this.f58427Q.compareAndSet(null, a)) {
                            a.dispose();
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    dispose();
                    EmptyDisposable.error(th, this.f56532a);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f58426P;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            synchronized (this) {
                this.f58426P = null;
            }
            this.f56532a.onError(th);
            DisposableHelper.dispose(this.f58427Q);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            U u;
            synchronized (this) {
                u = this.f58426P;
                this.f58426P = null;
            }
            if (u != null) {
                this.f56533b.offer(u);
                this.f56535d = true;
                if (mo16548c()) {
                    C18533n.m16526a((AbstractC17830n) this.f56533b, (AbstractC17742ag) this.f56532a, false, (AbstractC17789b) null, (AbstractC18529j) this);
                }
            }
            DisposableHelper.dispose(this.f58427Q);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f58427Q);
            this.f58425O.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58427Q.get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            U u;
            try {
                U u2 = (U) C17871a.m16931a(this.f58421K.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    u = this.f58426P;
                    if (u != null) {
                        this.f58426P = u2;
                    }
                }
                if (u == null) {
                    DisposableHelper.dispose(this.f58427Q);
                } else {
                    m16917a(u, false, this);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f56532a.onError(th);
                dispose();
            }
        }

        /* renamed from: a */
        public void m16687a(AbstractC17742ag<? super U> agVar, U u) {
            this.f56532a.onNext(u);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.m$c */
    /* loaded from: classes.dex */
    static final class RunnableC18366c<T, U extends Collection<? super T>> extends AbstractC17883k<T, U, U> implements AbstractC17789b, Runnable {

        /* renamed from: K */
        final Callable<U> f58428K;

        /* renamed from: L */
        final long f58429L;

        /* renamed from: M */
        final long f58430M;

        /* renamed from: N */
        final TimeUnit f58431N;

        /* renamed from: O */
        final AbstractC17743ah.AbstractC17746c f58432O;

        /* renamed from: P */
        final List<U> f58433P = new LinkedList();

        /* renamed from: Q */
        AbstractC17789b f58434Q;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16550a(AbstractC17742ag agVar, Object obj) {
            m16686a((AbstractC17742ag<? super AbstractC17742ag>) agVar, (AbstractC17742ag) ((Collection) obj));
        }

        RunnableC18366c(AbstractC17742ag<? super U> agVar, Callable<U> callable, long j, long j2, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar) {
            super(agVar, new MpscLinkedQueue());
            this.f58428K = callable;
            this.f58429L = j;
            this.f58430M = j2;
            this.f58431N = timeUnit;
            this.f58432O = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58434Q, bVar)) {
                this.f58434Q = bVar;
                try {
                    Collection collection = (Collection) C17871a.m16931a(this.f58428K.call(), "The buffer supplied is null");
                    this.f58433P.add(collection);
                    this.f56532a.onSubscribe(this);
                    AbstractC17743ah.AbstractC17746c cVar = this.f58432O;
                    long j = this.f58430M;
                    cVar.mo16638a(this, j, j, this.f58431N);
                    this.f58432O.mo16603a(new RunnableC18368b(collection), this.f58429L, this.f58431N);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, this.f56532a);
                    this.f58432O.dispose();
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            synchronized (this) {
                for (U u : this.f58433P) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f56535d = true;
            m16683f();
            this.f56532a.onError(th);
            this.f58432O.dispose();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f58433P);
                this.f58433P.clear();
            }
            for (Collection collection : arrayList) {
                this.f56533b.offer(collection);
            }
            this.f56535d = true;
            if (mo16548c()) {
                C18533n.m16526a((AbstractC17830n) this.f56533b, (AbstractC17742ag) this.f56532a, false, (AbstractC17789b) this.f58432O, (AbstractC18529j) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f56534c) {
                this.f56534c = true;
                m16683f();
                this.f58434Q.dispose();
                this.f58432O.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16683f() {
            synchronized (this) {
                this.f58433P.clear();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (!this.f56534c) {
                try {
                    Collection collection = (Collection) C17871a.m16931a(this.f58428K.call(), "The bufferSupplier returned a null buffer");
                    synchronized (this) {
                        if (!this.f56534c) {
                            this.f58433P.add(collection);
                            this.f58432O.mo16603a(new RunnableC18367a(collection), this.f58429L, this.f58431N);
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56532a.onError(th);
                    dispose();
                }
            }
        }

        /* renamed from: a */
        public void m16686a(AbstractC17742ag<? super U> agVar, U u) {
            agVar.onNext(u);
        }

        /* renamed from: io.reactivex.internal.operators.observable.m$c$a */
        /* loaded from: classes.dex */
        final class RunnableC18367a implements Runnable {

            /* renamed from: b */
            private final U f58436b;

            RunnableC18367a(U u) {
                this.f58436b = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (RunnableC18366c.this) {
                    RunnableC18366c.this.f58433P.remove(this.f58436b);
                }
                RunnableC18366c cVar = RunnableC18366c.this;
                cVar.m16916b(this.f58436b, false, cVar.f58432O);
            }
        }

        /* renamed from: io.reactivex.internal.operators.observable.m$c$b */
        /* loaded from: classes.dex */
        final class RunnableC18368b implements Runnable {

            /* renamed from: b */
            private final U f58438b;

            RunnableC18368b(U u) {
                this.f58438b = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (RunnableC18366c.this) {
                    RunnableC18366c.this.f58433P.remove(this.f58438b);
                }
                RunnableC18366c cVar = RunnableC18366c.this;
                cVar.m16916b(this.f58438b, false, cVar.f58432O);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.m$a */
    /* loaded from: classes.dex */
    static final class RunnableC18364a<T, U extends Collection<? super T>> extends AbstractC17883k<T, U, U> implements AbstractC17789b, Runnable {

        /* renamed from: K */
        final Callable<U> f58410K;

        /* renamed from: L */
        final long f58411L;

        /* renamed from: M */
        final TimeUnit f58412M;

        /* renamed from: N */
        final int f58413N;

        /* renamed from: O */
        final boolean f58414O;

        /* renamed from: P */
        final AbstractC17743ah.AbstractC17746c f58415P;

        /* renamed from: Q */
        U f58416Q;

        /* renamed from: R */
        AbstractC17789b f58417R;

        /* renamed from: S */
        AbstractC17789b f58418S;

        /* renamed from: T */
        long f58419T;

        /* renamed from: U */
        long f58420U;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16550a(AbstractC17742ag agVar, Object obj) {
            m16688a((AbstractC17742ag<? super AbstractC17742ag>) agVar, (AbstractC17742ag) ((Collection) obj));
        }

        RunnableC18364a(AbstractC17742ag<? super U> agVar, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, AbstractC17743ah.AbstractC17746c cVar) {
            super(agVar, new MpscLinkedQueue());
            this.f58410K = callable;
            this.f58411L = j;
            this.f58412M = timeUnit;
            this.f58413N = i;
            this.f58414O = z;
            this.f58415P = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58418S, bVar)) {
                this.f58418S = bVar;
                try {
                    this.f58416Q = (U) C17871a.m16931a(this.f58410K.call(), "The buffer supplied is null");
                    this.f56532a.onSubscribe(this);
                    AbstractC17743ah.AbstractC17746c cVar = this.f58415P;
                    long j = this.f58411L;
                    this.f58417R = cVar.mo16638a(this, j, j, this.f58412M);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, this.f56532a);
                    this.f58415P.dispose();
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f58416Q;
                if (u != null) {
                    u.add(t);
                    if (u.size() >= this.f58413N) {
                        this.f58416Q = null;
                        this.f58419T++;
                        if (this.f58414O) {
                            this.f58417R.dispose();
                        }
                        m16916b(u, false, this);
                        try {
                            U u2 = (U) C17871a.m16931a(this.f58410K.call(), "The buffer supplied is null");
                            synchronized (this) {
                                this.f58416Q = u2;
                                this.f58420U++;
                            }
                            if (this.f58414O) {
                                AbstractC17743ah.AbstractC17746c cVar = this.f58415P;
                                long j = this.f58411L;
                                this.f58417R = cVar.mo16638a(this, j, j, this.f58412M);
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            this.f56532a.onError(th);
                            dispose();
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            synchronized (this) {
                this.f58416Q = null;
            }
            this.f56532a.onError(th);
            this.f58415P.dispose();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            U u;
            this.f58415P.dispose();
            synchronized (this) {
                u = this.f58416Q;
                this.f58416Q = null;
            }
            this.f56533b.offer(u);
            this.f56535d = true;
            if (mo16548c()) {
                C18533n.m16526a((AbstractC17830n) this.f56533b, (AbstractC17742ag) this.f56532a, false, (AbstractC17789b) this, (AbstractC18529j) this);
            }
        }

        /* renamed from: a */
        public void m16688a(AbstractC17742ag<? super U> agVar, U u) {
            agVar.onNext(u);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f56534c) {
                this.f56534c = true;
                this.f58418S.dispose();
                this.f58415P.dispose();
                synchronized (this) {
                    this.f58416Q = null;
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) C17871a.m16931a(this.f58410K.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    U u2 = this.f58416Q;
                    if (u2 != null && this.f58419T == this.f58420U) {
                        this.f58416Q = u;
                        m16916b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dispose();
                this.f56532a.onError(th);
            }
        }
    }
}
