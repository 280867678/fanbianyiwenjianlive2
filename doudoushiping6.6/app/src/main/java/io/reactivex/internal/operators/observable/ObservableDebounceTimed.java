package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableDebounceTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57782b;

    /* renamed from: c */
    final TimeUnit f57783c;

    /* renamed from: d */
    final AbstractC17743ah f57784d;

    public ObservableDebounceTimed(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(aeVar);
        this.f57782b = j;
        this.f57783c = timeUnit;
        this.f57784d = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18193a(new C18560l(agVar), this.f57782b, this.f57783c, this.f57784d.mo16608b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableDebounceTimed$a */
    /* loaded from: classes.dex */
    public static final class C18193a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f57785a;

        /* renamed from: b */
        final long f57786b;

        /* renamed from: c */
        final TimeUnit f57787c;

        /* renamed from: d */
        final AbstractC17743ah.AbstractC17746c f57788d;

        /* renamed from: e */
        AbstractC17789b f57789e;

        /* renamed from: f */
        AbstractC17789b f57790f;

        /* renamed from: g */
        volatile long f57791g;

        /* renamed from: h */
        boolean f57792h;

        C18193a(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar) {
            this.f57785a = agVar;
            this.f57786b = j;
            this.f57787c = timeUnit;
            this.f57788d = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57789e, bVar)) {
                this.f57789e = bVar;
                this.f57785a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f57792h) {
                long j = this.f57791g + 1;
                this.f57791g = j;
                AbstractC17789b bVar = this.f57790f;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.f57790f = debounceEmitter;
                debounceEmitter.setResource(this.f57788d.mo16603a(debounceEmitter, this.f57786b, this.f57787c));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f57792h) {
                C17793a.m17090a(th);
                return;
            }
            AbstractC17789b bVar = this.f57790f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f57792h = true;
            this.f57785a.onError(th);
            this.f57788d.dispose();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f57792h) {
                this.f57792h = true;
                AbstractC17789b bVar = this.f57790f;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.run();
                }
                this.f57785a.onComplete();
                this.f57788d.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57789e.dispose();
            this.f57788d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57788d.isDisposed();
        }

        /* renamed from: a */
        void m16773a(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j == this.f57791g) {
                this.f57785a.onNext(t);
                debounceEmitter.dispose();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final C18193a<T> parent;
        final T value;

        DebounceEmitter(T t, long j, C18193a<T> aVar) {
            this.value = t;
            this.idx = j;
            this.parent = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.m16773a(this.idx, this.value, this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }
}
