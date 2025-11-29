package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class ObservableWithLatestFromMany<T, R> extends AbstractObservableWithUpstream<T, R> {
    @Nullable

    /* renamed from: b */
    public final ObservableSource<?>[] f39145b;
    @Nullable

    /* renamed from: c */
    public final Iterable<? extends ObservableSource<?>> f39146c;
    @NonNull

    /* renamed from: d */
    public final Function<? super Object[], R> f39147d;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = ObservableWithLatestFromMany.this.f39147d.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The combiner returned a null value");
            return apply;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WithLatestInnerObserver extends AtomicReference<Disposable> implements Observer<Object> {

        /* renamed from: a */
        public final WithLatestFromObserver<?, ?> f39155a;

        /* renamed from: b */
        public final int f39156b;

        /* renamed from: c */
        public boolean f39157c;

        public WithLatestInnerObserver(WithLatestFromObserver<?, ?> withLatestFromObserver, int i) {
            this.f39155a = withLatestFromObserver;
            this.f39156b = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f39155a.m4888a(this.f39156b, this.f39157c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            if (!this.f39157c) {
                this.f39157c = true;
            }
            this.f39155a.m4890a(this.f39156b, obj);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39155a.m4889a(this.f39156b, th);
        }

        /* renamed from: a */
        public void m4886a() {
            DisposableHelper.m5617a(this);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        int i;
        ObservableSource<?>[] observableSourceArr = this.f39145b;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            try {
                i = 0;
                for (ObservableSource<?> observableSource : this.f39146c) {
                    if (i == observableSourceArr.length) {
                        observableSourceArr = (ObservableSource[]) Arrays.copyOf(observableSourceArr, (i >> 1) + i);
                    }
                    i++;
                    observableSourceArr[i] = observableSource;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5606a(th, observer);
                return;
            }
        } else {
            i = observableSourceArr.length;
        }
        if (i == 0) {
            new ObservableMap(this.f37911a, new SingletonArrayFunc()).mo120b((Observer) observer);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(observer, this.f39147d, i);
        observer.mo119a((Disposable) withLatestFromObserver);
        withLatestFromObserver.m4887a(observableSourceArr, i);
        this.f37911a.mo4970a(withLatestFromObserver);
    }

    /* loaded from: classes2.dex */
    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f39148a;

        /* renamed from: b */
        public final Function<? super Object[], R> f39149b;

        /* renamed from: c */
        public final WithLatestInnerObserver[] f39150c;

        /* renamed from: d */
        public final AtomicReferenceArray<Object> f39151d;

        /* renamed from: e */
        public final AtomicReference<Disposable> f39152e;

        /* renamed from: f */
        public final AtomicThrowable f39153f;

        /* renamed from: g */
        public volatile boolean f39154g;

        public WithLatestFromObserver(Observer<? super R> observer, Function<? super Object[], R> function, int i) {
            this.f39148a = observer;
            this.f39149b = function;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerObserverArr[i2] = new WithLatestInnerObserver(this, i2);
            }
            this.f39150c = withLatestInnerObserverArr;
            this.f39151d = new AtomicReferenceArray<>(i);
            this.f39152e = new AtomicReference<>();
            this.f39153f = new AtomicThrowable();
        }

        /* renamed from: a */
        public void m4887a(ObservableSource<?>[] observableSourceArr, int i) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.f39150c;
            AtomicReference<Disposable> atomicReference = this.f39152e;
            for (int i2 = 0; i2 < i && !DisposableHelper.m5619a(atomicReference.get()) && !this.f39154g; i2++) {
                observableSourceArr[i2].mo4970a(withLatestInnerObserverArr[i2]);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f39154g) {
                this.f39154g = true;
                m4891a(-1);
                HalfSerializer.m4670a(this.f39148a, this, this.f39153f);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f39152e.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f39152e, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f39154g) {
                AtomicReferenceArray<Object> atomicReferenceArray = this.f39151d;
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
                    R apply = this.f39149b.apply(objArr);
                    ObjectHelper.m5573a(apply, "combiner returned a null value");
                    HalfSerializer.m4672a(this.f39148a, apply, this, this.f39153f);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39154g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39154g = true;
            m4891a(-1);
            HalfSerializer.m4671a((Observer<?>) this.f39148a, th, (AtomicInteger) this, this.f39153f);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f39152e);
            for (WithLatestInnerObserver withLatestInnerObserver : this.f39150c) {
                withLatestInnerObserver.m4886a();
            }
        }

        /* renamed from: a */
        public void m4890a(int i, Object obj) {
            this.f39151d.set(i, obj);
        }

        /* renamed from: a */
        public void m4889a(int i, Throwable th) {
            this.f39154g = true;
            DisposableHelper.m5617a(this.f39152e);
            m4891a(i);
            HalfSerializer.m4671a((Observer<?>) this.f39148a, th, (AtomicInteger) this, this.f39153f);
        }

        /* renamed from: a */
        public void m4888a(int i, boolean z) {
            if (!z) {
                this.f39154g = true;
                m4891a(i);
                HalfSerializer.m4670a(this.f39148a, this, this.f39153f);
            }
        }

        /* renamed from: a */
        public void m4891a(int i) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.f39150c;
            for (int i2 = 0; i2 < withLatestInnerObserverArr.length; i2++) {
                if (i2 != i) {
                    withLatestInnerObserverArr[i2].m4886a();
                }
            }
        }
    }
}
