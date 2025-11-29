package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bb */
/* loaded from: classes3.dex */
public final class C18032bb<T> extends AbstractC17748ai<T> implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57183a;

    /* renamed from: b */
    final T f57184b;

    public C18032bb(AbstractC18536j<T> jVar, T t) {
        this.f57183a = jVar;
        this.f57184b = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f57183a.m16385a((AbstractC18541o) new C18033a(alVar, this.f57184b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableSingle(this.f57183a, this.f57184b, true));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bb$a */
    /* loaded from: classes.dex */
    static final class C18033a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f57185a;

        /* renamed from: b */
        final T f57186b;

        /* renamed from: c */
        AbstractC20361d f57187c;

        /* renamed from: d */
        boolean f57188d;

        /* renamed from: e */
        T f57189e;

        C18033a(AbstractC17751al<? super T> alVar, T t) {
            this.f57185a = alVar;
            this.f57186b = t;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57187c, dVar)) {
                this.f57187c = dVar;
                this.f57185a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57188d) {
                if (this.f57189e != null) {
                    this.f57188d = true;
                    this.f57187c.cancel();
                    this.f57187c = SubscriptionHelper.CANCELLED;
                    this.f57185a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f57189e = t;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57188d) {
                C17793a.m17090a(th);
                return;
            }
            this.f57188d = true;
            this.f57187c = SubscriptionHelper.CANCELLED;
            this.f57185a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57188d) {
                this.f57188d = true;
                this.f57187c = SubscriptionHelper.CANCELLED;
                T t = this.f57189e;
                this.f57189e = null;
                if (t == null) {
                    t = this.f57186b;
                }
                if (t != null) {
                    this.f57185a.onSuccess(t);
                } else {
                    this.f57185a.onError(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57187c.cancel();
            this.f57187c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57187c == SubscriptionHelper.CANCELLED;
        }
    }
}
