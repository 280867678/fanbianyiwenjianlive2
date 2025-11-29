package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

@AbstractC17757d
/* loaded from: classes.dex */
public final class CompletableDoFinally extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56591a;

    /* renamed from: b */
    final AbstractC17767a f56592b;

    public CompletableDoFinally(AbstractC17814g gVar, AbstractC17767a aVar) {
        this.f56591a = gVar;
        this.f56592b = aVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56591a.mo16999a(new DoFinallyObserver(dVar, this.f56592b));
    }

    /* loaded from: classes.dex */
    static final class DoFinallyObserver extends AtomicInteger implements AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC17785d actual;

        /* renamed from: d */
        AbstractC17789b f56593d;
        final AbstractC17767a onFinally;

        DoFinallyObserver(AbstractC17785d dVar, AbstractC17767a aVar) {
            this.actual = dVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56593d, bVar)) {
                this.f56593d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.actual.onComplete();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56593d.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56593d.isDisposed();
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
