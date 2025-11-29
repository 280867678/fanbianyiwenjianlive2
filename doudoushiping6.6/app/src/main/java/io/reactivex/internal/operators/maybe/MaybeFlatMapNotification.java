package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractC18134a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f57514b;

    /* renamed from: c */
    final AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends R>> f57515c;

    /* renamed from: d */
    final Callable<? extends AbstractC18587w<? extends R>> f57516d;

    public MaybeFlatMapNotification(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends R>> hVar2, Callable<? extends AbstractC18587w<? extends R>> callable) {
        super(wVar);
        this.f57514b = hVar;
        this.f57515c = hVar2;
        this.f57516d = callable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f57570a.mo15538a(new FlatMapMaybeObserver(tVar, this.f57514b, this.f57515c, this.f57516d));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4375739915521278546L;
        final AbstractC18584t<? super R> actual;

        /* renamed from: d */
        AbstractC17789b f57517d;
        final Callable<? extends AbstractC18587w<? extends R>> onCompleteSupplier;
        final AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends R>> onErrorMapper;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> onSuccessMapper;

        FlatMapMaybeObserver(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends R>> hVar2, Callable<? extends AbstractC18587w<? extends R>> callable) {
            this.actual = tVar;
            this.onSuccessMapper = hVar;
            this.onErrorMapper = hVar2;
            this.onCompleteSupplier = callable;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.f57517d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57517d, bVar)) {
                this.f57517d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                ((AbstractC18587w) C17871a.m16931a(this.onSuccessMapper.apply(t), "The onSuccessMapper returned a null MaybeSource")).mo15538a(new C18124a());
            } catch (Exception e) {
                C17797a.m17024b(e);
                this.actual.onError(e);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            try {
                ((AbstractC18587w) C17871a.m16931a(this.onErrorMapper.apply(th), "The onErrorMapper returned a null MaybeSource")).mo15538a(new C18124a());
            } catch (Exception e) {
                C17797a.m17024b(e);
                this.actual.onError(new CompositeException(th, e));
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            try {
                ((AbstractC18587w) C17871a.m16931a(this.onCompleteSupplier.call(), "The onCompleteSupplier returned a null MaybeSource")).mo15538a(new C18124a());
            } catch (Exception e) {
                C17797a.m17024b(e);
                this.actual.onError(e);
            }
        }

        /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapNotification$FlatMapMaybeObserver$a */
        /* loaded from: classes.dex */
        final class C18124a implements AbstractC18584t<R> {
            C18124a() {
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
