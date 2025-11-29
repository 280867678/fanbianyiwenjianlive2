package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableSkipLast<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final int f56995c;

    public FlowableSkipLast(AbstractC18536j<T> jVar, int i) {
        super(jVar);
        this.f56995c = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new SkipLastSubscriber(cVar, this.f56995c));
    }

    /* loaded from: classes.dex */
    static final class SkipLastSubscriber<T> extends ArrayDeque<T> implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -3807491841935125653L;
        final AbstractC20360c<? super T> actual;

        /* renamed from: s */
        AbstractC20361d f56996s;
        final int skip;

        SkipLastSubscriber(AbstractC20360c<? super T> cVar, int i) {
            super(i);
            this.actual = cVar;
            this.skip = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56996s, dVar)) {
                this.f56996s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.skip == size()) {
                this.actual.onNext((T) poll());
            } else {
                this.f56996s.request(1L);
            }
            offer(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f56996s.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56996s.cancel();
        }
    }
}
