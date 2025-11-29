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
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bj */
/* loaded from: classes3.dex */
public final class C18047bj<T, U extends Collection<? super T>> extends AbstractC17748ai<U> implements AbstractC17818b<U> {

    /* renamed from: a */
    final AbstractC18536j<T> f57223a;

    /* renamed from: b */
    final Callable<U> f57224b;

    public C18047bj(AbstractC18536j<T> jVar) {
        this(jVar, ArrayListSupplier.asCallable());
    }

    public C18047bj(AbstractC18536j<T> jVar, Callable<U> callable) {
        this.f57223a = jVar;
        this.f57224b = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super U> alVar) {
        try {
            this.f57223a.m16385a((AbstractC18541o) new C18048a(alVar, (Collection) C17871a.m16931a(this.f57224b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<U> mo16805M_() {
        return C17793a.m17098a(new FlowableToList(this.f57223a, this.f57224b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bj$a */
    /* loaded from: classes.dex */
    static final class C18048a<T, U extends Collection<? super T>> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super U> f57225a;

        /* renamed from: b */
        AbstractC20361d f57226b;

        /* renamed from: c */
        U f57227c;

        C18048a(AbstractC17751al<? super U> alVar, U u) {
            this.f57225a = alVar;
            this.f57227c = u;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57226b, dVar)) {
                this.f57226b = dVar;
                this.f57225a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57227c.add(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57227c = null;
            this.f57226b = SubscriptionHelper.CANCELLED;
            this.f57225a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57226b = SubscriptionHelper.CANCELLED;
            this.f57225a.onSuccess(this.f57227c);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57226b.cancel();
            this.f57226b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57226b == SubscriptionHelper.CANCELLED;
        }
    }
}
