package io1.reactivex;

import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.functions.Function4;
import io1.reactivex.functions.Function5;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p487c.ScalarCallable;
import io1.reactivex.p484b0.p489e.p491b.FlowableFromObservable;
import io1.reactivex.p484b0.p489e.p493d.ObservableDelay;
import io1.reactivex.p484b0.p489e.p493d.ObservableDoOnLifecycle;
import io1.reactivex.p484b0.p489e.p493d.ObservableElementAtMaybe;
import io1.reactivex.p484b0.p489e.p493d.ObservableElementAtSingle;
import io1.reactivex.p484b0.p489e.p493d.ObservableEmpty;
import io1.reactivex.p484b0.p489e.p493d.ObservableError;
import io1.reactivex.p484b0.p489e.p493d.ObservableFilter;
import io1.reactivex.p484b0.p489e.p493d.ObservableFlatMapCompletableCompletable;
import io1.reactivex.p484b0.p489e.p493d.ObservableFromArray;
import io1.reactivex.p484b0.p489e.p493d.ObservableFromIterable;
import io1.reactivex.p484b0.p489e.p493d.ObservableFromUnsafeSource;
import io1.reactivex.p484b0.p489e.p493d.ObservableHide;
import io1.reactivex.p484b0.p489e.p493d.ObservableIgnoreElementsCompletable;
import io1.reactivex.p484b0.p489e.p493d.ObservableJust;
import io1.reactivex.p484b0.p489e.p493d.ObservableMap;
import io1.reactivex.p484b0.p489e.p493d.ObservableOnErrorNext;
import io1.reactivex.p484b0.p489e.p493d.ObservableOnErrorReturn;
import io1.reactivex.p484b0.p489e.p493d.ObservableSingleMaybe;
import io1.reactivex.p484b0.p489e.p493d.ObservableSingleSingle;
import io1.reactivex.p484b0.p489e.p493d.ObservableSkip;
import io1.reactivex.p484b0.p489e.p493d.ObservableTake;
import io1.reactivex.p498c0.ConnectableObservable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.m */
/* loaded from: classes2.dex */
public abstract class Observable<T> implements ObservableSource<T> {

    /* compiled from: Observable.java */
    /* renamed from: f.a.m$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C6210a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20832a = new int[BackpressureStrategy.values().length];

        static {
            try {
                f20832a[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20832a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20832a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20832a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static <T, R> Observable<R> m521a(Function<? super Object[], ? extends R> hVar, int i, ObservableSource<? extends T>... pVarArr) {
        return m500a(pVarArr, hVar, i);
    }

    /* renamed from: b */
    public static <T> Observable<T> m491b(ObservableSource<? extends ObservableSource<? extends T>> pVar) {
        return m513a(pVar, m469j());
    }

