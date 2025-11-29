package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.maybe.C18135aa;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeZipArray<T, R> extends AbstractC18571q<R> {

    /* renamed from: a */
    final AbstractC18587w<? extends T>[] f57567a;

    /* renamed from: b */
    final AbstractC17774h<? super Object[], ? extends R> f57568b;

    public MaybeZipArray(AbstractC18587w<? extends T>[] wVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        this.f57567a = wVarArr;
        this.f57568b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        AbstractC18587w<? extends T>[] wVarArr = this.f57567a;
        int length = wVarArr.length;
        if (length == 1) {
            wVarArr[0].mo15538a(new C18135aa.C18136a(tVar, new C18133a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(tVar, length, this.f57568b);
        tVar.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            AbstractC18587w<? extends T> wVar = wVarArr[i];
            if (wVar == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            } else {
                wVar.mo15538a(zipCoordinator.observers[i]);
            }
        }
    }

    /* loaded from: classes.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = -5556924161382950569L;
        final AbstractC18584t<? super R> actual;
        final ZipMaybeObserver<T>[] observers;
        final Object[] values;
        final AbstractC17774h<? super Object[], ? extends R> zipper;

        /* JADX INFO: Access modifiers changed from: package-private */
        public ZipCoordinator(AbstractC18584t<? super R> tVar, int i, AbstractC17774h<? super Object[], ? extends R> hVar) {
            super(i);
            this.actual = tVar;
            this.zipper = hVar;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2] = new ZipMaybeObserver<>(this, i2);
            }
            this.observers = zipMaybeObserverArr;
            this.values = new Object[i];
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() <= 0;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.observers) {
                    zipMaybeObserver.dispose();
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
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.observers;
            int length = zipMaybeObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i < length) {
                    zipMaybeObserverArr[i].dispose();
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

        void innerComplete(int i) {
            if (getAndSet(0) > 0) {
                disposeExcept(i);
                this.actual.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ZipMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.index = i;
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
            this.parent.innerSuccess(t, this.index);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.parent.innerError(th, this.index);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeZipArray$a */
    /* loaded from: classes.dex */
    final class C18133a implements AbstractC17774h<T, R> {
        C18133a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(MaybeZipArray.this.f57568b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
