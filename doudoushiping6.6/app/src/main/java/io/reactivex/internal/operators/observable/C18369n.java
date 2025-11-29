package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.n */
/* loaded from: classes.dex */
public final class C18369n<T, U> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final Callable<? extends U> f58439b;

    /* renamed from: c */
    final AbstractC17768b<? super U, ? super T> f58440c;

    public C18369n(AbstractC17740ae<T> aeVar, Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        super(aeVar);
        this.f58439b = callable;
        this.f58440c = bVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super U> agVar) {
        try {
            this.f58049a.subscribe(new C18370a(agVar, C17871a.m16931a(this.f58439b.call(), "The initialSupplier returned a null value"), this.f58440c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.n$a */
    /* loaded from: classes.dex */
    static final class C18370a<T, U> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super U> f58441a;

        /* renamed from: b */
        final AbstractC17768b<? super U, ? super T> f58442b;

        /* renamed from: c */
        final U f58443c;

        /* renamed from: d */
        AbstractC17789b f58444d;

        /* renamed from: e */
        boolean f58445e;

        C18370a(AbstractC17742ag<? super U> agVar, U u, AbstractC17768b<? super U, ? super T> bVar) {
            this.f58441a = agVar;
            this.f58442b = bVar;
            this.f58443c = u;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58444d, bVar)) {
                this.f58444d = bVar;
                this.f58441a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58444d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58444d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58445e) {
                try {
                    this.f58442b.accept((U) this.f58443c, t);
                } catch (Throwable th) {
                    this.f58444d.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58445e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58445e = true;
            this.f58441a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58445e) {
                this.f58445e = true;
                this.f58441a.onNext((U) this.f58443c);
                this.f58441a.onComplete();
            }
        }
    }
}
