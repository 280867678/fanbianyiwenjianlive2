package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.single.C18463s;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleZipArray<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T>[] f58697a;

    /* renamed from: b */
    final AbstractC17774h<? super Object[], ? extends R> f58698b;

    public SingleZipArray(AbstractC17761ao<? extends T>[] aoVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        this.f58697a = aoVarArr;
        this.f58698b = hVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        AbstractC17761ao<? extends T>[] aoVarArr = this.f58697a;
        int length = aoVarArr.length;
        if (length == 1) {
            aoVarArr[0].mo17163a(new C18463s.C18464a(alVar, new C18430a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(alVar, length, this.f58698b);
        alVar.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            AbstractC17761ao<? extends T> aoVar = aoVarArr[i];
            if (aoVar == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            } else {
                aoVar.mo17163a(zipCoordinator.observers[i]);
            }
        }
    }

    /* loaded from: classes.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = -5556924161382950569L;
        final AbstractC17751al<? super R> actual;
        final ZipSingleObserver<T>[] observers;
        final Object[] values;
        final AbstractC17774h<? super Object[], ? extends R> zipper;

        /* JADX INFO: Access modifiers changed from: package-private */
        public ZipCoordinator(AbstractC17751al<? super R> alVar, int i, AbstractC17774h<? super Object[], ? extends R> hVar) {
            super(i);
            this.actual = alVar;
            this.zipper = hVar;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2] = new ZipSingleObserver<>(this, i2);
            }
            this.observers = zipSingleObserverArr;
            this.values = new Object[i];
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() <= 0;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> zipSingleObserver : this.observers) {
                    zipSingleObserver.dispose();
                }
            }
        }

        void innerSuccess(T t, int i) {
            this.values[i] = t;
            if (decrementAndGet() == 0) {
                try {
                    this.actual.onSuccess(C17871a.m16931a(this.zipper.apply(this.values), "The zipper returned a null value"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.actual.onError(th);
                }
            }
        }

        void disposeExcept(int i) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.observers;
            int length = zipSingleObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i < length) {
                    zipSingleObserverArr[i].dispose();
                } else {
                    return;
                }
            }
        }

        void innerError(Throwable th, int i) {
            if (getAndSet(0) > 0) {
                disposeExcept(i);
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ZipSingleObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.parent.innerSuccess(t, this.index);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.parent.innerError(th, this.index);
        }
    }

    /* renamed from: io.reactivex.internal.operators.single.SingleZipArray$a */
    /* loaded from: classes.dex */
    final class C18430a implements AbstractC17774h<T, R> {
        C18430a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(SingleZipArray.this.f58698b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
