package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes3.dex */
public final class ObservableWithLatestFromMany<T, R> extends AbstractC18238a<T, R> {
    @AbstractC17759f

    /* renamed from: b */
    final AbstractC17740ae<?>[] f58034b;
    @AbstractC17759f

    /* renamed from: c */
    final Iterable<? extends AbstractC17740ae<?>> f58035c;
    @AbstractC17758e

    /* renamed from: d */
    final AbstractC17774h<? super Object[], R> f58036d;

    public ObservableWithLatestFromMany(@AbstractC17758e AbstractC17740ae<T> aeVar, @AbstractC17758e AbstractC17740ae<?>[] aeVarArr, @AbstractC17758e AbstractC17774h<? super Object[], R> hVar) {
        super(aeVar);
        this.f58034b = aeVarArr;
        this.f58035c = null;
        this.f58036d = hVar;
    }

    public ObservableWithLatestFromMany(@AbstractC17758e AbstractC17740ae<T> aeVar, @AbstractC17758e Iterable<? extends AbstractC17740ae<?>> iterable, @AbstractC17758e AbstractC17774h<? super Object[], R> hVar) {
        super(aeVar);
        this.f58034b = null;
        this.f58035c = iterable;
        this.f58036d = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        int i;
        AbstractC17740ae<?>[] aeVarArr = this.f58034b;
        if (aeVarArr == null) {
            aeVarArr = new AbstractC17740ae[8];
            try {
                i = 0;
                for (AbstractC17740ae<?> aeVar : this.f58035c) {
                    if (i == aeVarArr.length) {
                        aeVarArr = (AbstractC17740ae[]) Arrays.copyOf(aeVarArr, (i >> 1) + i);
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
            new C18277ax(this.f58049a, new C18236a()).mo409a((AbstractC17742ag) agVar);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(agVar, this.f58036d, i);
        agVar.onSubscribe(withLatestFromObserver);
        withLatestFromObserver.subscribe(aeVarArr, i);
        this.f58049a.subscribe(withLatestFromObserver);
    }

    /* loaded from: classes.dex */
    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 1577321883966341961L;
        final AbstractC17742ag<? super R> actual;
        final AbstractC17774h<? super Object[], R> combiner;

        /* renamed from: d */
        final AtomicReference<AbstractC17789b> f58037d;
        volatile boolean done;
        final AtomicThrowable error;
        final WithLatestInnerObserver[] observers;
        final AtomicReferenceArray<Object> values;

        WithLatestFromObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super Object[], R> hVar, int i) {
            this.actual = agVar;
            this.combiner = hVar;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerObserverArr[i2] = new WithLatestInnerObserver(this, i2);
            }
            this.observers = withLatestInnerObserverArr;
            this.values = new AtomicReferenceArray<>(i);
            this.f58037d = new AtomicReference<>();
            this.error = new AtomicThrowable();
        }

        void subscribe(AbstractC17740ae<?>[] aeVarArr, int i) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            AtomicReference<AbstractC17789b> atomicReference = this.f58037d;
            for (int i2 = 0; i2 < i && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i2++) {
                aeVarArr[i2].subscribe(withLatestInnerObserverArr[i2]);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f58037d, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.done) {
                AtomicReferenceArray<Object> atomicReferenceArray = this.values;
                int length = atomicReferenceArray.length();
                Object[] objArr = new Object[length + 1];
                int i = 0;
                objArr[0] = t;
                while (i < length) {
                    Object obj = atomicReferenceArray.get(i);
                    if (obj != null) {
                        i++;
                        objArr[i] = obj;
                    } else {
                        return;
                    }
                }
                try {
                    C18526g.m16562a(this.actual, C17871a.m16931a(this.combiner.apply(objArr), "combiner returned a null value"), this, this.error);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            cancelAllBut(-1);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                cancelAllBut(-1);
                C18526g.m16560a(this.actual, this, this.error);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f58037d.get());
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f58037d);
            for (WithLatestInnerObserver withLatestInnerObserver : this.observers) {
                withLatestInnerObserver.dispose();
            }
        }

        void innerNext(int i, Object obj) {
            this.values.set(i, obj);
        }

        void innerError(int i, Throwable th) {
            this.done = true;
            DisposableHelper.dispose(this.f58037d);
            cancelAllBut(i);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        void innerComplete(int i, boolean z) {
            if (!z) {
                this.done = true;
                cancelAllBut(i);
                C18526g.m16560a(this.actual, this, this.error);
            }
        }

        void cancelAllBut(int i) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            for (int i2 = 0; i2 < withLatestInnerObserverArr.length; i2++) {
                if (i2 != i) {
                    withLatestInnerObserverArr[i2].dispose();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class WithLatestInnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        boolean hasValue;
        final int index;
        final WithLatestFromObserver<?, ?> parent;

        WithLatestInnerObserver(WithLatestFromObserver<?, ?> withLatestFromObserver, int i) {
            this.parent = withLatestFromObserver;
            this.index = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.innerNext(this.index, obj);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.parent.innerComplete(this.index, this.hasValue);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableWithLatestFromMany$a */
    /* loaded from: classes.dex */
    final class C18236a implements AbstractC17774h<T, R> {
        C18236a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(ObservableWithLatestFromMany.this.f58036d.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }
}
