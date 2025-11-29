package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleDoOnDispose<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58641a;

    /* renamed from: b */
    final AbstractC17767a f58642b;

    public SingleDoOnDispose(AbstractC17761ao<T> aoVar, AbstractC17767a aVar) {
        this.f58641a = aoVar;
        this.f58642b = aVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58641a.mo17163a(new DoOnDisposeObserver(alVar, this.f58642b));
    }

    /* loaded from: classes.dex */
    static final class DoOnDisposeObserver<T> extends AtomicReference<AbstractC17767a> implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = -8583764624474935784L;
        final AbstractC17751al<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f58643d;

        DoOnDisposeObserver(AbstractC17751al<? super T> alVar, AbstractC17767a aVar) {
            this.actual = alVar;
            lazySet(aVar);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17767a andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
                this.f58643d.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58643d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58643d, bVar)) {
                this.f58643d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }
    }
}
