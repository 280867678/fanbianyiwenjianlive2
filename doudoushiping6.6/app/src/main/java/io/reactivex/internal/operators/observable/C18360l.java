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
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.l */
/* loaded from: classes3.dex */
public final class C18360l<T, U extends Collection<? super T>, B> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final AbstractC17740ae<B> f58395b;

    /* renamed from: c */
    final Callable<U> f58396c;

    public C18360l(AbstractC17740ae<T> aeVar, AbstractC17740ae<B> aeVar2, Callable<U> callable) {
        super(aeVar);
        this.f58395b = aeVar2;
        this.f58396c = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super U> agVar) {
        this.f58049a.subscribe(new C18362b(new C18560l(agVar), this.f58396c, this.f58395b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.l$b */
    /* loaded from: classes.dex */
    static final class C18362b<T, U extends Collection<? super T>, B> extends AbstractC17883k<T, U, U> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: K */
        final Callable<U> f58398K;

        /* renamed from: L */
        final AbstractC17740ae<B> f58399L;

        /* renamed from: M */
        AbstractC17789b f58400M;

        /* renamed from: N */
        AbstractC17789b f58401N;

        /* renamed from: O */
        U f58402O;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo16550a(AbstractC17742ag agVar, Object obj) {
            m16690a((AbstractC17742ag<? super AbstractC17742ag>) agVar, (AbstractC17742ag) ((Collection) obj));
        }

        C18362b(AbstractC17742ag<? super U> agVar, Callable<U> callable, AbstractC17740ae<B> aeVar) {
            super(agVar, new MpscLinkedQueue());
            this.f58398K = callable;
            this.f58399L = aeVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58400M, bVar)) {
                this.f58400M = bVar;
                try {
                    this.f58402O = (U) C17871a.m16931a(this.f58398K.call(), "The buffer supplied is null");
                    C18361a aVar = new C18361a(this);
                    this.f58401N = aVar;
                    this.f56532a.onSubscribe(this);
                    if (!this.f56534c) {
                        this.f58399L.subscribe(aVar);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56534c = true;
                    bVar.dispose();
                    EmptyDisposable.error(th, this.f56532a);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f58402O;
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
                U u = this.f58402O;
                if (u != null) {
                    this.f58402O = null;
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
                this.f58401N.dispose();
                this.f58400M.dispose();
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
        void m16689f() {
            try {
                U u = (U) C17871a.m16931a(this.f58398K.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u2 = this.f58402O;
                    if (u2 != null) {
                        this.f58402O = u;
                        m16917a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dispose();
                this.f56532a.onError(th);
            }
        }

        /* renamed from: a */
        public void m16690a(AbstractC17742ag<? super U> agVar, U u) {
            this.f56532a.onNext(u);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.l$a */
    /* loaded from: classes.dex */
    static final class C18361a<T, U extends Collection<? super T>, B> extends AbstractC18552d<B> {

        /* renamed from: a */
        final C18362b<T, U, B> f58397a;

        C18361a(C18362b<T, U, B> bVar) {
            this.f58397a = bVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(B b) {
            this.f58397a.m16689f();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58397a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58397a.onComplete();
        }
    }
}
