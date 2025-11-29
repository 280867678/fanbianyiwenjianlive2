package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.u */
/* loaded from: classes3.dex */
public final class C18106u<T, K> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super T, K> f57428c;

    /* renamed from: d */
    final Callable<? extends Collection<? super K>> f57429d;

    public C18106u(AbstractC18536j<T> jVar, AbstractC17774h<? super T, K> hVar, Callable<? extends Collection<? super K>> callable) {
        super(jVar);
        this.f57428c = hVar;
        this.f57429d = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        try {
            this.f57088b.m16385a((AbstractC18541o) new C18107a(cVar, this.f57428c, (Collection) C17871a.m16931a(this.f57429d.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.u$a */
    /* loaded from: classes.dex */
    static final class C18107a<T, K> extends AbstractC18507b<T, T> {

        /* renamed from: d */
        final Collection<? super K> f57430d;

        /* renamed from: g */
        final AbstractC17774h<? super T, K> f57431g;

        C18107a(AbstractC20360c<? super T> cVar, AbstractC17774h<? super T, K> hVar, Collection<? super K> collection) {
            super(cVar);
            this.f57431g = hVar;
            this.f57430d = collection;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58918m) {
                if (this.f58919n == 0) {
                    try {
                        if (this.f57430d.add(C17871a.m16931a(this.f57431g.apply(t), "The keySelector returned a null key"))) {
                            this.f58915j.onNext(t);
                        } else {
                            this.f58916k.request(1L);
                        }
                    } catch (Throwable th) {
                        m16596a(th);
                    }
                } else {
                    this.f58915j.onNext(null);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18507b, org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58918m) {
                C17793a.m17090a(th);
                return;
            }
            this.f58918m = true;
            this.f57430d.clear();
            this.f58915j.onError(th);
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18507b, org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58918m) {
                this.f58918m = true;
                this.f57430d.clear();
                this.f58915j.onComplete();
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16597a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll;
            while (true) {
                poll = this.f58917l.poll();
                if (poll == null || this.f57430d.add((Object) C17871a.m16931a(this.f57431g.apply(poll), "The keySelector returned a null key"))) {
                    break;
                } else if (this.f58919n == 2) {
                    this.f58916k.request(1L);
                }
            }
            return poll;
        }

        @Override // io.reactivex.internal.subscribers.AbstractC18507b, io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f57430d.clear();
            super.clear();
        }
    }
}
