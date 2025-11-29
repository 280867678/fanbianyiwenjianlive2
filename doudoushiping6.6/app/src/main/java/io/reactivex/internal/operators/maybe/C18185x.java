package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17819c;
import io.reactivex.internal.p472a.AbstractC17822f;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.maybe.x */
/* loaded from: classes.dex */
public final class C18185x<T> extends AbstractC17748ai<Boolean> implements AbstractC17819c<Boolean>, AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57661a;

    public C18185x(AbstractC18587w<T> wVar) {
        this.f57661a = wVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57661a;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17819c
    /* renamed from: Q_ */
    public AbstractC18571q<Boolean> mo16794Q_() {
        return C17793a.m17095a(new C18183w(this.f57661a));
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f57661a.mo15538a(new C18186a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.x$a */
    /* loaded from: classes.dex */
    static final class C18186a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f57662a;

        /* renamed from: b */
        AbstractC17789b f57663b;

        C18186a(AbstractC17751al<? super Boolean> alVar) {
            this.f57662a = alVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57663b.dispose();
            this.f57663b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57663b.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57663b, bVar)) {
                this.f57663b = bVar;
                this.f57662a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57663b = DisposableHelper.DISPOSED;
            this.f57662a.onSuccess(false);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57663b = DisposableHelper.DISPOSED;
            this.f57662a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57663b = DisposableHelper.DISPOSED;
            this.f57662a.onSuccess(true);
        }
    }
}
