package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.maybe.ad */
/* loaded from: classes.dex */
public final class C18140ad<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends T> f57580b;

    public C18140ad(AbstractC18587w<T> wVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
        super(wVar);
        this.f57580b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18141a(tVar, this.f57580b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.ad$a */
    /* loaded from: classes.dex */
    static final class C18141a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57581a;

        /* renamed from: b */
        final AbstractC17774h<? super Throwable, ? extends T> f57582b;

        /* renamed from: c */
        AbstractC17789b f57583c;

        C18141a(AbstractC18584t<? super T> tVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
            this.f57581a = tVar;
            this.f57582b = hVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57583c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57583c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57583c, bVar)) {
                this.f57583c = bVar;
                this.f57581a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57581a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            try {
                this.f57581a.onSuccess(C17871a.m16931a((Object) this.f57582b.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f57581a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57581a.onComplete();
        }
    }
}
