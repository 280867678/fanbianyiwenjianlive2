package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

@AbstractC17757d
/* loaded from: classes.dex */
public final class MaybeDoFinally<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17767a f57499b;

    public MaybeDoFinally(AbstractC18587w<T> wVar, AbstractC17767a aVar) {
        super(wVar);
        this.f57499b = aVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new DoFinallyObserver(tVar, this.f57499b));
    }

    /* loaded from: classes.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC18584t<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f57500d;
        final AbstractC17767a onFinally;

        DoFinallyObserver(AbstractC18584t<? super T> tVar, AbstractC17767a aVar) {
            this.actual = tVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57500d, bVar)) {
                this.f57500d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
            runFinally();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57500d.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57500d.isDisposed();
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
