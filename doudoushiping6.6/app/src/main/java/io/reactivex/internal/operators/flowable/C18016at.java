package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.at */
/* loaded from: classes3.dex */
public final class C18016at<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends T>> f57141c;

    /* renamed from: d */
    final boolean f57142d;

    public C18016at(AbstractC18536j<T> jVar, AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends T>> hVar, boolean z) {
        super(jVar);
        this.f57141c = hVar;
        this.f57142d = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        C18017a aVar = new C18017a(cVar, this.f57141c, this.f57142d);
        cVar.onSubscribe(aVar.f57146d);
        this.f57088b.m16385a((AbstractC18541o) aVar);
    }

    /* renamed from: io.reactivex.internal.operators.flowable.at$a */
    /* loaded from: classes.dex */
    static final class C18017a<T> implements AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57143a;

        /* renamed from: b */
        final AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends T>> f57144b;

        /* renamed from: c */
        final boolean f57145c;

        /* renamed from: d */
        final SubscriptionArbiter f57146d = new SubscriptionArbiter();

        /* renamed from: e */
        boolean f57147e;

        /* renamed from: f */
        boolean f57148f;

        C18017a(AbstractC20360c<? super T> cVar, AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends T>> hVar, boolean z) {
            this.f57143a = cVar;
            this.f57144b = hVar;
            this.f57145c = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f57146d.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57148f) {
                this.f57143a.onNext(t);
                if (!this.f57147e) {
                    this.f57146d.produced(1L);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.f57147e) {
                this.f57147e = true;
                if (!this.f57145c || (th instanceof Exception)) {
                    try {
                        AbstractC20359b<? extends T> apply = this.f57144b.apply(th);
                        if (apply == null) {
                            NullPointerException nullPointerException = new NullPointerException("Publisher is null");
                            nullPointerException.initCause(th);
                            this.f57143a.onError(nullPointerException);
                            return;
                        }
                        apply.subscribe(this);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        this.f57143a.onError(new CompositeException(th, th2));
                    }
                } else {
                    this.f57143a.onError(th);
                }
            } else if (this.f57148f) {
                C17793a.m17090a(th);
            } else {
                this.f57143a.onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57148f) {
                this.f57148f = true;
                this.f57147e = true;
                this.f57143a.onComplete();
            }
        }
    }
}
