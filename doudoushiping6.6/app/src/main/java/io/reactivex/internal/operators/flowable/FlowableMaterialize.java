package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.C18589y;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableMaterialize<T> extends AbstractC17985a<T, C18589y<T>> {
    public FlowableMaterialize(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super C18589y<T>> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new MaterializeSubscriber(cVar));
    }

    /* loaded from: classes.dex */
    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, C18589y<T>> {
        private static final long serialVersionUID = -3740826063558713822L;

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        protected /* bridge */ /* synthetic */ void onDrop(Object obj) {
            onDrop((C18589y) ((C18589y) obj));
        }

        MaterializeSubscriber(AbstractC20360c<? super C18589y<T>> cVar) {
            super(cVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(C18589y.m15536a(t));
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            complete(C18589y.m15535a(th));
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            complete(C18589y.m15530f());
        }

        protected void onDrop(C18589y<T> yVar) {
            if (yVar.m15534b()) {
                C17793a.m17090a(yVar.m15531e());
            }
        }
    }
}
