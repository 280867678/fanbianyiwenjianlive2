package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.single.p */
/* loaded from: classes.dex */
public final class C18459p<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58764a;

    public C18459p(AbstractC17761ao<? extends T> aoVar) {
        this.f58764a = aoVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58764a.mo17163a(new C18460a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.p$a */
    /* loaded from: classes.dex */
    static final class C18460a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58765a;

        /* renamed from: b */
        AbstractC17789b f58766b;

        C18460a(AbstractC17751al<? super T> alVar) {
            this.f58765a = alVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58766b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58766b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58766b, bVar)) {
                this.f58766b = bVar;
                this.f58765a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58765a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58765a.onError(th);
        }
    }
}
