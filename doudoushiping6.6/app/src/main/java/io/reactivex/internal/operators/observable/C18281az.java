package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.C18589y;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.observable.az */
/* loaded from: classes3.dex */
public final class C18281az<T> extends AbstractC18238a<T, C18589y<T>> {
    public C18281az(AbstractC17740ae<T> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super C18589y<T>> agVar) {
        this.f58049a.subscribe(new C18282a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.az$a */
    /* loaded from: classes.dex */
    static final class C18282a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super C18589y<T>> f58157a;

        /* renamed from: b */
        AbstractC17789b f58158b;

        C18282a(AbstractC17742ag<? super C18589y<T>> agVar) {
            this.f58157a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58158b, bVar)) {
                this.f58158b = bVar;
                this.f58157a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58158b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58158b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58157a.onNext(C18589y.m15536a(t));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58157a.onNext(C18589y.m15535a(th));
            this.f58157a.onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58157a.onNext(C18589y.m15530f());
            this.f58157a.onComplete();
        }
    }
}
