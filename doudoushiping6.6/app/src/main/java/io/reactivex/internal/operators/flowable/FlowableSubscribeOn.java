package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableSubscribeOn<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17743ah f57005c;

    /* renamed from: d */
    final boolean f57006d;

    public FlowableSubscribeOn(AbstractC18536j<T> jVar, AbstractC17743ah ahVar, boolean z) {
        super(jVar);
        this.f57005c = ahVar;
        this.f57006d = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        AbstractC17743ah.AbstractC17746c b = this.f57005c.mo16608b();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(cVar, b, this.f57088b, this.f57006d);
        cVar.onSubscribe(subscribeOnSubscriber);
        b.mo16605a(subscribeOnSubscriber);
    }

    /* loaded from: classes.dex */
    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = 8094547886072529208L;
        final AbstractC20360c<? super T> actual;
        final boolean nonScheduledRequests;
        AbstractC20359b<T> source;
        final AbstractC17743ah.AbstractC17746c worker;

        /* renamed from: s */
        final AtomicReference<AbstractC20361d> f57007s = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        SubscribeOnSubscriber(AbstractC20360c<? super T> cVar, AbstractC17743ah.AbstractC17746c cVar2, AbstractC20359b<T> bVar, boolean z) {
            this.actual = cVar;
            this.worker = cVar2;
            this.source = bVar;
            this.nonScheduledRequests = !z;
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            AbstractC20359b<T> bVar = this.source;
            this.source = null;
            bVar.subscribe(this);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this.f57007s, dVar)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, dVar);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
            this.worker.dispose();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
            this.worker.dispose();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                AbstractC20361d dVar = this.f57007s.get();
                if (dVar != null) {
                    requestUpstream(j, dVar);
                    return;
                }
                C18521b.m16577a(this.requested, j);
                AbstractC20361d dVar2 = this.f57007s.get();
                if (dVar2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, dVar2);
                    }
                }
            }
        }

        void requestUpstream(long j, AbstractC20361d dVar) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                dVar.request(j);
            } else {
                this.worker.mo16605a(new RunnableC17975a(dVar, j));
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.f57007s);
            this.worker.dispose();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.FlowableSubscribeOn$SubscribeOnSubscriber$a */
        /* loaded from: classes.dex */
        public static final class RunnableC17975a implements Runnable {

            /* renamed from: a */
            private final AbstractC20361d f57008a;

            /* renamed from: b */
            private final long f57009b;

            RunnableC17975a(AbstractC20361d dVar, long j) {
                this.f57008a = dVar;
                this.f57009b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f57008a.request(this.f57009b);
            }
        }
    }
}
