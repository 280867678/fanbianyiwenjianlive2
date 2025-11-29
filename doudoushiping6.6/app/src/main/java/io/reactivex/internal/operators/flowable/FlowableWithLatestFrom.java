package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableWithLatestFrom<T, U, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17769c<? super T, ? super U, ? extends R> f57073c;

    /* renamed from: d */
    final AbstractC20359b<? extends U> f57074d;

    public FlowableWithLatestFrom(AbstractC18536j<T> jVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, AbstractC20359b<? extends U> bVar) {
        super(jVar);
        this.f57073c = cVar;
        this.f57074d = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        C18583e eVar = new C18583e(cVar);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(eVar, this.f57073c);
        eVar.onSubscribe(withLatestFromSubscriber);
        this.f57074d.subscribe(new C17983a(withLatestFromSubscriber));
        this.f57088b.m16385a((AbstractC18541o) withLatestFromSubscriber);
    }

    /* loaded from: classes.dex */
    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements AbstractC17817a<T>, AbstractC20361d {
        private static final long serialVersionUID = -312246233408980075L;
        final AbstractC20360c<? super R> actual;
        final AbstractC17769c<? super T, ? super U, ? extends R> combiner;

        /* renamed from: s */
        final AtomicReference<AbstractC20361d> f57075s = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<AbstractC20361d> other = new AtomicReference<>();

        WithLatestFromSubscriber(AbstractC20360c<? super R> cVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar2) {
            this.actual = cVar;
            this.combiner = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.f57075s, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t)) {
                this.f57075s.get().request(1L);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    this.actual.onNext(C17871a.m16931a(this.combiner.apply(t, u), "The combiner returned a null value"));
                    return true;
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    this.actual.onError(th);
                }
            }
            return false;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.other);
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.actual.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.f57075s, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.f57075s);
            SubscriptionHelper.cancel(this.other);
        }

        public boolean setOther(AbstractC20361d dVar) {
            return SubscriptionHelper.setOnce(this.other, dVar);
        }

        public void otherError(Throwable th) {
            SubscriptionHelper.cancel(this.f57075s);
            this.actual.onError(th);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWithLatestFrom$a */
    /* loaded from: classes.dex */
    final class C17983a implements AbstractC18541o<U> {

        /* renamed from: b */
        private final WithLatestFromSubscriber<T, U, R> f57077b;

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
        }

        C17983a(WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber) {
            this.f57077b = withLatestFromSubscriber;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (this.f57077b.setOther(dVar)) {
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(U u) {
            this.f57077b.lazySet(u);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57077b.otherError(th);
        }
    }
}
