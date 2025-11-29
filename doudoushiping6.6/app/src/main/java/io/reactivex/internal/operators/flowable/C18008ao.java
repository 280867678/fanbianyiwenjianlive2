package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.ao */
/* loaded from: classes3.dex */
public final class C18008ao<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC20359b<T> f57128a;

    /* renamed from: b */
    final T f57129b;

    public C18008ao(AbstractC20359b<T> bVar, T t) {
        this.f57128a = bVar;
        this.f57129b = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f57128a.subscribe(new C18009a(alVar, this.f57129b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ao$a */
    /* loaded from: classes.dex */
    static final class C18009a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f57130a;

        /* renamed from: b */
        final T f57131b;

        /* renamed from: c */
        AbstractC20361d f57132c;

        /* renamed from: d */
        T f57133d;

        C18009a(AbstractC17751al<? super T> alVar, T t) {
            this.f57130a = alVar;
            this.f57131b = t;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57132c.cancel();
            this.f57132c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57132c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57132c, dVar)) {
                this.f57132c = dVar;
                this.f57130a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57133d = t;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57132c = SubscriptionHelper.CANCELLED;
            this.f57133d = null;
            this.f57130a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57132c = SubscriptionHelper.CANCELLED;
            T t = this.f57133d;
            if (t != null) {
                this.f57133d = null;
                this.f57130a.onSuccess(t);
                return;
            }
            T t2 = this.f57131b;
            if (t2 != null) {
                this.f57130a.onSuccess(t2);
            } else {
                this.f57130a.onError(new NoSuchElementException());
            }
        }
    }
}
