package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ObservableFlatMapCompletable<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f57802b;

    /* renamed from: c */
    final boolean f57803c;

    public ObservableFlatMapCompletable(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        super(aeVar);
        this.f57802b = hVar;
        this.f57803c = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new FlatMapCompletableMainObserver(agVar, this.f57802b, this.f57803c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapCompletableMainObserver<T> extends BasicIntQueueDisposable<T> implements AbstractC17742ag<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f57804d;
        final boolean delayErrors;
        volatile boolean disposed;
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;
        final AtomicThrowable errors = new AtomicThrowable();
        final C17788a set = new C17788a();

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            return null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return i & 2;
        }

        FlatMapCompletableMainObserver(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
            this.actual = agVar;
            this.mapper = hVar;
            this.delayErrors = z;
            lazySet(1);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57804d, bVar)) {
                this.f57804d = bVar;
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
                this.f57804d.dispose();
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
            this.f57804d.dispose();
            this.set.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57804d.isDisposed();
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
