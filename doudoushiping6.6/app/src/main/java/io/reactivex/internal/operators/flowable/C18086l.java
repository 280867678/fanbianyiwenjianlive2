package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.l */
/* loaded from: classes3.dex */
public final class C18086l<T, U> extends AbstractC17748ai<U> implements AbstractC17818b<U> {

    /* renamed from: a */
    final AbstractC18536j<T> f57377a;

    /* renamed from: b */
    final Callable<? extends U> f57378b;

    /* renamed from: c */
    final AbstractC17768b<? super U, ? super T> f57379c;

    public C18086l(AbstractC18536j<T> jVar, Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        this.f57377a = jVar;
        this.f57378b = callable;
        this.f57379c = bVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super U> alVar) {
        try {
            this.f57377a.m16385a((AbstractC18541o) new C18087a(alVar, C17871a.m16931a(this.f57378b.call(), "The initialSupplier returned a null value"), this.f57379c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, alVar);
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<U> mo16805M_() {
        return C17793a.m17098a(new FlowableCollect(this.f57377a, this.f57378b, this.f57379c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.l$a */
    /* loaded from: classes.dex */
    static final class C18087a<T, U> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super U> f57380a;

        /* renamed from: b */
        final AbstractC17768b<? super U, ? super T> f57381b;

        /* renamed from: c */
        final U f57382c;

        /* renamed from: d */
        AbstractC20361d f57383d;

        /* renamed from: e */
        boolean f57384e;

        C18087a(AbstractC17751al<? super U> alVar, U u, AbstractC17768b<? super U, ? super T> bVar) {
            this.f57380a = alVar;
            this.f57381b = bVar;
            this.f57382c = u;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57383d, dVar)) {
                this.f57383d = dVar;
                this.f57380a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57384e) {
                try {
                    this.f57381b.accept((U) this.f57382c, t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57383d.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57384e) {
                C17793a.m17090a(th);
                return;
            }
            this.f57384e = true;
            this.f57383d = SubscriptionHelper.CANCELLED;
            this.f57380a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57384e) {
                this.f57384e = true;
                this.f57383d = SubscriptionHelper.CANCELLED;
                this.f57380a.onSuccess((U) this.f57382c);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57383d.cancel();
            this.f57383d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57383d == SubscriptionHelper.CANCELLED;
        }
    }
}
