package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: io.reactivex.internal.operators.maybe.aa */
/* loaded from: classes.dex */
public final class C18135aa<T, R> extends AbstractC18134a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends R> f57571b;

    public C18135aa(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends R> hVar) {
        super(wVar);
        this.f57571b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f57570a.mo15538a(new C18136a(tVar, this.f57571b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.aa$a */
    /* loaded from: classes.dex */
    static final class C18136a<T, R> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super R> f57572a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f57573b;

        /* renamed from: c */
        AbstractC17789b f57574c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18136a(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends R> hVar) {
            this.f57572a = tVar;
            this.f57573b = hVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b bVar = this.f57574c;
            this.f57574c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57574c.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57574c, bVar)) {
                this.f57574c = bVar;
                this.f57572a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                this.f57572a.onSuccess(C17871a.m16931a(this.f57573b.apply(t), "The mapper returned a null item"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57572a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57572a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57572a.onComplete();
        }
    }
}
