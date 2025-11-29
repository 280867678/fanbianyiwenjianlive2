package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class ObservableUsing<T, D> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Callable<? extends D> f58011a;

    /* renamed from: b */
    final AbstractC17774h<? super D, ? extends AbstractC17740ae<? extends T>> f58012b;

    /* renamed from: c */
    final AbstractC17773g<? super D> f58013c;

    /* renamed from: d */
    final boolean f58014d;

    public ObservableUsing(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC17740ae<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        this.f58011a = callable;
        this.f58012b = hVar;
        this.f58013c = gVar;
        this.f58014d = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        try {
            D call = this.f58011a.call();
            try {
                ((AbstractC17740ae) C17871a.m16931a(this.f58012b.apply(call), "The sourceSupplier returned a null ObservableSource")).subscribe(new UsingObserver(agVar, call, this.f58013c, this.f58014d));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                try {
                    this.f58013c.accept(call);
                    EmptyDisposable.error(th, agVar);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    EmptyDisposable.error(new CompositeException(th, th2), agVar);
                }
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            EmptyDisposable.error(th3, agVar);
        }
    }

    /* loaded from: classes.dex */
    static final class UsingObserver<T, D> extends AtomicBoolean implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 5904473792286235046L;
        final AbstractC17742ag<? super T> actual;
        final AbstractC17773g<? super D> disposer;
        final boolean eager;
        final D resource;

        /* renamed from: s */
        AbstractC17789b f58015s;

        UsingObserver(AbstractC17742ag<? super T> agVar, D d, AbstractC17773g<? super D> gVar, boolean z) {
            this.actual = agVar;
            this.resource = d;
            this.disposer = gVar;
            this.eager = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58015s, bVar)) {
                this.f58015s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept((D) this.resource);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                this.f58015s.dispose();
                this.actual.onError(th);
                return;
            }
            this.actual.onError(th);
            this.f58015s.dispose();
            disposeAfter();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept((D) this.resource);
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.actual.onError(th);
                        return;
                    }
                }
                this.f58015s.dispose();
                this.actual.onComplete();
                return;
            }
            this.actual.onComplete();
            this.f58015s.dispose();
            disposeAfter();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            disposeAfter();
            this.f58015s.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }

        void disposeAfter() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept((D) this.resource);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
