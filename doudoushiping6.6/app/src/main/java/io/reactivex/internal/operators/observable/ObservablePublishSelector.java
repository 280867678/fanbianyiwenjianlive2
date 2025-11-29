package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservablePublishSelector<T, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> f57883b;

    public ObservablePublishSelector(AbstractC17740ae<T> aeVar, AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar) {
        super(aeVar);
        this.f57883b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        PublishSubject a = PublishSubject.m15629a();
        try {
            AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f57883b.apply(a), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(agVar);
            aeVar.subscribe(targetObserver);
            this.f58049a.subscribe(new C18213a(a, targetObserver));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublishSelector$a */
    /* loaded from: classes.dex */
    static final class C18213a<T, R> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final PublishSubject<T> f57885a;

        /* renamed from: b */
        final AtomicReference<AbstractC17789b> f57886b;

        C18213a(PublishSubject<T> publishSubject, AtomicReference<AbstractC17789b> atomicReference) {
            this.f57885a = publishSubject;
            this.f57886b = atomicReference;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f57886b, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f57885a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57885a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57885a.onComplete();
        }
    }

    /* loaded from: classes.dex */
    static final class TargetObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<R>, AbstractC17789b {
        private static final long serialVersionUID = 854110278590336484L;
        final AbstractC17742ag<? super R> actual;

        /* renamed from: d */
        AbstractC17789b f57884d;

        TargetObserver(AbstractC17742ag<? super R> agVar) {
            this.actual = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57884d, bVar)) {
                this.f57884d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(R r) {
            this.actual.onNext(r);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this);
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            DisposableHelper.dispose(this);
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57884d.dispose();
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57884d.isDisposed();
        }
    }
}
