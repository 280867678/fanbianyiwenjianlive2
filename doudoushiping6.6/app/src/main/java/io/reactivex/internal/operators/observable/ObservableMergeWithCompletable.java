package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableMergeWithCompletable<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17814g f57866b;

    public ObservableMergeWithCompletable(AbstractC18590z<T> zVar, AbstractC17814g gVar) {
        super(zVar);
        this.f57866b = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(agVar);
        agVar.onSubscribe(mergeWithObserver);
        this.f58049a.subscribe(mergeWithObserver);
        this.f57866b.mo16999a(mergeWithObserver.otherObserver);
    }

    /* loaded from: classes.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -4592979584110982903L;
        final AbstractC17742ag<? super T> actual;
        volatile boolean mainDone;
        volatile boolean otherDone;
        final AtomicReference<AbstractC17789b> mainDisposable = new AtomicReference<>();
        final OtherObserver otherObserver = new OtherObserver(this);
        final AtomicThrowable error = new AtomicThrowable();

        MergeWithObserver(AbstractC17742ag<? super T> agVar) {
            this.actual = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.mainDisposable, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            C18526g.m16562a(this.actual, t, this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.mainDisposable);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                C18526g.m16560a(this.actual, this, this.error);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
        }

        void otherError(Throwable th) {
            DisposableHelper.dispose(this.mainDisposable);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        void otherComplete() {
            this.otherDone = true;
            if (this.mainDone) {
                C18526g.m16560a(this.actual, this, this.error);
            }
        }

        /* loaded from: classes.dex */
        static final class OtherObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<?> parent;

            OtherObserver(MergeWithObserver<?> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                this.parent.otherError(th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.otherComplete();
            }
        }
    }
}
