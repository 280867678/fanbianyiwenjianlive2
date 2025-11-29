package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.ba */
/* loaded from: classes3.dex */
public final class C18030ba<T> extends AbstractC18571q<T> implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57178a;

    public C18030ba(AbstractC18536j<T> jVar) {
        this.f57178a = jVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57178a.m16385a((AbstractC18541o) new C18031a(tVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableSingle(this.f57178a, null, false));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ba$a */
    /* loaded from: classes.dex */
    static final class C18031a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57179a;

        /* renamed from: b */
        AbstractC20361d f57180b;

        /* renamed from: c */
        boolean f57181c;

        /* renamed from: d */
        T f57182d;

        C18031a(AbstractC18584t<? super T> tVar) {
            this.f57179a = tVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57180b, dVar)) {
                this.f57180b = dVar;
                this.f57179a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57181c) {
                if (this.f57182d != null) {
                    this.f57181c = true;
                    this.f57180b.cancel();
                    this.f57180b = SubscriptionHelper.CANCELLED;
                    this.f57179a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f57182d = t;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57181c) {
                C17793a.m17090a(th);
                return;
            }
            this.f57181c = true;
            this.f57180b = SubscriptionHelper.CANCELLED;
            this.f57179a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57181c) {
                this.f57181c = true;
                this.f57180b = SubscriptionHelper.CANCELLED;
                T t = this.f57182d;
                this.f57182d = null;
                if (t == null) {
                    this.f57179a.onComplete();
                } else {
                    this.f57179a.onSuccess(t);
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57180b.cancel();
            this.f57180b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57180b == SubscriptionHelper.CANCELLED;
        }
    }
}
