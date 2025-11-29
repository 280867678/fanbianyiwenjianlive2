package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p471f.C17813d;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.operators.observable.bt */
/* loaded from: classes3.dex */
public final class C18321bt<T> extends AbstractC18238a<T, C17813d<T>> {

    /* renamed from: b */
    final AbstractC17743ah f58261b;

    /* renamed from: c */
    final TimeUnit f58262c;

    public C18321bt(AbstractC17740ae<T> aeVar, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(aeVar);
        this.f58261b = ahVar;
        this.f58262c = timeUnit;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super C17813d<T>> agVar) {
        this.f58049a.subscribe(new C18322a(agVar, this.f58262c, this.f58261b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bt$a */
    /* loaded from: classes.dex */
    static final class C18322a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super C17813d<T>> f58263a;

        /* renamed from: b */
        final TimeUnit f58264b;

        /* renamed from: c */
        final AbstractC17743ah f58265c;

        /* renamed from: d */
        long f58266d;

        /* renamed from: e */
        AbstractC17789b f58267e;

        C18322a(AbstractC17742ag<? super C17813d<T>> agVar, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f58263a = agVar;
            this.f58265c = ahVar;
            this.f58264b = timeUnit;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58267e, bVar)) {
                this.f58267e = bVar;
                this.f58266d = this.f58265c.mo17008a(this.f58264b);
                this.f58263a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58267e.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58267e.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            long a = this.f58265c.mo17008a(this.f58264b);
            long j = this.f58266d;
            this.f58266d = a;
            this.f58263a.onNext(new C17813d(t, a - j, this.f58264b));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58263a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58263a.onComplete();
        }
    }
}
