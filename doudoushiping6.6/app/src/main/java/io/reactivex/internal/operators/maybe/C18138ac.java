package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.maybe.ac */
/* loaded from: classes.dex */
public final class C18138ac<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super Throwable> f57576b;

    public C18138ac(AbstractC18587w<T> wVar, AbstractC17784r<? super Throwable> rVar) {
        super(wVar);
        this.f57576b = rVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18139a(tVar, this.f57576b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.ac$a */
    /* loaded from: classes.dex */
    static final class C18139a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57577a;

        /* renamed from: b */
        final AbstractC17784r<? super Throwable> f57578b;

        /* renamed from: c */
        AbstractC17789b f57579c;

        C18139a(AbstractC18584t<? super T> tVar, AbstractC17784r<? super Throwable> rVar) {
            this.f57577a = tVar;
            this.f57578b = rVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57579c, bVar)) {
                this.f57579c = bVar;
                this.f57577a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57577a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            try {
                if (this.f57578b.test(th)) {
                    this.f57577a.onComplete();
                } else {
                    this.f57577a.onError(th);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f57577a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57577a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57579c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57579c.isDisposed();
        }
    }
}
