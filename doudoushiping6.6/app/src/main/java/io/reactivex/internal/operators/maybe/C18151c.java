package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17822f;

/* renamed from: io.reactivex.internal.operators.maybe.c */
/* loaded from: classes.dex */
public final class C18151c<T> extends AbstractC17748ai<Long> implements AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57606a;

    public C18151c(AbstractC18587w<T> wVar) {
        this.f57606a = wVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57606a;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Long> alVar) {
        this.f57606a.mo15538a(new C18152a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.c$a */
    /* loaded from: classes.dex */
    static final class C18152a implements AbstractC17789b, AbstractC18584t<Object> {

        /* renamed from: a */
        final AbstractC17751al<? super Long> f57607a;

        /* renamed from: b */
        AbstractC17789b f57608b;

        C18152a(AbstractC17751al<? super Long> alVar) {
            this.f57607a = alVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57608b, bVar)) {
                this.f57608b = bVar;
                this.f57607a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(Object obj) {
            this.f57608b = DisposableHelper.DISPOSED;
            this.f57607a.onSuccess(1L);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57608b = DisposableHelper.DISPOSED;
            this.f57607a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57608b = DisposableHelper.DISPOSED;
            this.f57607a.onSuccess(0L);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57608b.isDisposed();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57608b.dispose();
            this.f57608b = DisposableHelper.DISPOSED;
        }
    }
}
