package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* renamed from: io.reactivex.internal.operators.observable.w */
/* loaded from: classes3.dex */
public final class C18391w<T> extends AbstractC18238a<T, T> {
    public C18391w(AbstractC17740ae<T> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18392a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.w$a */
    /* loaded from: classes.dex */
    static final class C18392a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        AbstractC17742ag<? super T> f58499a;

        /* renamed from: b */
        AbstractC17789b f58500b;

        C18392a(AbstractC17742ag<? super T> agVar) {
            this.f58499a = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b bVar = this.f58500b;
            this.f58500b = EmptyComponent.INSTANCE;
            this.f58499a = EmptyComponent.asObserver();
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58500b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58500b, bVar)) {
                this.f58500b = bVar;
                this.f58499a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58499a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            AbstractC17742ag<? super T> agVar = this.f58499a;
            this.f58500b = EmptyComponent.INSTANCE;
            this.f58499a = EmptyComponent.asObserver();
            agVar.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            AbstractC17742ag<? super T> agVar = this.f58499a;
            this.f58500b = EmptyComponent.INSTANCE;
            this.f58499a = EmptyComponent.asObserver();
            agVar.onComplete();
        }
    }
}
