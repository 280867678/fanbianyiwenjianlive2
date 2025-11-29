package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.processors.AbstractC18569a;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRepeatWhen<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> f56942c;

    public FlowableRepeatWhen(AbstractC18536j<T> jVar, AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> hVar) {
        super(jVar);
        this.f56942c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        C18583e eVar = new C18583e(cVar);
        AbstractC18569a<T> ac = UnicastProcessor.m15819m(8).m15818ac();
        try {
            AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f56942c.apply(ac), "handler returned a null Publisher");
            WhenReceiver whenReceiver = new WhenReceiver(this.f57088b);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(eVar, ac, whenReceiver);
            whenReceiver.subscriber = repeatWhenSubscriber;
            cVar.onSubscribe(repeatWhenSubscriber);
            bVar.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class WhenReceiver<T, U> extends AtomicInteger implements AbstractC18541o<Object>, AbstractC20361d {
        private static final long serialVersionUID = 2827772011130406689L;
        final AbstractC20359b<T> source;
        WhenSourceSubscriber<T, U> subscriber;
        final AtomicReference<AbstractC20361d> subscription = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        /* JADX INFO: Access modifiers changed from: package-private */
        public WhenReceiver(AbstractC20359b<T> bVar) {
            this.source = bVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.subscription, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (!SubscriptionHelper.isCancelled(this.subscription.get())) {
                    this.source.subscribe(this.subscriber);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.subscriber.cancel();
            this.subscriber.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.subscriber.cancel();
            this.subscriber.actual.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.subscription, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.subscription);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements AbstractC18541o<T> {
        private static final long serialVersionUID = -5604623027276966720L;
        protected final AbstractC20360c<? super T> actual;
        protected final AbstractC18569a<U> processor;
        private long produced;
        protected final AbstractC20361d receiver;

        /* JADX INFO: Access modifiers changed from: package-private */
        public WhenSourceSubscriber(AbstractC20360c<? super T> cVar, AbstractC18569a<U> aVar, AbstractC20361d dVar) {
            this.actual = cVar;
            this.processor = aVar;
            this.receiver = dVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public final void onSubscribe(AbstractC20361d dVar) {
            setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public final void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void again(U u) {
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.receiver.request(1L);
            this.processor.onNext(u);
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.p551b.AbstractC20361d
        public final void cancel() {
            super.cancel();
            this.receiver.cancel();
        }
    }

    /* loaded from: classes.dex */
    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        private static final long serialVersionUID = -2680129890138081029L;

        RepeatWhenSubscriber(AbstractC20360c<? super T> cVar, AbstractC18569a<Object> aVar, AbstractC20361d dVar) {
            super(cVar, aVar, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.receiver.cancel();
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            again(0);
        }
    }
}
