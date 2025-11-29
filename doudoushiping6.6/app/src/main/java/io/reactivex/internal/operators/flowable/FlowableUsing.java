package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableUsing<T, D> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Callable<? extends D> f57054b;

    /* renamed from: c */
    final AbstractC17774h<? super D, ? extends AbstractC20359b<? extends T>> f57055c;

    /* renamed from: d */
    final AbstractC17773g<? super D> f57056d;

    /* renamed from: e */
    final boolean f57057e;

    public FlowableUsing(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC20359b<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        this.f57054b = callable;
        this.f57055c = hVar;
        this.f57056d = gVar;
        this.f57057e = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        try {
            D call = this.f57054b.call();
            try {
                ((AbstractC20359b) C17871a.m16931a(this.f57055c.apply(call), "The sourceSupplier returned a null Publisher")).subscribe(new UsingSubscriber(cVar, call, this.f57056d, this.f57057e));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                try {
                    this.f57056d.accept(call);
                    EmptySubscription.error(th, cVar);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    EmptySubscription.error(new CompositeException(th, th2), cVar);
                }
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            EmptySubscription.error(th3, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class UsingSubscriber<T, D> extends AtomicBoolean implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 5904473792286235046L;
        final AbstractC20360c<? super T> actual;
        final AbstractC17773g<? super D> disposer;
        final boolean eager;
        final D resource;

        /* renamed from: s */
        AbstractC20361d f57058s;

        UsingSubscriber(AbstractC20360c<? super T> cVar, D d, AbstractC17773g<? super D> gVar, boolean z) {
            this.actual = cVar;
            this.resource = d;
            this.disposer = gVar;
            this.eager = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57058s, dVar)) {
                this.f57058s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.eager) {
                Throwable th2 = null;
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept((D) this.resource);
                    } catch (Throwable th3) {
                        th2 = th3;
                        C17797a.m17024b(th2);
                    }
                }
                this.f57058s.cancel();
                if (th2 != null) {
                    this.actual.onError(new CompositeException(th, th2));
                } else {
                    this.actual.onError(th);
                }
            } else {
                this.actual.onError(th);
                this.f57058s.cancel();
                disposeAfter();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept((D) this.resource);
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.actual.onError(th);
                        return;
                    }
                }
                this.f57058s.cancel();
                this.actual.onComplete();
                return;
            }
            this.actual.onComplete();
            this.f57058s.cancel();
            disposeAfter();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57058s.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            disposeAfter();
            this.f57058s.cancel();
        }

        void disposeAfter() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept((D) this.resource);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
