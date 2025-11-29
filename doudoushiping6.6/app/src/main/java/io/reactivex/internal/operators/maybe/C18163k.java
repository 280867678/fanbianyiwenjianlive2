package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.maybe.k */
/* loaded from: classes.dex */
public final class C18163k<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f57623b;

    public C18163k(AbstractC18587w<T> wVar, AbstractC17784r<? super T> rVar) {
        super(wVar);
        this.f57623b = rVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18164a(tVar, this.f57623b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.k$a */
    /* loaded from: classes.dex */
    static final class C18164a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57624a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57625b;

        /* renamed from: c */
        AbstractC17789b f57626c;

        C18164a(AbstractC18584t<? super T> tVar, AbstractC17784r<? super T> rVar) {
            this.f57624a = tVar;
            this.f57625b = rVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b bVar = this.f57626c;
            this.f57626c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57626c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57626c, bVar)) {
                this.f57626c = bVar;
                this.f57624a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                if (this.f57625b.test(t)) {
                    this.f57624a.onSuccess(t);
                } else {
                    this.f57624a.onComplete();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57624a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57624a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57624a.onComplete();
        }
    }
}
