package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.C17887o;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleResumeNext<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58671a;

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends AbstractC17761ao<? extends T>> f58672b;

    public SingleResumeNext(AbstractC17761ao<? extends T> aoVar, AbstractC17774h<? super Throwable, ? extends AbstractC17761ao<? extends T>> hVar) {
        this.f58671a = aoVar;
        this.f58672b = hVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58671a.mo17163a(new ResumeMainSingleObserver(alVar, this.f58672b));
    }

    /* loaded from: classes.dex */
    static final class ResumeMainSingleObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = -5314538511045349925L;
        final AbstractC17751al<? super T> actual;
        final AbstractC17774h<? super Throwable, ? extends AbstractC17761ao<? extends T>> nextFunction;

        ResumeMainSingleObserver(AbstractC17751al<? super T> alVar, AbstractC17774h<? super Throwable, ? extends AbstractC17761ao<? extends T>> hVar) {
            this.actual = alVar;
            this.nextFunction = hVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            try {
                ((AbstractC17761ao) C17871a.m16931a(this.nextFunction.apply(th), "The nextFunction returned a null SingleSource.")).mo17163a(new C17887o(this, this.actual));
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.actual.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
