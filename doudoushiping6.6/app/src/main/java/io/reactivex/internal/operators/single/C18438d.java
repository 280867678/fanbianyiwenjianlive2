package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.single.d */
/* loaded from: classes.dex */
public final class C18438d<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58718a;

    public C18438d(AbstractC17761ao<T> aoVar) {
        this.f58718a = aoVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58718a.mo17163a(new C18439a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.d$a */
    /* loaded from: classes.dex */
    static final class C18439a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        AbstractC17751al<? super T> f58719a;

        /* renamed from: b */
        AbstractC17789b f58720b;

        C18439a(AbstractC17751al<? super T> alVar) {
            this.f58719a = alVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58719a = null;
            this.f58720b.dispose();
            this.f58720b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58720b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58720b, bVar)) {
                this.f58720b = bVar;
                this.f58719a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58720b = DisposableHelper.DISPOSED;
            AbstractC17751al<? super T> alVar = this.f58719a;
            if (alVar != null) {
                this.f58719a = null;
                alVar.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58720b = DisposableHelper.DISPOSED;
            AbstractC17751al<? super T> alVar = this.f58719a;
            if (alVar != null) {
                this.f58719a = null;
                alVar.onError(th);
            }
        }
    }
}
