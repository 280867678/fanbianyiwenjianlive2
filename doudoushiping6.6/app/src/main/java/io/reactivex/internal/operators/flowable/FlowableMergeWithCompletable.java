package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableMergeWithCompletable<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17814g f56877c;

    public FlowableMergeWithCompletable(AbstractC18536j<T> jVar, AbstractC17814g gVar) {
        super(jVar);
        this.f56877c = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        MergeWithSubscriber mergeWithSubscriber = new MergeWithSubscriber(cVar);
        cVar.onSubscribe(mergeWithSubscriber);
        this.f57088b.m16385a((AbstractC18541o) mergeWithSubscriber);
        this.f56877c.mo16999a(mergeWithSubscriber.otherObserver);
    }

    /* loaded from: classes.dex */
    static final class MergeWithSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -4592979584110982903L;
        final AbstractC20360c<? super T> actual;
        volatile boolean mainDone;
        volatile boolean otherDone;
        final AtomicReference<AbstractC20361d> mainSubscription = new AtomicReference<>();
        final OtherObserver otherObserver = new OtherObserver(this);
        final AtomicThrowable error = new AtomicThrowable();
        final AtomicLong requested = new AtomicLong();

        MergeWithSubscriber(AbstractC20360c<? super T> cVar) {
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            C18526g.m16559a(this.actual, t, this, this.error);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.mainSubscription);
            C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                C18526g.m16557a(this.actual, this, this.error);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
        }

        void otherError(Throwable th) {
            SubscriptionHelper.cancel(this.mainSubscription);
            C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        void otherComplete() {
            this.otherDone = true;
            if (this.mainDone) {
                C18526g.m16557a(this.actual, this, this.error);
            }
        }

        /* loaded from: classes.dex */
        static final class OtherObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithSubscriber<?> parent;

            OtherObserver(MergeWithSubscriber<?> mergeWithSubscriber) {
                this.parent = mergeWithSubscriber;
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                this.parent.otherError(th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.otherComplete();
            }
        }
    }
}
