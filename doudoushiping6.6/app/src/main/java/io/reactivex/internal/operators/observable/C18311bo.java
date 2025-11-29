package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;

/* renamed from: io.reactivex.internal.operators.observable.bo */
/* loaded from: classes3.dex */
public final class C18311bo<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17740ae<? extends T> f58238b;

    public C18311bo(AbstractC17740ae<T> aeVar, AbstractC17740ae<? extends T> aeVar2) {
        super(aeVar);
        this.f58238b = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18312a aVar = new C18312a(agVar, this.f58238b);
        agVar.onSubscribe(aVar.f58241c);
        this.f58049a.subscribe(aVar);
    }

    /* renamed from: io.reactivex.internal.operators.observable.bo$a */
    /* loaded from: classes.dex */
    static final class C18312a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58239a;

        /* renamed from: b */
        final AbstractC17740ae<? extends T> f58240b;

        /* renamed from: d */
        boolean f58242d = true;

        /* renamed from: c */
        final SequentialDisposable f58241c = new SequentialDisposable();

        C18312a(AbstractC17742ag<? super T> agVar, AbstractC17740ae<? extends T> aeVar) {
            this.f58239a = agVar;
            this.f58240b = aeVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58241c.update(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.f58242d) {
                this.f58242d = false;
            }
            this.f58239a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58239a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.f58242d) {
                this.f58242d = false;
                this.f58240b.subscribe(this);
                return;
            }
            this.f58239a.onComplete();
        }
    }
}