    /* renamed from: c */
    public static Observable<Long> m485c(long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableTimer(Math.max(j, 0L), timeUnit, sVar));
    }

    /* renamed from: d */
    public static Observable<Long> m480d(long j, TimeUnit timeUnit) {
        return m529a(j, j, timeUnit, Schedulers.m550a());
    }

    /* renamed from: e */
    public static Observable<Long> m477e(long j, TimeUnit timeUnit) {
        return m485c(j, timeUnit, Schedulers.m550a());
    }

    /* renamed from: j */
    public static int m469j() {
        return Flowable.m552e();
    }

    /* renamed from: k */
    public static <T> Observable<T> m468k() {
        return RxJavaPlugins.m595a(ObservableEmpty.f20622b);
    }

    /* renamed from: b */
    public abstract void mo100b(Observer<? super T> rVar);

    /* renamed from: f */
    public final ConnectableObservable<T> m475f() {
        return ObservablePublish.m121d(this);
    }

    /* renamed from: g */
    public final Observable<T> m472g(Function<? super Observable<Throwable>, ? extends ObservableSource<?>> hVar) {
        ObjectHelper.m694a(hVar, "handler is null");
        return RxJavaPlugins.m595a(new ObservableRetryWhen(this, hVar));
    }

    /* renamed from: h */
    public final Maybe<T> m471h() {
        return RxJavaPlugins.m596a(new ObservableSingleMaybe(this));
    }

    /* renamed from: i */
    public final Single<T> m470i() {
        return RxJavaPlugins.m592a(new ObservableSingleSingle(this, null));
    }

    /* renamed from: a */
    public static <T, R> Observable<R> m500a(ObservableSource<? extends T>[] pVarArr, Function<? super Object[], ? extends R> hVar, int i) {
        ObjectHelper.m694a(pVarArr, "sources is null");
        if (pVarArr.length == 0) {
            return m468k();
        }
        ObjectHelper.m694a(hVar, "combiner is null");
        ObjectHelper.m697a(i, "bufferSize");
        return RxJavaPlugins.m595a(new ObservableCombineLatest(pVarArr, null, hVar, i << 1, false));
    }

    /* renamed from: b */
    public static <T1, T2, R> Observable<R> m490b(ObservableSource<? extends T1> pVar, ObservableSource<? extends T2> pVar2, BiFunction<? super T1, ? super T2, ? extends R> bVar) {
        ObjectHelper.m694a(pVar, "source1 is null");
        ObjectHelper.m694a(pVar2, "source2 is null");
        return m517a(Functions.m712a((BiFunction) bVar), false, m469j(), pVar, pVar2);
    }

    /* renamed from: d */
    public final Observable<T> m482d() {
        return RxJavaPlugins.m595a(new ObservableHide(this));
    }

    /* renamed from: e */
    public final Completable m478e() {
        return RxJavaPlugins.m600a(new ObservableIgnoreElementsCompletable(this));
    }

    /* renamed from: f */
    public final Observable<T> m474f(Function<? super Observable<Object>, ? extends ObservableSource<?>> hVar) {
        ObjectHelper.m694a(hVar, "handler is null");
        return RxJavaPlugins.m595a(new ObservableRepeatWhen(this, hVar));
    }

    /* renamed from: d */
    public final Observable<T> m479d(Function<? super Throwable, ? extends ObservableSource<? extends T>> hVar) {
        ObjectHelper.m694a(hVar, "resumeFunction is null");
        return RxJavaPlugins.m595a(new ObservableOnErrorNext(this, hVar, false));
    }

    /* renamed from: e */
    public final Observable<T> m476e(Function<? super Throwable, ? extends T> hVar) {
        ObjectHelper.m694a(hVar, "valueSupplier is null");
        return RxJavaPlugins.m595a(new ObservableOnErrorReturn(this, hVar));
    }

    /* renamed from: g */
    public final Observable<T> m473g() {
        return m475f().m607m();
    }

    /* renamed from: c */
    public static <T> Observable<T> m483c(ObservableSource<T> pVar) {
        ObjectHelper.m694a(pVar, "source is null");
        if (pVar instanceof Observable) {
            return RxJavaPlugins.m595a((Observable) pVar);
        }
        return RxJavaPlugins.m595a(new ObservableFromUnsafeSource(pVar));
    }

    /* renamed from: b */
    public final Observable<T> m496b(long j, TimeUnit timeUnit) {
        return m526a(j, timeUnit, Schedulers.m550a(), false);
    }

    /* renamed from: d */
    public final Observable<T> m481d(long j) {
        if (j >= 0) {
            return RxJavaPlugins.m595a(new ObservableTake(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    /* renamed from: b */
    public final Single<T> m497b(long j) {
        if (j >= 0) {
            return RxJavaPlugins.m592a(new ObservableElementAtSingle(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    /* renamed from: a */
    public static <T1, T2, R> Observable<R> m511a(ObservableSource<? extends T1> pVar, ObservableSource<? extends T2> pVar2, BiFunction<? super T1, ? super T2, ? extends R> bVar) {
        ObjectHelper.m694a(pVar, "source1 is null");
        ObjectHelper.m694a(pVar2, "source2 is null");
        return m521a(Functions.m712a((BiFunction) bVar), m469j(), pVar, pVar2);
    }

    /* renamed from: b */
    public final Maybe<T> m498b() {
        return m531a(0L);
    }

    /* renamed from: c */
    public final Single<T> m488c() {
        return m497b(0L);
    }

    /* renamed from: b */
    public final Completable m493b(Function<? super T, ? extends CompletableSource> hVar) {
        return m492b((Function) hVar, false);
    }

    /* renamed from: c */
    public final <R> Observable<R> m484c(Function<? super T, ? extends R> hVar) {
        ObjectHelper.m694a(hVar, "mapper is null");
        return RxJavaPlugins.m595a(new ObservableMap(this, hVar));
    }

    /* renamed from: b */
    public final Completable m492b(Function<? super T, ? extends CompletableSource> hVar, boolean z) {
        ObjectHelper.m694a(hVar, "mapper is null");
        return RxJavaPlugins.m600a(new ObservableFlatMapCompletableCompletable(this, hVar, z));
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, R> Observable<R> m510a(ObservableSource<? extends T1> pVar, ObservableSource<? extends T2> pVar2, ObservableSource<? extends T3> pVar3, ObservableSource<? extends T4> pVar4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> fVar) {
        ObjectHelper.m694a(pVar, "source1 is null");
        ObjectHelper.m694a(pVar2, "source2 is null");
        ObjectHelper.m694a(pVar3, "source3 is null");
        ObjectHelper.m694a(pVar4, "source4 is null");
        return m521a(Functions.m711a((Function4) fVar), m469j(), pVar, pVar2, pVar3, pVar4);
    }

    /* renamed from: c */
    public final Observable<T> m487c(long j) {
        if (j <= 0) {
            return RxJavaPlugins.m595a(this);
        }
        return RxJavaPlugins.m595a(new ObservableSkip(this, j));
    }

    /* renamed from: b */
    public final Disposable m494b(Consumer<? super T> eVar) {
        return m523a(eVar, Functions.f20530e, Functions.f20528c, Functions.m713a());
    }

    /* renamed from: b */
    public final Observable<T> m489b(AbstractC6211s sVar) {
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableSubscribeOn(this, sVar));
    }

    /* renamed from: c */
    public final Observable<T> m486c(long j, TimeUnit timeUnit) {
        return m495b(j, timeUnit, Schedulers.m550a());
    }

    /* renamed from: b */
    public final Observable<T> m495b(long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableThrottleFirstTimed(this, j, timeUnit, sVar));
    }

    /* renamed from: a */
    public static <T> Observable<T> m513a(ObservableSource<? extends ObservableSource<? extends T>> pVar, int i) {
        ObjectHelper.m694a(pVar, "sources is null");
        ObjectHelper.m697a(i, "prefetch");
        return RxJavaPlugins.m595a(new ObservableConcatMap(pVar, Functions.m707b(), i, ErrorMode.IMMEDIATE));
    }

    /* renamed from: a */
    public static <T> Observable<T> m515a(ObservableOnSubscribe<T> oVar) {
        ObjectHelper.m694a(oVar, "source is null");
        return RxJavaPlugins.m595a(new ObservableCreate(oVar));
    }

    /* renamed from: a */
    public static <T> Observable<T> m501a(Callable<? extends Throwable> callable) {
        ObjectHelper.m694a(callable, "errorSupplier is null");
        return RxJavaPlugins.m595a(new ObservableError(callable));
    }

    /* renamed from: a */
    public static <T> Observable<T> m502a(Throwable th) {
        ObjectHelper.m694a(th, "exception is null");
        return m501a((Callable<? extends Throwable>) Functions.m708a(th));
    }

    /* renamed from: a */
    public static <T> Observable<T> m499a(T... tArr) {
        ObjectHelper.m694a(tArr, "items is null");
        if (tArr.length == 0) {
            return m468k();
        }
        if (tArr.length == 1) {
            return m503a(tArr[0]);
        }
        return RxJavaPlugins.m595a(new ObservableFromArray(tArr));
    }

    /* renamed from: a */
    public static <T> Observable<T> m504a(Iterable<? extends T> iterable) {
        ObjectHelper.m694a(iterable, "source is null");
        return RxJavaPlugins.m595a(new ObservableFromIterable(iterable));
    }

    /* renamed from: a */
    public static Observable<Long> m530a(long j, long j2, TimeUnit timeUnit) {
        return m529a(j, j2, timeUnit, Schedulers.m550a());
    }

    /* renamed from: a */
    public static Observable<Long> m529a(long j, long j2, TimeUnit timeUnit, AbstractC6211s sVar) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, sVar));
    }

    /* renamed from: a */
    public static <T> Observable<T> m503a(T t) {
        ObjectHelper.m694a((Object) t, "item is null");
        return RxJavaPlugins.m595a((Observable) new ObservableJust(t));
    }

    /* renamed from: a */
    public static <T> Observable<T> m512a(ObservableSource<? extends T> pVar, ObservableSource<? extends T> pVar2) {
        ObjectHelper.m694a(pVar, "source1 is null");
        ObjectHelper.m694a(pVar2, "source2 is null");
        return m499a((Object[]) new ObservableSource[]{pVar, pVar2}).m519a(Functions.m707b(), false, 2);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> Observable<R> m509a(ObservableSource<? extends T1> pVar, ObservableSource<? extends T2> pVar2, ObservableSource<? extends T3> pVar3, ObservableSource<? extends T4> pVar4, ObservableSource<? extends T5> pVar5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> gVar) {
        ObjectHelper.m694a(pVar, "source1 is null");
        ObjectHelper.m694a(pVar2, "source2 is null");
        ObjectHelper.m694a(pVar3, "source3 is null");
        ObjectHelper.m694a(pVar4, "source4 is null");
        ObjectHelper.m694a(pVar5, "source5 is null");
        return m517a(Functions.m710a((Function5) gVar), false, m469j(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    /* renamed from: a */
    public static <T, R> Observable<R> m517a(Function<? super Object[], ? extends R> hVar, boolean z, int i, ObservableSource<? extends T>... pVarArr) {
        if (pVarArr.length == 0) {
            return m468k();
        }
        ObjectHelper.m694a(hVar, "zipper is null");
        ObjectHelper.m697a(i, "bufferSize");
        return RxJavaPlugins.m595a(new ObservableZip(pVarArr, null, hVar, i, z));
    }

    /* renamed from: a */
    public final Observable<List<T>> m534a(int i) {
        return m533a(i, i);
    }

    /* renamed from: a */
    public final Observable<List<T>> m533a(int i, int i2) {
        return (Observable<List<T>>) m532a(i, i2, ArrayListSupplier.asCallable());
    }

    /* renamed from: a */
    public final <U extends Collection<? super T>> Observable<U> m532a(int i, int i2, Callable<U> callable) {
        ObjectHelper.m697a(i, "count");
        ObjectHelper.m697a(i2, "skip");
        ObjectHelper.m694a(callable, "bufferSupplier is null");
        return RxJavaPlugins.m595a(new ObservableBuffer(this, i, i2, callable));
    }

    /* renamed from: a */
    public final <R> Observable<R> m508a(ObservableTransformer<? super T, ? extends R> qVar) {
        ObjectHelper.m694a(qVar, "composer is null");
        return m483c(qVar.apply(this));
    }

    /* renamed from: a */
    public final Observable<T> m528a(long j, TimeUnit timeUnit) {
        return m527a(j, timeUnit, Schedulers.m550a());
    }

    /* renamed from: a */
    public final Observable<T> m527a(long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableDebounceTimed(this, j, timeUnit, sVar));
    }

    /* renamed from: a */
    public final Observable<T> m526a(long j, TimeUnit timeUnit, AbstractC6211s sVar, boolean z) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m595a(new ObservableDelay(this, j, timeUnit, sVar, z));
    }

    /* renamed from: a */
    public final Observable<T> m524a(Consumer<? super Disposable> eVar, Action aVar) {
        ObjectHelper.m694a(eVar, "onSubscribe is null");
        ObjectHelper.m694a(aVar, "onDispose is null");
        return RxJavaPlugins.m595a(new ObservableDoOnLifecycle(this, eVar, aVar));
    }

    /* renamed from: a */
    public final Observable<T> m525a(Consumer<? super Disposable> eVar) {
        return m524a(eVar, Functions.f20528c);
    }

    /* renamed from: a */
    public final Maybe<T> m531a(long j) {
        if (j >= 0) {
            return RxJavaPlugins.m596a(new ObservableElementAtMaybe(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    /* renamed from: a */
    public final Observable<T> m516a(AbstractC6140j<? super T> jVar) {
        ObjectHelper.m694a(jVar, "predicate is null");
        return RxJavaPlugins.m595a(new ObservableFilter(this, jVar));
    }

    /* renamed from: a */
    public final <R> Observable<R> m522a(Function<? super T, ? extends ObservableSource<? extends R>> hVar) {
        return m520a((Function) hVar, false);
    }

    /* renamed from: a */
    public final <R> Observable<R> m520a(Function<? super T, ? extends ObservableSource<? extends R>> hVar, boolean z) {
        return m519a(hVar, z, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public final <R> Observable<R> m519a(Function<? super T, ? extends ObservableSource<? extends R>> hVar, boolean z, int i) {
        return m518a(hVar, z, i, m469j());
    }

    /* renamed from: a */
    public final <R> Observable<R> m518a(Function<? super T, ? extends ObservableSource<? extends R>> hVar, boolean z, int i, int i2) {
        ObjectHelper.m694a(hVar, "mapper is null");
        ObjectHelper.m697a(i, "maxConcurrency");
        ObjectHelper.m697a(i2, "bufferSize");
        if (!(this instanceof ScalarCallable)) {
            return RxJavaPlugins.m595a(new ObservableFlatMap(this, hVar, z, i, i2));
        }
        Object call = ((ScalarCallable) this).call();
        if (call == null) {
            return m468k();
        }
        return ObservableScalarXMap.m109a(call, hVar);
    }

    /* renamed from: a */
    public final Observable<T> m507a(AbstractC6211s sVar) {
        return m506a(sVar, false, m469j());
    }

    /* renamed from: a */
    public final Observable<T> m506a(AbstractC6211s sVar, boolean z, int i) {
        ObjectHelper.m694a(sVar, "scheduler is null");
        ObjectHelper.m697a(i, "bufferSize");
        return RxJavaPlugins.m595a(new ObservableObserveOn(this, sVar, z, i));
    }

    /* renamed from: a */
    public final Disposable m523a(Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Consumer<? super Disposable> eVar3) {
        ObjectHelper.m694a(eVar, "onNext is null");
        ObjectHelper.m694a(eVar2, "onError is null");
        ObjectHelper.m694a(aVar, "onComplete is null");
        ObjectHelper.m694a(eVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(eVar, eVar2, aVar, eVar3);
        mo118a((Observer) lambdaObserver);
        return lambdaObserver;
    }

    @Override // p481f.p482a.ObservableSource
    /* renamed from: a */
    public final void mo118a(Observer<? super T> rVar) {
        ObjectHelper.m694a(rVar, "observer is null");
        try {
            Observer<? super T> a = RxJavaPlugins.m594a(this, rVar);
            ObjectHelper.m694a(a, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo100b(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m440b(th);
            RxJavaPlugins.m586b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: a */
    public final <U> Observable<T> m514a(ObservableSource<U> pVar) {
        ObjectHelper.m694a(pVar, "other is null");
        return RxJavaPlugins.m595a(new ObservableTakeUntil(this, pVar));
    }

    /* renamed from: a */
    public final Flowable<T> m505a(BackpressureStrategy backpressureStrategy) {
        FlowableFromObservable gVar = new FlowableFromObservable(this);
        int i = C6210a.f20832a[backpressureStrategy.ordinal()];
        if (i == 1) {
            return gVar.m558b();
        }
        if (i == 2) {
            return gVar.m555c();
        }
        if (i == 3) {
            return gVar;
        }
        if (i != 4) {
            return gVar.m579a();
        }
        return RxJavaPlugins.m598a(new FlowableOnBackpressureError(gVar));
    }
}
