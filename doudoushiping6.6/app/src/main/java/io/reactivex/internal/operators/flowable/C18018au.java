package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.p472a.AbstractC17824h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.au */
/* loaded from: classes3.dex */
public final class C18018au<T> extends AbstractC18571q<T> implements AbstractC17818b<T>, AbstractC17824h<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57149a;

    /* renamed from: b */
    final AbstractC17769c<T, T, T> f57150b;

    public C18018au(AbstractC18536j<T> jVar, AbstractC17769c<T, T, T> cVar) {
        this.f57149a = jVar;
        this.f57150b = cVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17824h
    /* renamed from: K_ */
    public AbstractC20359b<T> mo16844K_() {
        return this.f57149a;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableReduce(this.f57149a, this.f57150b));
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57149a.m16385a((AbstractC18541o) new C18019a(tVar, this.f57150b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.au$a */
    /* loaded from: classes.dex */
    static final class C18019a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57151a;

        /* renamed from: b */
        final AbstractC17769c<T, T, T> f57152b;

        /* renamed from: c */
        T f57153c;

        /* renamed from: d */
        AbstractC20361d f57154d;

        /* renamed from: e */
        boolean f57155e;

        C18019a(AbstractC18584t<? super T> tVar, AbstractC17769c<T, T, T> cVar) {
            this.f57151a = tVar;
            this.f57152b = cVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57154d.cancel();
            this.f57155e = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57155e;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57154d, dVar)) {
                this.f57154d = dVar;
                this.f57151a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57155e) {
                T t2 = this.f57153c;
                if (t2 == null) {
                    this.f57153c = t;
                    return;
                }
                try {
                    this.f57153c = (T) C17871a.m16931a((Object) this.f57152b.apply(t2, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57154d.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57155e) {
                C17793a.m17090a(th);
                return;
            }
            this.f57155e = true;
            this.f57151a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57155e) {
                this.f57155e = true;
                T t = this.f57153c;
                if (t != null) {
                    this.f57151a.onSuccess(t);
                } else {
                    this.f57151a.onComplete();
                }
            }
        }
    }
}
