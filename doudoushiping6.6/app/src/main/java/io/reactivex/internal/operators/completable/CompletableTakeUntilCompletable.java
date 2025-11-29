package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes.dex */
public final class CompletableTakeUntilCompletable extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17725a f56604a;

    /* renamed from: b */
    final AbstractC17814g f56605b;

    public CompletableTakeUntilCompletable(AbstractC17725a aVar, AbstractC17814g gVar) {
        this.f56604a = aVar;
        this.f56605b = gVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(dVar);
        dVar.onSubscribe(takeUntilMainObserver);
        this.f56605b.mo16999a(takeUntilMainObserver.other);
        this.f56604a.mo16999a((AbstractC17785d) takeUntilMainObserver);
    }

    /* loaded from: classes.dex */
    static final class TakeUntilMainObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = 3533011714830024923L;
        final AbstractC17785d downstream;
        final OtherObserver other = new OtherObserver(this);
        final AtomicBoolean once = new AtomicBoolean();

        TakeUntilMainObserver(AbstractC17785d dVar) {
            this.downstream = dVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                DisposableHelper.dispose(this.other);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.once.get();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        void innerComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
            }
        }

        void innerError(Throwable th) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        /* loaded from: classes.dex */
        static final class OtherObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d {
            private static final long serialVersionUID = 5176264485428790318L;
            final TakeUntilMainObserver parent;

            OtherObserver(TakeUntilMainObserver takeUntilMainObserver) {
                this.parent = takeUntilMainObserver;
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                this.parent.innerError(th);
            }
        }
    }
}
