package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.o */
/* loaded from: classes3.dex */
public final class C18371o<T, U> extends AbstractC17748ai<U> implements AbstractC17820d<U> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58446a;

    /* renamed from: b */
    final Callable<? extends U> f58447b;

    /* renamed from: c */
    final AbstractC17768b<? super U, ? super T> f58448c;

    public C18371o(AbstractC17740ae<T> aeVar, Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        this.f58446a = aeVar;
        this.f58447b = callable;
        this.f58448c = bVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super U> alVar) {
        try {
            this.f58446a.subscribe(new C18372a(alVar, C17871a.m16931a(this.f58447b.call(), "The initialSupplier returned a null value"), this.f58448c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, alVar);
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<U> mo16682R_() {
        return C17793a.m17093a(new C18369n(this.f58446a, this.f58447b, this.f58448c));
    }

    /* renamed from: io.reactivex.internal.operators.observable.o$a */
    /* loaded from: classes.dex */
    static final class C18372a<T, U> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super U> f58449a;

        /* renamed from: b */
        final AbstractC17768b<? super U, ? super T> f58450b;

        /* renamed from: c */
        final U f58451c;

        /* renamed from: d */
        AbstractC17789b f58452d;

        /* renamed from: e */
        boolean f58453e;

        C18372a(AbstractC17751al<? super U> alVar, U u, AbstractC17768b<? super U, ? super T> bVar) {
            this.f58449a = alVar;
            this.f58450b = bVar;
            this.f58451c = u;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58452d, bVar)) {
                this.f58452d = bVar;
                this.f58449a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58452d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58452d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58453e) {
                try {
                    this.f58450b.accept((U) this.f58451c, t);
                } catch (Throwable th) {
                    this.f58452d.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58453e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58453e = true;
            this.f58449a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58453e) {
                this.f58453e = true;
                this.f58449a.onSuccess((U) this.f58451c);
            }
        }
    }
}
