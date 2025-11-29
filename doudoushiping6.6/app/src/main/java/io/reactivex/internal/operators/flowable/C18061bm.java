package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bm */
/* loaded from: classes3.dex */
public final class C18061bm<T, U, V> extends AbstractC17985a<T, V> {

    /* renamed from: c */
    final Iterable<U> f57288c;

    /* renamed from: d */
    final AbstractC17769c<? super T, ? super U, ? extends V> f57289d;

    public C18061bm(AbstractC18536j<T> jVar, Iterable<U> iterable, AbstractC17769c<? super T, ? super U, ? extends V> cVar) {
        super(jVar);
        this.f57288c = iterable;
        this.f57289d = cVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super V> cVar) {
        try {
            Iterator it2 = (Iterator) C17871a.m16931a(this.f57288c.iterator(), "The iterator returned by other is null");
            try {
                if (!it2.hasNext()) {
                    EmptySubscription.complete(cVar);
                } else {
                    this.f57088b.m16385a((AbstractC18541o) new C18062a(cVar, it2, this.f57289d));
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptySubscription.error(th, cVar);
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            EmptySubscription.error(th2, cVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bm$a */
    /* loaded from: classes.dex */
    static final class C18062a<T, U, V> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super V> f57290a;

        /* renamed from: b */
        final Iterator<U> f57291b;

        /* renamed from: c */
        final AbstractC17769c<? super T, ? super U, ? extends V> f57292c;

        /* renamed from: d */
        AbstractC20361d f57293d;

        /* renamed from: e */
        boolean f57294e;

        C18062a(AbstractC20360c<? super V> cVar, Iterator<U> it2, AbstractC17769c<? super T, ? super U, ? extends V> cVar2) {
            this.f57290a = cVar;
            this.f57291b = it2;
            this.f57292c = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57293d, dVar)) {
                this.f57293d = dVar;
                this.f57290a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57294e) {
                try {
                    try {
                        this.f57290a.onNext(C17871a.m16931a(this.f57292c.apply(t, C17871a.m16931a(this.f57291b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                        try {
                            if (!this.f57291b.hasNext()) {
                                this.f57294e = true;
                                this.f57293d.cancel();
                                this.f57290a.onComplete();
                            }
                        } catch (Throwable th) {
                            m16826a(th);
                        }
                    } catch (Throwable th2) {
                        m16826a(th2);
                    }
                } catch (Throwable th3) {
                    m16826a(th3);
                }
            }
        }

        /* renamed from: a */
        void m16826a(Throwable th) {
            C17797a.m17024b(th);
            this.f57294e = true;
            this.f57293d.cancel();
            this.f57290a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57294e) {
                C17793a.m17090a(th);
                return;
            }
            this.f57294e = true;
            this.f57290a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57294e) {
                this.f57294e = true;
                this.f57290a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57293d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57293d.cancel();
        }
    }
}
