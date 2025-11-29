package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17768b;

/* renamed from: io.reactivex.internal.operators.maybe.g */
/* loaded from: classes.dex */
public final class C18158g<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17768b<? super T, ? super Throwable> f57616b;

    public C18158g(AbstractC18587w<T> wVar, AbstractC17768b<? super T, ? super Throwable> bVar) {
        super(wVar);
        this.f57616b = bVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18159a(tVar, this.f57616b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.g$a */
    /* loaded from: classes.dex */
    static final class C18159a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57617a;

        /* renamed from: b */
        final AbstractC17768b<? super T, ? super Throwable> f57618b;

        /* renamed from: c */
        AbstractC17789b f57619c;

        C18159a(AbstractC18584t<? super T> tVar, AbstractC17768b<? super T, ? super Throwable> bVar) {
            this.f57617a = tVar;
            this.f57618b = bVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57619c.dispose();
            this.f57619c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57619c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57619c, bVar)) {
                this.f57619c = bVar;
                this.f57617a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57619c = DisposableHelper.DISPOSED;
            try {
                this.f57618b.accept(t, null);
                this.f57617a.onSuccess(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57617a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57619c = DisposableHelper.DISPOSED;
            try {
                this.f57618b.accept(null, th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f57617a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57619c = DisposableHelper.DISPOSED;
            try {
                this.f57618b.accept(null, null);
                this.f57617a.onComplete();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57617a.onError(th);
            }
        }
    }
}
