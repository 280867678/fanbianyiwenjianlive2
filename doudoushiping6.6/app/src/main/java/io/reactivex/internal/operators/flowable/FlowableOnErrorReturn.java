package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20360c;

/* loaded from: classes2.dex */
public final class FlowableOnErrorReturn<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super Throwable, ? extends T> f56898c;

    public FlowableOnErrorReturn(AbstractC18536j<T> jVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
        super(jVar);
        this.f56898c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new OnErrorReturnSubscriber(cVar, this.f56898c));
    }

    /* loaded from: classes.dex */
    static final class OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
        private static final long serialVersionUID = -3740826063558713822L;
        final AbstractC17774h<? super Throwable, ? extends T> valueSupplier;

        OnErrorReturnSubscriber(AbstractC20360c<? super T> cVar, AbstractC17774h<? super Throwable, ? extends T> hVar) {
            super(cVar);
            this.valueSupplier = hVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            try {
                complete(C17871a.m16931a((Object) this.valueSupplier.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.actual.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
