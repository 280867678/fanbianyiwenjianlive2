package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

@AbstractC17757d
/* loaded from: classes.dex */
public final class SingleDoFinally<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58638a;

    /* renamed from: b */
    final AbstractC17767a f58639b;

    public SingleDoFinally(AbstractC17761ao<T> aoVar, AbstractC17767a aVar) {
        this.f58638a = aoVar;
        this.f58639b = aVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58638a.mo17163a(new DoFinallyObserver(alVar, this.f58639b));
    }

    /* loaded from: classes.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC17751al<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f58640d;
        final AbstractC17767a onFinally;

        DoFinallyObserver(AbstractC17751al<? super T> alVar, AbstractC17767a aVar) {
            this.actual = alVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58640d, bVar)) {
                this.f58640d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
            runFinally();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58640d.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58640d.isDisposed();
        }

        void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
