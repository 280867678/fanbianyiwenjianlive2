package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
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
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.observers.C18560l;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.k */
/* loaded from: classes3.dex */
public final class C18357k<T, U extends Collection<? super T>, B> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final Callable<? extends AbstractC17740ae<B>> f58386b;

    /* renamed from: c */
    final Callable<U> f58387c;

    public C18357k(AbstractC17740ae<T> aeVar, Callable<? extends AbstractC17740ae<B>> callable, Callable<U> callable2) {
        super(aeVar);
        this.f58386b = callable;
        this.f58387c = callable2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super U> agVar) {
        this.f58049a.subscribe(new C18359b(new C18560l(agVar), this.f58387c, this.f58386b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.k$b */
    /* loaded from: classes.dex */
    static final class C18359b<T, U extends Collection<? super T>, B> extends AbstractC17883k<T, U, U> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: K */
        final Callable<U> f58390K;

        /* renamed from: L */
        final Callable<? extends AbstractC17740ae<B>> f58391L;

        /* renamed from: M */
        AbstractC17789b f58392M;

        /* renamed from: N */
        final AtomicReference<AbstractC17789b> f58393N = new AtomicReference<>();

        /* renamed from: O */
        U f58394O;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16550a(AbstractC17742ag agVar, Object obj) {
            m16693a((AbstractC17742ag<? super AbstractC17742ag>) agVar, (AbstractC17742ag) ((Collection) obj));
        }

        C18359b(AbstractC17742ag<? super U> agVar, Callable<U> callable, Callable<? extends AbstractC17740ae<B>> callable2) {
            super(agVar, new MpscLinkedQueue());
            this.f58390K = callable;
            this.f58391L = callable2;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58392M, bVar)) {
                this.f58392M = bVar;
                AbstractC17742ag<? super V> agVar = this.f56532a;
                try {
                    this.f58394O = (U) C17871a.m16931a(this.f58390K.call(), "The buffer supplied is null");
                    try {
                        AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f58391L.call(), "The boundary ObservableSource supplied is null");
                        C18358a aVar = new C18358a(this);
                        this.f58393N.set(aVar);
                        agVar.onSubscribe(this);
                        if (!this.f56534c) {
                            aeVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.f56534c = true;
                        bVar.dispose();
                        EmptyDisposable.error(th, agVar);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f56534c = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, agVar);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f58394O;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            dispose();
            this.f56532a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            synchronized (this) {
                U u = this.f58394O;
                if (u != null) {
                    this.f58394O = null;
                    this.f56533b.offer(u);
                    this.f56535d = true;
                    if (mo16548c()) {
                        C18533n.m16526a((AbstractC17830n) this.f56533b, (AbstractC17742ag) this.f56532a, false, (AbstractC17789b) this, (AbstractC18529j) this);
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f56534c) {
                this.f56534c = true;
                this.f58392M.dispose();
                m16692f();
                if (mo16548c()) {
                    this.f56533b.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16692f() {
            DisposableHelper.dispose(this.f58393N);
        }

        /* renamed from: g */
        void m16691g() {
            try {
                U u = (U) C17871a.m16931a(this.f58390K.call(), "The buffer supplied is null");
                try {
                    AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f58391L.call(), "The boundary ObservableSource supplied is null");
                    C18358a aVar = new C18358a(this);
                    if (DisposableHelper.replace(this.f58393N, aVar)) {
                        synchronized (this) {
                            U u2 = this.f58394O;
                            if (u2 != null) {
                                this.f58394O = u;
                                aeVar.subscribe(aVar);
                                m16917a(u2, false, this);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56534c = true;
                    this.f58392M.dispose();
                    this.f56532a.onError(th);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                dispose();
                this.f56532a.onError(th2);
            }
        }

        /* renamed from: a */
        public void m16693a(AbstractC17742ag<? super U> agVar, U u) {
            this.f56532a.onNext(u);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.k$a */
    /* loaded from: classes.dex */
    public static final class C18358a<T, U extends Collection<? super T>, B> extends AbstractC18552d<B> {

        /* renamed from: a */
        final C18359b<T, U, B> f58388a;

        /* renamed from: b */
        boolean f58389b;

        C18358a(C18359b<T, U, B> bVar) {
            this.f58388a = bVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(B b) {
            if (!this.f58389b) {
                this.f58389b = true;
                dispose();
                this.f58388a.m16691g();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58389b) {
                C17793a.m17090a(th);
                return;
            }
            this.f58389b = true;
            this.f58388a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58389b) {
                this.f58389b = true;
                this.f58388a.m16691g();
            }
        }
    }
}
