package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableSamplePublisher<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC20359b<T> f56967b;

    /* renamed from: c */
    final AbstractC20359b<?> f56968c;

    /* renamed from: d */
    final boolean f56969d;

    public FlowableSamplePublisher(AbstractC20359b<T> bVar, AbstractC20359b<?> bVar2, boolean z) {
        this.f56967b = bVar;
        this.f56968c = bVar2;
        this.f56969d = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        C18583e eVar = new C18583e(cVar);
        if (this.f56969d) {
            this.f56967b.subscribe(new SampleMainEmitLast(eVar, this.f56968c));
        } else {
            this.f56967b.subscribe(new SampleMainNoLast(eVar, this.f56968c));
        }
    }

    /* loaded from: classes.dex */
    static abstract class SamplePublisherSubscriber<T> extends AtomicReference<T> implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -3517602651313910099L;
        final AbstractC20360c<? super T> actual;

        /* renamed from: s */
        AbstractC20361d f56970s;
        final AbstractC20359b<?> sampler;
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<AbstractC20361d> other = new AtomicReference<>();

        abstract void completeMain();

        abstract void completeOther();

        abstract void run();

        SamplePublisherSubscriber(AbstractC20360c<? super T> cVar, AbstractC20359b<?> bVar) {
            this.actual = cVar;
            this.sampler = bVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56970s, dVar)) {
                this.f56970s = dVar;
                this.actual.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new C17973a(this));
                    dVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.other);
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            completeMain();
        }

        void setOther(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this.other, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            this.f56970s.cancel();
        }

        public void error(Throwable th) {
            this.f56970s.cancel();
            this.actual.onError(th);
        }

        public void complete() {
            this.f56970s.cancel();
            completeOther();
        }

        void emit() {
            T andSet = getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (this.requested.get() != 0) {
                this.actual.onNext(andSet);
                C18521b.m16574c(this.requested, 1L);
                return;
            }
            cancel();
            this.actual.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableSamplePublisher$a */
    /* loaded from: classes.dex */
    static final class C17973a<T> implements AbstractC18541o<Object> {

        /* renamed from: a */
        final SamplePublisherSubscriber<T> f56971a;

        C17973a(SamplePublisherSubscriber<T> samplePublisherSubscriber) {
            this.f56971a = samplePublisherSubscriber;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f56971a.setOther(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            this.f56971a.run();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f56971a.error(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f56971a.complete();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        SampleMainNoLast(AbstractC20360c<? super T> cVar, AbstractC20359b<?> bVar) {
            super(cVar, bVar);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void completeMain() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void completeOther() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void run() {
            emit();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        volatile boolean done;
        final AtomicInteger wip = new AtomicInteger();

        SampleMainEmitLast(AbstractC20360c<? super T> cVar, AbstractC20359b<?> bVar) {
            super(cVar, bVar);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void completeMain() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                emit();
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void completeOther() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                emit();
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        void run() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    boolean z = this.done;
                    emit();
                    if (z) {
                        this.actual.onComplete();
                        return;
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }
}
