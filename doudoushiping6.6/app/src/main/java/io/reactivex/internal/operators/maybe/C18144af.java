package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17822f;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.maybe.af */
/* loaded from: classes.dex */
public final class C18144af<T> extends AbstractC17748ai<T> implements AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57593a;

    /* renamed from: b */
    final T f57594b;

    public C18144af(AbstractC18587w<T> wVar, T t) {
        this.f57593a = wVar;
        this.f57594b = t;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57593a;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f57593a.mo15538a(new C18145a(alVar, this.f57594b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.af$a */
    /* loaded from: classes.dex */
    static final class C18145a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f57595a;

        /* renamed from: b */
        final T f57596b;

        /* renamed from: c */
        AbstractC17789b f57597c;

        C18145a(AbstractC17751al<? super T> alVar, T t) {
            this.f57595a = alVar;
            this.f57596b = t;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57597c.dispose();
            this.f57597c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57597c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57597c, bVar)) {
                this.f57597c = bVar;
                this.f57595a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57597c = DisposableHelper.DISPOSED;
            this.f57595a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57597c = DisposableHelper.DISPOSED;
            this.f57595a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57597c = DisposableHelper.DISPOSED;
            T t = this.f57596b;
            if (t != null) {
                this.f57595a.onSuccess(t);
            } else {
                this.f57595a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }
    }
}
