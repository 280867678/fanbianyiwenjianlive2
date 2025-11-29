package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.maybe.f */
/* loaded from: classes.dex */
public final class C18156f<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17773g<? super T> f57612b;

    public C18156f(AbstractC18587w<T> wVar, AbstractC17773g<? super T> gVar) {
        super(wVar);
        this.f57612b = gVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18157a(tVar, this.f57612b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.f$a */
    /* loaded from: classes.dex */
    static final class C18157a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57613a;

        /* renamed from: b */
        final AbstractC17773g<? super T> f57614b;

        /* renamed from: c */
        AbstractC17789b f57615c;

        C18157a(AbstractC18584t<? super T> tVar, AbstractC17773g<? super T> gVar) {
            this.f57613a = tVar;
            this.f57614b = gVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57615c, bVar)) {
                this.f57615c = bVar;
                this.f57613a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57613a.onSuccess(t);
            try {
                this.f57614b.accept(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57613a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57613a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57615c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57615c.isDisposed();
        }
    }
}
