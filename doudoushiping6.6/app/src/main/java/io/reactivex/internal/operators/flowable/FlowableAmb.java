package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableAmb<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC20359b<? extends T>[] f56705b;

    /* renamed from: c */
    final Iterable<? extends AbstractC20359b<? extends T>> f56706c;

    public FlowableAmb(AbstractC20359b<? extends T>[] bVarArr, Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        this.f56705b = bVarArr;
        this.f56706c = iterable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        int i;
        AbstractC20359b<? extends T>[] bVarArr = this.f56705b;
        if (bVarArr == null) {
            bVarArr = new AbstractC20359b[8];
            try {
                i = 0;
                for (AbstractC20359b<? extends T> bVar : this.f56706c) {
                    if (bVar == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), cVar);
                        return;
                    }
                    if (i == bVarArr.length) {
                        AbstractC20359b<? extends T>[] bVarArr2 = new AbstractC20359b[(i >> 2) + i];
                        System.arraycopy(bVarArr, 0, bVarArr2, 0, i);
                        bVarArr = bVarArr2;
                    }
                    i++;
                    bVarArr[i] = bVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptySubscription.error(th, cVar);
                return;
            }
        } else {
            i = bVarArr.length;
        }
        if (i == 0) {
            EmptySubscription.complete(cVar);
        } else if (i == 1) {
            bVarArr[0].subscribe(cVar);
        } else {
            new C17934a(cVar, i).m16908a(bVarArr);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableAmb$a */
    /* loaded from: classes.dex */
    static final class C17934a<T> implements AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f56707a;

        /* renamed from: b */
        final AmbInnerSubscriber<T>[] f56708b;

        /* renamed from: c */
        final AtomicInteger f56709c = new AtomicInteger();

        C17934a(AbstractC20360c<? super T> cVar, int i) {
            this.f56707a = cVar;
            this.f56708b = new AmbInnerSubscriber[i];
        }

        /* renamed from: a */
        public void m16908a(AbstractC20359b<? extends T>[] bVarArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f56708b;
            int length = ambInnerSubscriberArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(this, i2, this.f56707a);
                i = i2;
            }
            this.f56709c.lazySet(0);
            this.f56707a.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.f56709c.get() == 0; i3++) {
                bVarArr[i3].subscribe(ambInnerSubscriberArr[i3]);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                int i = this.f56709c.get();
                if (i > 0) {
                    this.f56708b[i - 1].request(j);
                } else if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f56708b) {
                        ambInnerSubscriber.request(j);
                    }
                }
            }
        }

        /* renamed from: a */
        public boolean m16909a(int i) {
            int i2 = 0;
            if (this.f56709c.get() != 0 || !this.f56709c.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f56708b;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.f56709c.get() != -1) {
                this.f56709c.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f56708b) {
                    ambInnerSubscriber.cancel();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AmbInnerSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -1185974347409665484L;
        final AbstractC20360c<? super T> actual;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final C17934a<T> parent;
        boolean won;

        AmbInnerSubscriber(C17934a<T> aVar, int i, AbstractC20360c<? super T> cVar) {
            this.parent = aVar;
            this.index = i;
            this.actual = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, dVar);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.won) {
                this.actual.onNext(t);
            } else if (this.parent.m16909a(this.index)) {
                this.won = true;
                this.actual.onNext(t);
            } else {
                get().cancel();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.won) {
                this.actual.onError(th);
            } else if (this.parent.m16909a(this.index)) {
                this.won = true;
                this.actual.onError(th);
            } else {
                get().cancel();
                C17793a.m17090a(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.won) {
                this.actual.onComplete();
            } else if (this.parent.m16909a(this.index)) {
                this.won = true;
                this.actual.onComplete();
            } else {
                get().cancel();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }
}
