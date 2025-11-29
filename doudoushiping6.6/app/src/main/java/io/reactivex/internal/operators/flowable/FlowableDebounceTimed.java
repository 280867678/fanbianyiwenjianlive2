package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableDebounceTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f56776c;

    /* renamed from: d */
    final TimeUnit f56777d;

    /* renamed from: e */
    final AbstractC17743ah f56778e;

    public FlowableDebounceTimed(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(jVar);
        this.f56776c = j;
        this.f56777d = timeUnit;
        this.f56778e = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new DebounceTimedSubscriber(new C18583e(cVar), this.f56776c, this.f56777d, this.f56778e.mo16608b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DebounceTimedSubscriber<T> extends AtomicLong implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -9102637559663639004L;
        final AbstractC20360c<? super T> actual;
        boolean done;
        volatile long index;

        /* renamed from: s */
        AbstractC20361d f56779s;
        final long timeout;
        AbstractC17789b timer;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;

        DebounceTimedSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2) {
            this.actual = cVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56779s, dVar)) {
                this.f56779s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                long j = this.index + 1;
                this.index = j;
                AbstractC17789b bVar = this.timer;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.timer = debounceEmitter;
                debounceEmitter.setResource(this.worker.mo16603a(debounceEmitter, this.timeout, this.unit));
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            AbstractC17789b bVar = this.timer;
            if (bVar != null) {
                bVar.dispose();
            }
            this.actual.onError(th);
            this.worker.dispose();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                AbstractC17789b bVar = this.timer;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.emit();
                }
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56779s.cancel();
            this.worker.dispose();
        }

        void emit(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j != this.index) {
                return;
            }
            if (get() != 0) {
                this.actual.onNext(t);
                C18521b.m16574c(this, 1L);
                debounceEmitter.dispose();
                return;
            }
            cancel();
            this.actual.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final DebounceTimedSubscriber<T> parent;
        final T value;

        DebounceEmitter(T t, long j, DebounceTimedSubscriber<T> debounceTimedSubscriber) {
            this.value = t;
            this.idx = j;
            this.parent = debounceTimedSubscriber;
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }

        void emit() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.emit(this.idx, this.value, this);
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
