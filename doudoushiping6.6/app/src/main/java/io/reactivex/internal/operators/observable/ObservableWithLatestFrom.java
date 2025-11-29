package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.observers.C18560l;
import io.reactivex.p468c.AbstractC17769c;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17769c<? super T, ? super U, ? extends R> f58029b;

    /* renamed from: c */
    final AbstractC17740ae<? extends U> f58030c;

    public ObservableWithLatestFrom(AbstractC17740ae<T> aeVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, AbstractC17740ae<? extends U> aeVar2) {
        super(aeVar);
        this.f58029b = cVar;
        this.f58030c = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super R> agVar) {
        C18560l lVar = new C18560l(agVar);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(lVar, this.f58029b);
        lVar.onSubscribe(withLatestFromObserver);
        this.f58030c.subscribe(new C18235a(withLatestFromObserver));
        this.f58049a.subscribe(withLatestFromObserver);
    }

    /* loaded from: classes.dex */
    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -312246233408980075L;
        final AbstractC17742ag<? super R> actual;
        final AbstractC17769c<? super T, ? super U, ? extends R> combiner;

        /* renamed from: s */
        final AtomicReference<AbstractC17789b> f58031s = new AtomicReference<>();
        final AtomicReference<AbstractC17789b> other = new AtomicReference<>();

        WithLatestFromObserver(AbstractC17742ag<? super R> agVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
            this.actual = agVar;
            this.combiner = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f58031s, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    this.actual.onNext(C17871a.m16931a(this.combiner.apply(t, u), "The combiner returned a null value"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    dispose();
                    this.actual.onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.other);
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f58031s);
            DisposableHelper.dispose(this.other);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f58031s.get());
        }

        public boolean setOther(AbstractC17789b bVar) {
            return DisposableHelper.setOnce(this.other, bVar);
        }

        public void otherError(Throwable th) {
            DisposableHelper.dispose(this.f58031s);
            this.actual.onError(th);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableWithLatestFrom$a */
    /* loaded from: classes.dex */
    final class C18235a implements AbstractC17742ag<U> {

        /* renamed from: b */
        private final WithLatestFromObserver<T, U, R> f58033b;

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        C18235a(WithLatestFromObserver<T, U, R> withLatestFromObserver) {
            this.f58033b = withLatestFromObserver;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58033b.setOther(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(U u) {
            this.f58033b.lazySet(u);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58033b.otherError(th);
        }
    }
}
