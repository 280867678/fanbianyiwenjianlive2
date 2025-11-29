package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.p472a.AbstractC17817a;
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
public final class FlowableSkipUntil<T, U> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC20359b<U> f57003c;

    public FlowableSkipUntil(AbstractC18536j<T> jVar, AbstractC20359b<U> bVar) {
        super(jVar);
        this.f57003c = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(cVar);
        cVar.onSubscribe(skipUntilMainSubscriber);
        this.f57003c.subscribe(skipUntilMainSubscriber.other);
        this.f57088b.m16385a((AbstractC18541o) skipUntilMainSubscriber);
    }

    /* loaded from: classes.dex */
    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements AbstractC17817a<T>, AbstractC20361d {
        private static final long serialVersionUID = -6270983465606289181L;
        final AbstractC20360c<? super T> actual;
        volatile boolean gate;

        /* renamed from: s */
        final AtomicReference<AbstractC20361d> f57004s = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final SkipUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicThrowable error = new AtomicThrowable();

        SkipUntilMainSubscriber(AbstractC20360c<? super T> cVar) {
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.f57004s, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t)) {
                this.f57004s.get().request(1L);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (!this.gate) {
                return false;
            }
            C18526g.m16559a(this.actual, t, this, this.error);
            return true;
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
            SubscriptionHelper.deferredRequest(this.f57004s, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.f57004s);
            SubscriptionHelper.cancel(this.other);
        }

        /* loaded from: classes.dex */
        final class OtherSubscriber extends AtomicReference<AbstractC20361d> implements AbstractC18541o<Object> {
            private static final long serialVersionUID = -5592042965931999169L;

            OtherSubscriber() {
            }

            @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
            public void onSubscribe(AbstractC20361d dVar) {
                SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
            }

            @Override // org.p551b.AbstractC20360c
            public void onNext(Object obj) {
                SkipUntilMainSubscriber.this.gate = true;
                get().cancel();
            }

            @Override // org.p551b.AbstractC20360c
            public void onError(Throwable th) {
                SubscriptionHelper.cancel(SkipUntilMainSubscriber.this.f57004s);
                AbstractC20360c<? super T> cVar = SkipUntilMainSubscriber.this.actual;
                SkipUntilMainSubscriber skipUntilMainSubscriber = SkipUntilMainSubscriber.this;
                C18526g.m16558a((AbstractC20360c<?>) cVar, th, (AtomicInteger) skipUntilMainSubscriber, skipUntilMainSubscriber.error);
            }

            @Override // org.p551b.AbstractC20360c
            public void onComplete() {
                SkipUntilMainSubscriber.this.gate = true;
            }
        }
    }
}
