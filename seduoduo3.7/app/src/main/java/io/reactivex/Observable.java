package io.reactivex;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ScalarCallable;
import io.reactivex.internal.observers.BlockingFirstObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.FlowableFromObservable;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.observable.ObservableEmpty;
import io.reactivex.internal.operators.observable.ObservableError;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFromUnsafeSource;
import io.reactivex.internal.operators.observable.ObservableIgnoreElementsCompletable;
import io.reactivex.internal.operators.observable.ObservableJust;
import io.reactivex.internal.operators.observable.ObservableMap;
import io.reactivex.internal.operators.observable.ObservableMaterialize;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSingleMaybe;
import io.reactivex.internal.operators.observable.ObservableSingleSingle;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchIfEmpty;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class Observable<T> implements ObservableSource<T> {

    /* renamed from: io.reactivex.Observable$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C51551 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35521a = new int[BackpressureStrategy.values().length];

        static {
            try {
                f35521a[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35521a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35521a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35521a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Observable<T> m5692a(Callable<? extends Throwable> callable) {
        ObjectHelper.m5573a(callable, "errorSupplier is null");
        return RxJavaPlugins.m4598a(new ObservableError(callable));
    }

    /* renamed from: b */
    public static int m5691b() {
        return Flowable.m5733e();
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: c */
    public static <T> Observable<T> m5682c(T t) {
        ObjectHelper.m5573a((Object) t, "item is null");
        return RxJavaPlugins.m4598a((Observable) new ObservableJust(t));
    }

    @CheckReturnValue
    /* renamed from: d */
    public static <T> Observable<T> m5681d() {
        return RxJavaPlugins.m4598a(ObservableEmpty.f38290a);
    }

    /* renamed from: b */
    public abstract void mo120b(Observer<? super T> observer);

    @CheckReturnValue
    /* renamed from: e */
    public final Completable m5680e() {
        return RxJavaPlugins.m4604a(new ObservableIgnoreElementsCompletable(this));
    }

    @CheckReturnValue
    /* renamed from: f */
    public final Observable<Notification<T>> m5679f() {
        return RxJavaPlugins.m4598a(new ObservableMaterialize(this));
    }

    @CheckReturnValue
    /* renamed from: g */
    public final ConnectableObservable<T> m5678g() {
        return ObservableReplay.m4981c((ObservableSource) this);
    }

    @CheckReturnValue
    /* renamed from: h */
    public final Maybe<T> m5677h() {
        return RxJavaPlugins.m4600a(new ObservableSingleMaybe(this));
    }

    @CheckReturnValue
    /* renamed from: i */
    public final Single<T> m5676i() {
        return RxJavaPlugins.m4595a(new ObservableSingleSingle(this, null));
    }

    /* renamed from: j */
    public final Disposable m5675j() {
        return m5699a(Functions.m5598a(), Functions.f35577f, Functions.f35574c, Functions.m5598a());
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public static <T> Observable<T> m5685b(Throwable th) {
        ObjectHelper.m5573a(th, "exception is null");
        return m5692a(Functions.m5596a(th));
    }

    @CheckReturnValue
    /* renamed from: a */
    public static Observable<Integer> m5712a(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        } else if (i2 == 0) {
            return m5681d();
        } else {
            if (i2 == 1) {
                return m5682c(Integer.valueOf(i));
            }
            if (i + (i2 - 1) <= 2147483647L) {
                return RxJavaPlugins.m4598a(new ObservableRange(i, i2));
            }
            throw new IllegalArgumentException("Integer overflow");
        }
    }

    @CheckReturnValue
    /* renamed from: c */
    public final Observable<T> m5683c(Function<? super Observable<Throwable>, ? extends ObservableSource<?>> function) {
        ObjectHelper.m5573a(function, "handler is null");
        return RxJavaPlugins.m4598a(new ObservableRetryWhen(this, function));
    }

    @CheckReturnValue
    /* renamed from: b */
    public static Observable<Long> m5690b(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m5573a(timeUnit, "unit is null");
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4598a(new ObservableTimer(Math.max(j, 0L), timeUnit, scheduler));
    }

    @CheckReturnValue
    /* renamed from: c */
    public final Observable<T> m5684c(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4598a(new ObservableUnsubscribeOn(this, scheduler));
    }

    @CheckReturnValue
    /* renamed from: b */
    public static <T> Observable<T> m5689b(ObservableSource<T> observableSource) {
        ObjectHelper.m5573a(observableSource, "source is null");
        if (observableSource instanceof Observable) {
            return RxJavaPlugins.m4598a((Observable) observableSource);
        }
        return RxJavaPlugins.m4598a(new ObservableFromUnsafeSource(observableSource));
    }

    @CheckReturnValue
    /* renamed from: a */
    public static Observable<Long> m5710a(long j, TimeUnit timeUnit) {
        return m5690b(j, timeUnit, Schedulers.m4530a());
    }

    @CheckReturnValue
    /* renamed from: a */
    public static <T1, T2, R> Observable<R> m5706a(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.m5573a(observableSource, "source1 is null");
        ObjectHelper.m5573a(observableSource2, "source2 is null");
        return m5694a(Functions.m5597a((BiFunction) biFunction), false, m5691b(), observableSource, observableSource2);
    }

    @CheckReturnValue
    /* renamed from: b */
    public final Observable<T> m5686b(T t) {
        ObjectHelper.m5573a((Object) t, "defaultItem is null");
        return m5707a(m5682c(t));
    }

    @CheckReturnValue
    /* renamed from: a */
    public static <T, R> Observable<R> m5694a(Function<? super Object[], ? extends R> function, boolean z, int i, ObservableSource<? extends T>... observableSourceArr) {
        if (observableSourceArr.length == 0) {
            return m5681d();
        }
        ObjectHelper.m5573a(function, "zipper is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return RxJavaPlugins.m4598a(new ObservableZip(observableSourceArr, null, function, i, z));
    }

    @CheckReturnValue
    /* renamed from: b */
    public final <R> Observable<R> m5687b(Function<? super T, ? extends R> function) {
        ObjectHelper.m5573a(function, "mapper is null");
        return RxJavaPlugins.m4598a(new ObservableMap(this, function));
    }

    @CheckReturnValue
    /* renamed from: b */
    public final Observable<T> m5688b(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4598a(new ObservableSubscribeOn(this, scheduler));
    }

    @CheckReturnValue
    /* renamed from: a */
    public static <T, R> Observable<R> m5693a(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, boolean z, int i) {
        ObjectHelper.m5573a(function, "zipper is null");
        ObjectHelper.m5573a(iterable, "sources is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return RxJavaPlugins.m4598a(new ObservableZip(null, iterable, function, i, z));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final T m5714a() {
        BlockingFirstObserver blockingFirstObserver = new BlockingFirstObserver();
        mo4970a(blockingFirstObserver);
        T b = blockingFirstObserver.m5568b();
        if (b != null) {
            return b;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <R> Observable<R> m5704a(ObservableTransformer<? super T, ? extends R> observableTransformer) {
        ObjectHelper.m5573a(observableTransformer, "composer is null");
        return m5689b((ObservableSource) observableTransformer.mo5672a(this));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <R> Observable<R> m5698a(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return m5697a((Function) function, false);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <R> Observable<R> m5697a(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z) {
        return m5696a(function, z, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <R> Observable<R> m5696a(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z, int i) {
        return m5695a(function, z, i, m5691b());
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <R> Observable<R> m5695a(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z, int i, int i2) {
        ObjectHelper.m5573a(function, "mapper is null");
        ObjectHelper.m5576a(i, "maxConcurrency");
        ObjectHelper.m5576a(i2, "bufferSize");
        if (!(this instanceof ScalarCallable)) {
            return RxJavaPlugins.m4598a(new ObservableFlatMap(this, function, z, i, i2));
        }
        Object call = ((ScalarCallable) this).call();
        if (call == null) {
            return m5681d();
        }
        return ObservableScalarXMap.m4944a(call, function);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Observable<T> m5703a(Scheduler scheduler) {
        return m5702a(scheduler, false, m5691b());
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Observable<T> m5702a(Scheduler scheduler, boolean z, int i) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return RxJavaPlugins.m4598a(new ObservableObserveOn(this, scheduler, z, i));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableObservable<T> m5713a(int i) {
        ObjectHelper.m5576a(i, "bufferSize");
        return ObservableReplay.m4986a(this, i);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableObservable<T> m5711a(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m5576a(i, "bufferSize");
        ObjectHelper.m5573a(timeUnit, "unit is null");
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return ObservableReplay.m4984a(this, j, timeUnit, scheduler, i);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableObservable<T> m5709a(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m5573a(timeUnit, "unit is null");
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return ObservableReplay.m4985a(this, j, timeUnit, scheduler);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Disposable m5701a(Consumer<? super T> consumer) {
        return m5699a(consumer, Functions.f35577f, Functions.f35574c, Functions.m5598a());
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Disposable m5700a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return m5699a(consumer, consumer2, Functions.f35574c, Functions.m5598a());
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Disposable m5699a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Disposable> consumer3) {
        ObjectHelper.m5573a(consumer, "onNext is null");
        ObjectHelper.m5573a(consumer2, "onError is null");
        ObjectHelper.m5573a(action, "onComplete is null");
        ObjectHelper.m5573a(consumer3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(consumer, consumer2, action, consumer3);
        mo4970a(lambdaObserver);
        return lambdaObserver;
    }

    @Override // io.reactivex.ObservableSource
    /* renamed from: a */
    public final void mo4970a(Observer<? super T> observer) {
        ObjectHelper.m5573a(observer, "observer is null");
        try {
            Observer<? super T> a = RxJavaPlugins.m4597a(this, observer);
            ObjectHelper.m5573a(a, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo120b((Observer) a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Observable<T> m5707a(ObservableSource<? extends T> observableSource) {
        ObjectHelper.m5573a(observableSource, "other is null");
        return RxJavaPlugins.m4598a(new ObservableSwitchIfEmpty(this, observableSource));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Flowable<T> m5708a(BackpressureStrategy backpressureStrategy) {
        FlowableFromObservable flowableFromObservable = new FlowableFromObservable(this);
        int i = C51551.f35521a[backpressureStrategy.ordinal()];
        if (i == 1) {
            return flowableFromObservable.m5730h();
        }
        if (i == 2) {
            return flowableFromObservable.m5729i();
        }
        if (i == 3) {
            return flowableFromObservable;
        }
        if (i != 4) {
            return flowableFromObservable.m5731g();
        }
        return RxJavaPlugins.m4602a(new FlowableOnBackpressureError(flowableFromObservable));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final <U, R> Observable<R> m5705a(ObservableSource<? extends U> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.m5573a(observableSource, "other is null");
        return m5706a(this, observableSource, biFunction);
    }
}
