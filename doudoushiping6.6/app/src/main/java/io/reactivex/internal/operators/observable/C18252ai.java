package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.ai */
/* loaded from: classes3.dex */
public final class C18252ai<T, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f58093b;

    public C18252ai(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
        super(aeVar);
        this.f58093b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        this.f58049a.subscribe(new C18253a(agVar, this.f58093b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ai$a */
    /* loaded from: classes.dex */
    static final class C18253a<T, R> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super R> f58094a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f58095b;

        /* renamed from: c */
        AbstractC17789b f58096c;

        C18253a(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
            this.f58094a = agVar;
            this.f58095b = hVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58096c, bVar)) {
                this.f58096c = bVar;
                this.f58094a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.f58096c != DisposableHelper.DISPOSED) {
                try {
                    AbstractC17742ag<? super R> agVar = this.f58094a;
                    for (R r : this.f58095b.apply(t)) {
                        try {
                            try {
                                agVar.onNext((Object) C17871a.m16931a(r, "The iterator returned a null value"));
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                this.f58096c.dispose();
                                onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            this.f58096c.dispose();
                            onError(th2);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    C17797a.m17024b(th3);
                    this.f58096c.dispose();
                    onError(th3);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58096c == DisposableHelper.DISPOSED) {
                C17793a.m17090a(th);
                return;
            }
            this.f58096c = DisposableHelper.DISPOSED;
            this.f58094a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.f58096c != DisposableHelper.DISPOSED) {
                this.f58096c = DisposableHelper.DISPOSED;
                this.f58094a.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58096c.isDisposed();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58096c.dispose();
            this.f58096c = DisposableHelper.DISPOSED;
        }
    }
}
