package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableTakeUntil<T, U> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC20359b<? extends U> f57025c;

    public FlowableTakeUntil(AbstractC18536j<T> jVar, AbstractC20359b<? extends U> bVar) {
        super(jVar);
        this.f57025c = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(cVar);
        cVar.onSubscribe(takeUntilMainSubscriber);
        this.f57025c.subscribe(takeUntilMainSubscriber.other);
        this.f57088b.m16385a((AbstractC18541o) takeUntilMainSubscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -4945480365982832967L;
        final AbstractC20360c<? super T> actual;
        final AtomicLong requested = new AtomicLong();

        /* renamed from: s */
        final AtomicReference<AbstractC20361d> f57026s = new AtomicReference<>();
        final TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicThrowable error = new AtomicThrowable();

        TakeUntilMainSubscriber(AbstractC20360c<? super T> cVar) {
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.f57026s, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            C18526g.m16559a(this.actual, t, this, this.error);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.other);
            C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            C18526g.m16557a(this.actual, this, this.error);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.f57026s, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.f57026s);
            SubscriptionHelper.cancel(this.other);
        }

        /* loaded from: classes.dex */
        final class OtherSubscriber extends AtomicReference<AbstractC20361d> implements AbstractC18541o<Object> {
            private static final long serialVersionUID = -3592821756711087922L;

            OtherSubscriber() {
            }

            @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
            public void onSubscribe(AbstractC20361d dVar) {
                SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
            }

            @Override // org.p551b.AbstractC20360c
            public void onNext(Object obj) {
                SubscriptionHelper.cancel(this);
                onComplete();
            }

            @Override // org.p551b.AbstractC20360c
            public void onError(Throwable th) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.f57026s);
                AbstractC20360c<? super T> cVar = TakeUntilMainSubscriber.this.actual;
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                C18526g.m16558a((AbstractC20360c<?>) cVar, th, (AtomicInteger) takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            @Override // org.p551b.AbstractC20360c
            public void onComplete() {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.f57026s);
                AbstractC20360c<? super T> cVar = TakeUntilMainSubscriber.this.actual;
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                C18526g.m16557a(cVar, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }
        }
    }
}
