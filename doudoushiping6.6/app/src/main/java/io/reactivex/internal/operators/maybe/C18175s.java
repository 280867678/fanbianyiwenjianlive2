package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17825i;

/* renamed from: io.reactivex.internal.operators.maybe.s */
/* loaded from: classes.dex */
public final class C18175s<T> extends AbstractC18571q<T> implements AbstractC17825i<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f57649a;

    public C18175s(AbstractC17761ao<T> aoVar) {
        this.f57649a = aoVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17825i
    /* renamed from: P_ */
    public AbstractC17761ao<T> mo16796P_() {
        return this.f57649a;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57649a.mo17163a(new C18176a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.s$a */
    /* loaded from: classes.dex */
    static final class C18176a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57650a;

        /* renamed from: b */
        AbstractC17789b f57651b;

        C18176a(AbstractC18584t<? super T> tVar) {
            this.f57650a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57651b.dispose();
            this.f57651b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57651b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57651b, bVar)) {
                this.f57651b = bVar;
                this.f57650a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f57651b = DisposableHelper.DISPOSED;
            this.f57650a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f57651b = DisposableHelper.DISPOSED;
            this.f57650a.onError(th);
        }
    }
}
