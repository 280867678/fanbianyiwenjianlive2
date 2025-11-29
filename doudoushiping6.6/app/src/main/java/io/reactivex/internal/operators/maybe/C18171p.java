package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17821e;

/* renamed from: io.reactivex.internal.operators.maybe.p */
/* loaded from: classes.dex */
public final class C18171p<T> extends AbstractC18571q<T> implements AbstractC17821e {

    /* renamed from: a */
    final AbstractC17814g f57642a;

    public C18171p(AbstractC17814g gVar) {
        this.f57642a = gVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17821e
    /* renamed from: O_ */
    public AbstractC17814g mo16797O_() {
        return this.f57642a;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57642a.mo16999a(new C18172a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.p$a */
    /* loaded from: classes.dex */
    static final class C18172a<T> implements AbstractC17785d, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57643a;

        /* renamed from: b */
        AbstractC17789b f57644b;

        C18172a(AbstractC18584t<? super T> tVar) {
            this.f57643a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57644b.dispose();
            this.f57644b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57644b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57644b, bVar)) {
                this.f57644b = bVar;
                this.f57643a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f57644b = DisposableHelper.DISPOSED;
            this.f57643a.onComplete();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f57644b = DisposableHelper.DISPOSED;
            this.f57643a.onError(th);
        }
    }
}
