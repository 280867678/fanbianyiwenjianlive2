package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeEqualSingle<T> extends AbstractC17748ai<Boolean> {

    /* renamed from: a */
    final AbstractC18587w<? extends T> f57501a;

    /* renamed from: b */
    final AbstractC18587w<? extends T> f57502b;

    /* renamed from: c */
    final AbstractC17770d<? super T, ? super T> f57503c;

    public MaybeEqualSingle(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC17770d<? super T, ? super T> dVar) {
        this.f57501a = wVar;
        this.f57502b = wVar2;
        this.f57503c = dVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(alVar, this.f57503c);
        alVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f57501a, this.f57502b);
    }

    /* loaded from: classes.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements AbstractC17789b {
        final AbstractC17751al<? super Boolean> actual;
        final AbstractC17770d<? super T, ? super T> isEqual;
        final EqualObserver<T> observer1 = new EqualObserver<>(this);
        final EqualObserver<T> observer2 = new EqualObserver<>(this);

        EqualCoordinator(AbstractC17751al<? super Boolean> alVar, AbstractC17770d<? super T, ? super T> dVar) {
            super(2);
            this.actual = alVar;
            this.isEqual = dVar;
        }

        void subscribe(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2) {
            wVar.mo15538a(this.observer1);
            wVar2.mo15538a(this.observer2);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.observer1.dispose();
            this.observer2.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.observer1.get());
        }

        void done() {
            if (decrementAndGet() == 0) {
                Object obj = this.observer1.value;
                Object obj2 = this.observer2.value;
                if (obj == null || obj2 == null) {
                    this.actual.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.actual.onSuccess(Boolean.valueOf(this.isEqual.mo16929a(obj, obj2)));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.actual.onError(th);
                }
            }
        }

        void error(EqualObserver<T> equalObserver, Throwable th) {
            if (getAndSet(0) > 0) {
                EqualObserver<T> equalObserver2 = this.observer1;
                if (equalObserver == equalObserver2) {
                    this.observer2.dispose();
                } else {
                    equalObserver2.dispose();
                }
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class EqualObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<T> {
        private static final long serialVersionUID = -3031974433025990931L;
        final EqualCoordinator<T> parent;
        Object value;

        EqualObserver(EqualCoordinator<T> equalCoordinator) {
            this.parent = equalCoordinator;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.value = t;
            this.parent.done();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.parent.error(this, th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.parent.done();
        }
    }
}
