package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.ah */
/* loaded from: classes3.dex */
public final class C17996ah<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    private final AbstractC18590z<T> f57112b;

    public C17996ah(AbstractC18590z<T> zVar) {
        this.f57112b = zVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57112b.subscribe(new C17997a(cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ah$a */
    /* loaded from: classes.dex */
    static class C17997a<T> implements AbstractC17742ag<T>, AbstractC20361d {

        /* renamed from: a */
        private final AbstractC20360c<? super T> f57113a;

        /* renamed from: b */
        private AbstractC17789b f57114b;

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
        }

        C17997a(AbstractC20360c<? super T> cVar) {
            this.f57113a = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57113a.onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57113a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f57113a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57114b = bVar;
            this.f57113a.onSubscribe(this);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57114b.dispose();
        }
    }
}
