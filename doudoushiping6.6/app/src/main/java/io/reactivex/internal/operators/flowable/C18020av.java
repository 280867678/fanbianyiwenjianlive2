package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.av */
/* loaded from: classes3.dex */
public final class C18020av<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC20359b<T> f57156a;

    /* renamed from: b */
    final R f57157b;

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f57158c;

    public C18020av(AbstractC20359b<T> bVar, R r, AbstractC17769c<R, ? super T, R> cVar) {
        this.f57156a = bVar;
        this.f57157b = r;
        this.f57158c = cVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        this.f57156a.subscribe(new C18021a(alVar, this.f57158c, this.f57157b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.av$a */
    /* loaded from: classes.dex */
    static final class C18021a<T, R> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super R> f57159a;

        /* renamed from: b */
        final AbstractC17769c<R, ? super T, R> f57160b;

        /* renamed from: c */
        R f57161c;

        /* renamed from: d */
        AbstractC20361d f57162d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18021a(AbstractC17751al<? super R> alVar, AbstractC17769c<R, ? super T, R> cVar, R r) {
            this.f57159a = alVar;
            this.f57161c = r;
            this.f57160b = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57162d, dVar)) {
                this.f57162d = dVar;
                this.f57159a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            R r = this.f57161c;
            if (r != null) {
                try {
                    this.f57161c = (R) C17871a.m16931a(this.f57160b.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57162d.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57161c != null) {
                this.f57161c = null;
                this.f57162d = SubscriptionHelper.CANCELLED;
                this.f57159a.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            R r = this.f57161c;
            if (r != null) {
                this.f57161c = null;
                this.f57162d = SubscriptionHelper.CANCELLED;
                this.f57159a.onSuccess(r);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57162d.cancel();
            this.f57162d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57162d == SubscriptionHelper.CANCELLED;
        }
    }
}
