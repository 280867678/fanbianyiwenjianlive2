package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableAmb<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T>[] f57736a;

    /* renamed from: b */
    final Iterable<? extends AbstractC17740ae<? extends T>> f57737b;

    public ObservableAmb(AbstractC17740ae<? extends T>[] aeVarArr, Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        this.f57736a = aeVarArr;
        this.f57737b = iterable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        int i;
        AbstractC17740ae<? extends T>[] aeVarArr = this.f57736a;
        if (aeVarArr == null) {
            aeVarArr = new AbstractC18590z[8];
            try {
                i = 0;
                for (AbstractC17740ae<? extends T> aeVar : this.f57737b) {
                    if (aeVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), agVar);
                        return;
                    }
                    if (i == aeVarArr.length) {
                        AbstractC17740ae<? extends T>[] aeVarArr2 = new AbstractC17740ae[(i >> 2) + i];
                        System.arraycopy(aeVarArr, 0, aeVarArr2, 0, i);
                        aeVarArr = aeVarArr2;
                    }
                    i++;
                    aeVarArr[i] = aeVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, agVar);
                return;
            }
        } else {
            i = aeVarArr.length;
        }
        if (i == 0) {
            EmptyDisposable.complete(agVar);
        } else if (i == 1) {
            aeVarArr[0].subscribe(agVar);
        } else {
            new C18190a(agVar, i).m16783a(aeVarArr);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableAmb$a */
    /* loaded from: classes.dex */
    static final class C18190a<T> implements AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f57738a;

        /* renamed from: b */
        final AmbInnerObserver<T>[] f57739b;

        /* renamed from: c */
        final AtomicInteger f57740c = new AtomicInteger();

        C18190a(AbstractC17742ag<? super T> agVar, int i) {
            this.f57738a = agVar;
            this.f57739b = new AmbInnerObserver[i];
        }

        /* renamed from: a */
        public void m16783a(AbstractC17740ae<? extends T>[] aeVarArr) {
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f57739b;
            int length = ambInnerObserverArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerObserverArr[i] = new AmbInnerObserver<>(this, i2, this.f57738a);
                i = i2;
            }
            this.f57740c.lazySet(0);
            this.f57738a.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.f57740c.get() == 0; i3++) {
                aeVarArr[i3].subscribe(ambInnerObserverArr[i3]);
            }
        }

        /* renamed from: a */
        public boolean m16784a(int i) {
            int i2 = this.f57740c.get();
            int i3 = 0;
            if (i2 != 0) {
                return i2 == i;
            }
            if (!this.f57740c.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f57739b;
            int length = ambInnerObserverArr.length;
            while (i3 < length) {
                int i4 = i3 + 1;
                if (i4 != i) {
                    ambInnerObserverArr[i3].dispose();
                }
                i3 = i4;
            }
            return true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.f57740c.get() != -1) {
                this.f57740c.lazySet(-1);
                for (AmbInnerObserver<T> ambInnerObserver : this.f57739b) {
                    ambInnerObserver.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57740c.get() == -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AmbInnerObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T> {
        private static final long serialVersionUID = -1185974347409665484L;
        final AbstractC17742ag<? super T> actual;
        final int index;
        final C18190a<T> parent;
        boolean won;

        AmbInnerObserver(C18190a<T> aVar, int i, AbstractC17742ag<? super T> agVar) {
            this.parent = aVar;
            this.index = i;
            this.actual = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.won) {
                this.actual.onNext(t);
            } else if (this.parent.m16784a(this.index)) {
                this.won = true;
                this.actual.onNext(t);
            } else {
                get().dispose();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.won) {
                this.actual.onError(th);
            } else if (this.parent.m16784a(this.index)) {
                this.won = true;
                this.actual.onError(th);
            } else {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.won) {
                this.actual.onComplete();
            } else if (this.parent.m16784a(this.index)) {
                this.won = true;
                this.actual.onComplete();
            }
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
}
