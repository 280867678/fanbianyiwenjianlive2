package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.ak */
/* loaded from: classes3.dex */
public final class C18001ak<T> extends AbstractC17985a<T, T> {
    public C18001ak(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18002a(cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ak$a */
    /* loaded from: classes.dex */
    static final class C18002a<T> implements AbstractC17828l<T>, AbstractC18541o<T> {

        /* renamed from: d */
        final AbstractC20360c<? super T> f57118d;

        /* renamed from: g */
        AbstractC20361d f57119g;

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return true;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            return null;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return i & 2;
        }

        C18002a(AbstractC20360c<? super T> cVar) {
            this.f57118d = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57119g, dVar)) {
                this.f57119g = dVar;
                this.f57118d.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57118d.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57118d.onComplete();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57119g.cancel();
        }
    }
}
