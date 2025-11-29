package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17822f;

/* renamed from: io.reactivex.internal.operators.maybe.b */
/* loaded from: classes.dex */
public final class C18149b<T> extends AbstractC17748ai<Boolean> implements AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57601a;

    /* renamed from: b */
    final Object f57602b;

    public C18149b(AbstractC18587w<T> wVar, Object obj) {
        this.f57601a = wVar;
        this.f57602b = obj;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57601a;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f57601a.mo15538a(new C18150a(alVar, this.f57602b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.b$a */
    /* loaded from: classes.dex */
    static final class C18150a implements AbstractC17789b, AbstractC18584t<Object> {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f57603a;

        /* renamed from: b */
        final Object f57604b;

        /* renamed from: c */
        AbstractC17789b f57605c;

        C18150a(AbstractC17751al<? super Boolean> alVar, Object obj) {
            this.f57603a = alVar;
            this.f57604b = obj;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57605c.dispose();
            this.f57605c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57605c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57605c, bVar)) {
                this.f57605c = bVar;
                this.f57603a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(Object obj) {
            this.f57605c = DisposableHelper.DISPOSED;
            this.f57603a.onSuccess(Boolean.valueOf(C17871a.m16932a(obj, this.f57604b)));
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57605c = DisposableHelper.DISPOSED;
            this.f57603a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57605c = DisposableHelper.DISPOSED;
            this.f57603a.onSuccess(false);
        }
    }
}
