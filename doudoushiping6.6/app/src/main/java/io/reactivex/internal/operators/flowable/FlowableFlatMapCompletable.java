package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableFlatMapCompletable<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f56794c;

    /* renamed from: d */
    final int f56795d;

    /* renamed from: e */
    final boolean f56796e;

    public FlowableFlatMapCompletable(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
        super(jVar);
        this.f56794c = hVar;
        this.f56796e = z;
        this.f56795d = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new FlatMapCompletableMainSubscriber(cVar, this.f56794c, this.f56796e, this.f56795d));
    }

    /* loaded from: classes.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends BasicIntQueueSubscription<T> implements AbstractC18541o<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        final boolean delayErrors;
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;
        final int maxConcurrency;

        /* renamed from: s */
        AbstractC20361d f56797s;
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

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return i & 2;
        }

        FlatMapCompletableMainSubscriber(AbstractC20360c<? super T> cVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
            this.actual = cVar;
            this.mapper = hVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
            lazySet(1);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56797s, dVar)) {
                this.f56797s = dVar;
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
                InnerConsumer innerConsumer = new InnerConsumer();
                if (!this.cancelled && this.set.mo16997a(innerConsumer)) {
                    gVar.mo16999a(innerConsumer);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f56797s.cancel();
                onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (!this.delayErrors) {
                cancel();
                if (getAndSet(0) > 0) {
                    this.actual.onError(this.errors.terminate());
                }
            } else if (decrementAndGet() == 0) {
                this.actual.onError(this.errors.terminate());
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56797s.request(1L);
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
                this.f56797s.request(1L);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.f56797s.cancel();
            this.set.dispose();
        }

        void innerComplete(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer) {
            this.set.mo16993c(innerConsumer);
            onComplete();
        }

        void innerError(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer, Throwable th) {
            this.set.mo16993c(innerConsumer);
            onError(th);
        }

        /* loaded from: classes.dex */
        final class InnerConsumer extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b {
            private static final long serialVersionUID = 8606673141535671828L;

            InnerConsumer() {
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
