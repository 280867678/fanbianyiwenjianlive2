package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class SingleAmb<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    private final AbstractC17761ao<? extends T>[] f58618a;

    /* renamed from: b */
    private final Iterable<? extends AbstractC17761ao<? extends T>> f58619b;

    public SingleAmb(AbstractC17761ao<? extends T>[] aoVarArr, Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        this.f58618a = aoVarArr;
        this.f58619b = iterable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        int i;
        AbstractC17761ao<? extends T>[] aoVarArr = this.f58618a;
        if (aoVarArr == null) {
            aoVarArr = new AbstractC17761ao[8];
            try {
                i = 0;
                for (AbstractC17761ao<? extends T> aoVar : this.f58619b) {
                    if (aoVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), alVar);
                        return;
                    }
                    if (i == aoVarArr.length) {
                        AbstractC17761ao<? extends T>[] aoVarArr2 = new AbstractC17761ao[(i >> 2) + i];
                        System.arraycopy(aoVarArr, 0, aoVarArr2, 0, i);
                        aoVarArr = aoVarArr2;
                    }
                    i++;
                    aoVarArr[i] = aoVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, alVar);
                return;
            }
        } else {
            i = aoVarArr.length;
        }
        C17788a aVar = new C17788a();
        AmbSingleObserver ambSingleObserver = new AmbSingleObserver(alVar, aVar);
        alVar.onSubscribe(aVar);
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC17761ao<? extends T> aoVar2 = aoVarArr[i2];
            if (ambSingleObserver.get()) {
                return;
            }
            if (aoVar2 == null) {
                aVar.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (ambSingleObserver.compareAndSet(false, true)) {
                    alVar.onError(nullPointerException);
                    return;
                } else {
                    C17793a.m17090a(nullPointerException);
                    return;
                }
            } else {
                aoVar2.mo17163a(ambSingleObserver);
            }
        }
    }

    /* loaded from: classes.dex */
    static final class AmbSingleObserver<T> extends AtomicBoolean implements AbstractC17751al<T> {
        private static final long serialVersionUID = -1944085461036028108L;

        /* renamed from: s */
        final AbstractC17751al<? super T> f58620s;
        final C17788a set;

        AmbSingleObserver(AbstractC17751al<? super T> alVar, C17788a aVar) {
            this.f58620s = alVar;
            this.set = aVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.set.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            if (compareAndSet(false, true)) {
                this.set.dispose();
                this.f58620s.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.set.dispose();
                this.f58620s.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }
    }
}
