package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.maybe.l */
/* loaded from: classes.dex */
public final class C18165l<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f57627a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f57628b;

    public C18165l(AbstractC17761ao<T> aoVar, AbstractC17784r<? super T> rVar) {
        this.f57627a = aoVar;
        this.f57628b = rVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57627a.mo17163a(new C18166a(tVar, this.f57628b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.l$a */
    /* loaded from: classes.dex */
    static final class C18166a<T> implements AbstractC17751al<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57629a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57630b;

        /* renamed from: c */
        AbstractC17789b f57631c;

        C18166a(AbstractC18584t<? super T> tVar, AbstractC17784r<? super T> rVar) {
            this.f57629a = tVar;
            this.f57630b = rVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b bVar = this.f57631c;
            this.f57631c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57631c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57631c, bVar)) {
                this.f57631c = bVar;
                this.f57629a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                if (this.f57630b.test(t)) {
                    this.f57629a.onSuccess(t);
                } else {
                    this.f57629a.onComplete();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57629a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f57629a.onError(th);
        }
    }
}
