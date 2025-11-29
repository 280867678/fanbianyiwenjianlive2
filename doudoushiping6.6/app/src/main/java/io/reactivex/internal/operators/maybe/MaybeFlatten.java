package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeFlatten<T, R> extends AbstractC18134a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f57527b;

    public MaybeFlatten(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        super(wVar);
        this.f57527b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f57570a.mo15538a(new FlatMapMaybeObserver(tVar, this.f57527b));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4375739915521278546L;
        final AbstractC18584t<? super R> actual;

        /* renamed from: d */
        AbstractC17789b f57528d;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;

        FlatMapMaybeObserver(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
            this.actual = tVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.f57528d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57528d, bVar)) {
                this.f57528d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null MaybeSource");
                if (!isDisposed()) {
                    wVar.mo15538a(new C18127a());
                }
            } catch (Exception e) {
                C17797a.m17024b(e);
                this.actual.onError(e);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
        }

        /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatten$FlatMapMaybeObserver$a */
        /* loaded from: classes.dex */
        final class C18127a implements AbstractC18584t<R> {
            C18127a() {
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(FlatMapMaybeObserver.this, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(R r) {
                FlatMapMaybeObserver.this.actual.onSuccess(r);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.actual.onError(th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                FlatMapMaybeObserver.this.actual.onComplete();
            }
        }
    }
}
