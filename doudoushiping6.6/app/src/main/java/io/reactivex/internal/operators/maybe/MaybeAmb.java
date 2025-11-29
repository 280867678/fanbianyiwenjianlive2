package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class MaybeAmb<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    private final AbstractC18587w<? extends T>[] f57472a;

    /* renamed from: b */
    private final Iterable<? extends AbstractC18587w<? extends T>> f57473b;

    public MaybeAmb(AbstractC18587w<? extends T>[] wVarArr, Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        this.f57472a = wVarArr;
        this.f57473b = iterable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        int i;
        AbstractC18587w<? extends T>[] wVarArr = this.f57472a;
        if (wVarArr == null) {
            wVarArr = new AbstractC18587w[8];
            try {
                i = 0;
                for (AbstractC18587w<? extends T> wVar : this.f57473b) {
                    if (wVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), tVar);
                        return;
                    }
                    if (i == wVarArr.length) {
                        AbstractC18587w<? extends T>[] wVarArr2 = new AbstractC18587w[(i >> 2) + i];
                        System.arraycopy(wVarArr, 0, wVarArr2, 0, i);
                        wVarArr = wVarArr2;
                    }
                    i++;
                    wVarArr[i] = wVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, tVar);
                return;
            }
        } else {
            i = wVarArr.length;
        }
        AmbMaybeObserver ambMaybeObserver = new AmbMaybeObserver(tVar);
        tVar.onSubscribe(ambMaybeObserver);
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC18587w<? extends T> wVar2 = wVarArr[i2];
            if (ambMaybeObserver.isDisposed()) {
                return;
            }
            if (wVar2 == null) {
                ambMaybeObserver.onError(new NullPointerException("One of the MaybeSources is null"));
                return;
            } else {
                wVar2.mo15538a(ambMaybeObserver);
            }
        }
        if (i == 0) {
            tVar.onComplete();
        }
    }

    /* loaded from: classes.dex */
    static final class AmbMaybeObserver<T> extends AtomicBoolean implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = -7044685185359438206L;
        final AbstractC18584t<? super T> actual;
        final C17788a set = new C17788a();

        AmbMaybeObserver(AbstractC18584t<? super T> tVar) {
            this.actual = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.set.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            this.set.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            if (compareAndSet(false, true)) {
                this.set.dispose();
                this.actual.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.set.dispose();
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.set.dispose();
                this.actual.onComplete();
            }
        }
    }
}
