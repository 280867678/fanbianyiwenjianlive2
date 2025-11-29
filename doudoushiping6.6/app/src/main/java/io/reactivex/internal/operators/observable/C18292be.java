package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.be */
/* loaded from: classes3.dex */
public final class C18292be<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58183a;

    /* renamed from: b */
    final R f58184b;

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f58185c;

    public C18292be(AbstractC17740ae<T> aeVar, R r, AbstractC17769c<R, ? super T, R> cVar) {
        this.f58183a = aeVar;
        this.f58184b = r;
        this.f58185c = cVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        this.f58183a.subscribe(new C18293a(alVar, this.f58185c, this.f58184b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.be$a */
    /* loaded from: classes.dex */
    static final class C18293a<T, R> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super R> f58186a;

        /* renamed from: b */
        final AbstractC17769c<R, ? super T, R> f58187b;

        /* renamed from: c */
        R f58188c;

        /* renamed from: d */
        AbstractC17789b f58189d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18293a(AbstractC17751al<? super R> alVar, AbstractC17769c<R, ? super T, R> cVar, R r) {
            this.f58186a = alVar;
            this.f58188c = r;
            this.f58187b = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58189d, bVar)) {
                this.f58189d = bVar;
                this.f58186a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            R r = this.f58188c;
            if (r != null) {
                try {
                    this.f58188c = (R) C17871a.m16931a(this.f58187b.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58189d.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58188c != null) {
                this.f58188c = null;
                this.f58186a.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            R r = this.f58188c;
            if (r != null) {
                this.f58188c = null;
                this.f58186a.onSuccess(r);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58189d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58189d.isDisposed();
        }
    }
}
