package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.processors.AbstractC18569a;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.C18583e;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRetryWhen<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> f56966c;

    public FlowableRetryWhen(AbstractC18536j<T> jVar, AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> hVar) {
        super(jVar);
        this.f56966c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        C18583e eVar = new C18583e(cVar);
        AbstractC18569a<T> ac = UnicastProcessor.m15819m(8).m15818ac();
        try {
            AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f56966c.apply(ac), "handler returned a null Publisher");
            FlowableRepeatWhen.WhenReceiver whenReceiver = new FlowableRepeatWhen.WhenReceiver(this.f57088b);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(eVar, ac, whenReceiver);
            whenReceiver.subscriber = retryWhenSubscriber;
            cVar.onSubscribe(retryWhenSubscriber);
            bVar.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        RetryWhenSubscriber(AbstractC20360c<? super T> cVar, AbstractC18569a<Throwable> aVar, AbstractC20361d dVar) {
            super(cVar, aVar, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            again(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.receiver.cancel();
            this.actual.onComplete();
        }
    }
}
