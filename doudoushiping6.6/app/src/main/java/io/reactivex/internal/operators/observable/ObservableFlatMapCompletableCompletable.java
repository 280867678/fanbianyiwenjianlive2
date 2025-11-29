package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableFlatMapCompletableCompletable<T> extends AbstractC17725a implements AbstractC17820d<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f57805a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f57806b;

    /* renamed from: c */
    final boolean f57807c;

    public ObservableFlatMapCompletableCompletable(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        this.f57805a = aeVar;
        this.f57806b = hVar;
        this.f57807c = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f57805a.subscribe(new FlatMapCompletableMainObserver(dVar, this.f57806b, this.f57807c));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<T> mo16682R_() {
        return C17793a.m17093a(new ObservableFlatMapCompletable(this.f57805a, this.f57806b, this.f57807c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 8443155186132538303L;
        final AbstractC17785d actual;

        /* renamed from: d */
        AbstractC17789b f57808d;
        final boolean delayErrors;
        volatile boolean disposed;
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;
        final AtomicThrowable errors = new AtomicThrowable();
        final C17788a set = new C17788a();

        FlatMapCompletableMainObserver(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
            this.actual = dVar;
            this.mapper = hVar;
            this.delayErrors = z;
            lazySet(1);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57808d, bVar)) {
                this.f57808d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            try {
                AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.disposed && this.set.mo16997a(innerObserver)) {
                    gVar.mo16999a(innerObserver);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57808d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (!this.delayErrors) {
                dispose();
                if (getAndSet(0) > 0) {
                    this.actual.onError(this.errors.terminate());
                }
            } else if (decrementAndGet() == 0) {
                this.actual.onError(this.errors.terminate());
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable terminate = this.errors.terminate();
                if (terminate != null) {
                    this.actual.onError(terminate);
                } else {
                    this.actual.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.disposed = true;
            this.f57808d.dispose();
            this.set.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57808d.isDisposed();
        }

        void innerComplete(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.set.mo16993c(innerObserver);
            onComplete();
        }

        void innerError(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th) {
            this.set.mo16993c(innerObserver);
            onError(th);
        }

        /* loaded from: classes.dex */
        final class InnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
            private static final long serialVersionUID = 8606673141535671828L;

            InnerObserver() {
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                FlatMapCompletableMainObserver.this.innerComplete(this);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                FlatMapCompletableMainObserver.this.innerError(this, th);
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
}
