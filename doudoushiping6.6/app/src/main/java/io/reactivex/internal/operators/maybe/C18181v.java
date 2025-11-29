package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17819c;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.maybe.v */
/* loaded from: classes.dex */
public final class C18181v<T> extends AbstractC17725a implements AbstractC17819c<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57656a;

    public C18181v(AbstractC18587w<T> wVar) {
        this.f57656a = wVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f57656a.mo15538a(new C18182a(dVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17819c
    /* renamed from: Q_ */
    public AbstractC18571q<T> mo16794Q_() {
        return C17793a.m17095a(new C18179u(this.f57656a));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.v$a */
    /* loaded from: classes.dex */
    static final class C18182a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC17785d f57657a;

        /* renamed from: b */
        AbstractC17789b f57658b;

        C18182a(AbstractC17785d dVar) {
            this.f57657a = dVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57658b, bVar)) {
                this.f57658b = bVar;
                this.f57657a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57658b = DisposableHelper.DISPOSED;
            this.f57657a.onComplete();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57658b = DisposableHelper.DISPOSED;
            this.f57657a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57658b = DisposableHelper.DISPOSED;
            this.f57657a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57658b.isDisposed();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57658b.dispose();
            this.f57658b = DisposableHelper.DISPOSED;
        }
    }
}
