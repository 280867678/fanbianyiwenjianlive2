package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class CompletableMerge extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC20359b<? extends AbstractC17814g> f56594a;

    /* renamed from: b */
    final int f56595b;

    /* renamed from: c */
    final boolean f56596c;

    public CompletableMerge(AbstractC20359b<? extends AbstractC17814g> bVar, int i, boolean z) {
        this.f56594a = bVar;
        this.f56595b = i;
        this.f56596c = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        this.f56594a.subscribe(new CompletableMergeSubscriber(dVar, this.f56595b, this.f56596c));
    }

    /* loaded from: classes.dex */
    static final class CompletableMergeSubscriber extends AtomicInteger implements AbstractC17789b, AbstractC18541o<AbstractC17814g> {
        private static final long serialVersionUID = -2108443387387077490L;
        final AbstractC17785d actual;
        final boolean delayErrors;
        final int maxConcurrency;

        /* renamed from: s */
        AbstractC20361d f56597s;
        final C17788a set = new C17788a();
        final AtomicThrowable error = new AtomicThrowable();

        CompletableMergeSubscriber(AbstractC17785d dVar, int i, boolean z) {
            this.actual = dVar;
            this.maxConcurrency = i;
            this.delayErrors = z;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56597s.cancel();
            this.set.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56597s, dVar)) {
                this.f56597s = dVar;
                this.actual.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    dVar.request(Long.MAX_VALUE);
                } else {
                    dVar.request(i);
                }
            }
        }

        public void onNext(AbstractC17814g gVar) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.set.mo16997a(mergeInnerObserver);
            gVar.mo16999a(mergeInnerObserver);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.delayErrors) {
                this.set.dispose();
                if (!this.error.addThrowable(th)) {
                    C17793a.m17090a(th);
                } else if (getAndSet(0) > 0) {
                    this.actual.onError(this.error.terminate());
                }
            } else if (!this.error.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (decrementAndGet() == 0) {
                this.actual.onError(this.error.terminate());
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (decrementAndGet() != 0) {
                return;
            }
            if (this.error.get() != null) {
                this.actual.onError(this.error.terminate());
            } else {
                this.actual.onComplete();
            }
        }

        void innerError(MergeInnerObserver mergeInnerObserver, Throwable th) {
            this.set.mo16993c(mergeInnerObserver);
            if (!this.delayErrors) {
                this.f56597s.cancel();
                this.set.dispose();
                if (!this.error.addThrowable(th)) {
                    C17793a.m17090a(th);
                } else if (getAndSet(0) > 0) {
                    this.actual.onError(this.error.terminate());
                }
            } else if (!this.error.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (decrementAndGet() == 0) {
                this.actual.onError(this.error.terminate());
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56597s.request(1L);
            }
        }

        void innerComplete(MergeInnerObserver mergeInnerObserver) {
            this.set.mo16993c(mergeInnerObserver);
            if (decrementAndGet() == 0) {
                Throwable th = this.error.get();
                if (th != null) {
                    this.actual.onError(th);
                } else {
                    this.actual.onComplete();
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56597s.request(1L);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public final class MergeInnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
            private static final long serialVersionUID = 251330541679988317L;

            MergeInnerObserver() {
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                CompletableMergeSubscriber.this.innerError(this, th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                CompletableMergeSubscriber.this.innerComplete(this);
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
