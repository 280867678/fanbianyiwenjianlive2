package io.reactivex;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.FlowableFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleError;
import io.reactivex.internal.operators.single.SingleFromCallable;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public abstract class Single<T> implements SingleSource<T> {
    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Single<T> m5669a(SingleOnSubscribe<T> singleOnSubscribe) {
        ObjectHelper.m5573a(singleOnSubscribe, "source is null");
        return RxJavaPlugins.m4595a(new SingleCreate(singleOnSubscribe));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public static <T> Single<T> m5659b(Throwable th) {
        ObjectHelper.m5573a(th, "exception is null");
        return m5662a(Functions.m5596a(th));
    }

    /* renamed from: b */
    public abstract void mo4474b(@NonNull SingleObserver<? super T> singleObserver);

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Single<T> m5662a(Callable<? extends Throwable> callable) {
        ObjectHelper.m5573a(callable, "errorSupplier is null");
        return RxJavaPlugins.m4595a(new SingleError(callable));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public static <T> Single<T> m5658b(Callable<? extends T> callable) {
        ObjectHelper.m5573a(callable, "callable is null");
        return RxJavaPlugins.m4595a(new SingleFromCallable(callable));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Flowable<T> m5663a(Iterable<? extends SingleSource<? extends T>> iterable) {
        return m5661a(Flowable.m5740a(iterable));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public final Single<T> m5660b(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4595a(new SingleSubscribeOn(this, scheduler));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Flowable<T> m5661a(Publisher<? extends SingleSource<? extends T>> publisher) {
        ObjectHelper.m5573a(publisher, "sources is null");
        return RxJavaPlugins.m4602a(new FlowableFlatMapPublisher(publisher, SingleInternalHelper.m4833a(), true, Integer.MAX_VALUE, Flowable.m5733e()));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T1, T2, R> Single<R> m5668a(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.m5573a(singleSource, "source1 is null");
        ObjectHelper.m5573a(singleSource2, "source2 is null");
        return m5664a(Functions.m5597a((BiFunction) biFunction), singleSource, singleSource2);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T, R> Single<R> m5664a(Function<? super Object[], ? extends R> function, SingleSource<? extends T>... singleSourceArr) {
        ObjectHelper.m5573a(function, "zipper is null");
        ObjectHelper.m5573a(singleSourceArr, "sources is null");
        if (singleSourceArr.length == 0) {
            return m5659b(new NoSuchElementException());
        }
        return RxJavaPlugins.m4595a(new SingleZipArray(singleSourceArr, function));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final T m5671a() {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        mo5655a(blockingMultiObserver);
        return (T) blockingMultiObserver.m5567a();
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final <R> Single<R> m5665a(Function<? super T, ? extends R> function) {
        ObjectHelper.m5573a(function, "mapper is null");
        return RxJavaPlugins.m4595a(new SingleMap(this, function));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final Single<T> m5670a(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4595a(new SingleObserveOn(this, scheduler));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Disposable m5667a(Consumer<? super T> consumer) {
        return m5666a(consumer, Functions.f35577f);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final Disposable m5666a(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        ObjectHelper.m5573a(consumer, "onSuccess is null");
        ObjectHelper.m5573a(consumer2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(consumer, consumer2);
        mo5655a(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // io.reactivex.SingleSource
    /* renamed from: a */
    public final void mo5655a(SingleObserver<? super T> singleObserver) {
        ObjectHelper.m5573a(singleObserver, "observer is null");
        SingleObserver<? super T> a = RxJavaPlugins.m4594a(this, singleObserver);
        ObjectHelper.m5573a(a, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo4474b(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
