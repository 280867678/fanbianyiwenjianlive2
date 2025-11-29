package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableFlatMapCompletableCompletable<T> extends AbstractC17725a implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f56798a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f56799b;

    /* renamed from: c */
    final int f56800c;

    /* renamed from: d */
    final boolean f56801d;

    public FlowableFlatMapCompletableCompletable(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
        this.f56798a = jVar;
        this.f56799b = hVar;
        this.f56801d = z;
        this.f56800c = i;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56798a.m16385a((AbstractC18541o) new FlatMapCompletableMainSubscriber(dVar, this.f56799b, this.f56801d, this.f56800c));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableFlatMapCompletable(this.f56798a, this.f56799b, this.f56801d, this.f56800c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends AtomicInteger implements AbstractC17789b, AbstractC18541o<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        final AbstractC17785d actual;
        final boolean delayErrors;
        volatile boolean disposed;
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;
        final int maxConcurrency;

        /* renamed from: s */
        AbstractC20361d f56802s;
        final AtomicThrowable errors = new AtomicThrowable();
        final C17788a set = new C17788a();

        FlatMapCompletableMainSubscriber(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
            this.actual = dVar;
            this.mapper = hVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
            lazySet(1);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56802s, dVar)) {
                this.f56802s = dVar;
                this.actual.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    dVar.request(Long.MAX_VALUE);
                } else {
                    dVar.request(i);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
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
                this.f56802s.cancel();
                onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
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
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56802s.request(1L);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable terminate = this.errors.terminate();
                if (terminate != null) {
                    this.actual.onError(terminate);
                } else {
                    this.actual.onComplete();
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56802s.request(1L);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.disposed = true;
            this.f56802s.cancel();
            this.set.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        void innerComplete(FlatMapCompletableMainSubscriber<T>.InnerObserver innerObserver) {
            this.set.mo16993c(innerObserver);
            onComplete();
        }

        void innerError(FlatMapCompletableMainSubscriber<T>.InnerObserver innerObserver, Throwable th) {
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
                FlatMapCompletableMainSubscriber.this.innerComplete(this);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                FlatMapCompletableMainSubscriber.this.innerError(this, th);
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
