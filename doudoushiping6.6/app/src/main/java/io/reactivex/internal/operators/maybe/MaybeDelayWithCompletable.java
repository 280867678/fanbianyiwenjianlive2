package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeDelayWithCompletable<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57495a;

    /* renamed from: b */
    final AbstractC17814g f57496b;

    public MaybeDelayWithCompletable(AbstractC18587w<T> wVar, AbstractC17814g gVar) {
        this.f57495a = wVar;
        this.f57496b = gVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57496b.mo16999a(new OtherObserver(tVar, this.f57495a));
    }

    /* loaded from: classes.dex */
    static final class OtherObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = 703409937383992161L;
        final AbstractC18584t<? super T> actual;
        final AbstractC18587w<T> source;

        OtherObserver(AbstractC18584t<? super T> tVar, AbstractC18587w<T> wVar) {
            this.actual = tVar;
            this.source = wVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.source.mo15538a(new C18123a(this, this.actual));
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

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable$a */
    /* loaded from: classes.dex */
    static final class C18123a<T> implements AbstractC18584t<T> {

        /* renamed from: a */
        final AtomicReference<AbstractC17789b> f57497a;

        /* renamed from: b */
        final AbstractC18584t<? super T> f57498b;

        C18123a(AtomicReference<AbstractC17789b> atomicReference, AbstractC18584t<? super T> tVar) {
            this.f57497a = atomicReference;
            this.f57498b = tVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f57497a, bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57498b.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57498b.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57498b.onComplete();
        }
    }
}
