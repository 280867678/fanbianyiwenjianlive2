package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleSubscribeOn<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58673a;

    /* renamed from: b */
    final AbstractC17743ah f58674b;

    public SingleSubscribeOn(AbstractC17761ao<? extends T> aoVar, AbstractC17743ah ahVar) {
        this.f58673a = aoVar;
        this.f58674b = ahVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(alVar, this.f58673a);
        alVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f58674b.mo16610a(subscribeOnObserver));
    }

    /* loaded from: classes.dex */
    static final class SubscribeOnObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final AbstractC17751al<? super T> actual;
        final AbstractC17761ao<? extends T> source;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnObserver(AbstractC17751al<? super T> alVar, AbstractC17761ao<? extends T> aoVar) {
            this.actual = alVar;
            this.source = aoVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.mo17163a(this);
        }
    }
}
