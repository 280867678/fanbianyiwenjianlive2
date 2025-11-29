package io.reactivex.plugins;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class RxJavaPlugins {
    @Nullable

    /* renamed from: a */
    public static volatile Consumer<? super Throwable> f39887a;
    @Nullable

    /* renamed from: b */
    public static volatile Function<? super Runnable, ? extends Runnable> f39888b;
    @Nullable

    /* renamed from: c */
    public static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> f39889c;
    @Nullable

    /* renamed from: d */
    public static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> f39890d;
    @Nullable

    /* renamed from: e */
    public static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> f39891e;
    @Nullable

    /* renamed from: f */
    public static volatile Function<? super Callable<Scheduler>, ? extends Scheduler> f39892f;
    @Nullable

    /* renamed from: g */
    public static volatile Function<? super Scheduler, ? extends Scheduler> f39893g;
    @Nullable

    /* renamed from: h */
    public static volatile Function<? super Scheduler, ? extends Scheduler> f39894h;
    @Nullable

    /* renamed from: i */
    public static volatile Function<? super Scheduler, ? extends Scheduler> f39895i;
    @Nullable

    /* renamed from: j */
    public static volatile Function<? super Flowable, ? extends Flowable> f39896j;
    @Nullable

    /* renamed from: k */
    public static volatile Function<? super ConnectableFlowable, ? extends ConnectableFlowable> f39897k;
    @Nullable

    /* renamed from: l */
    public static volatile Function<? super Observable, ? extends Observable> f39898l;
    @Nullable

    /* renamed from: m */
    public static volatile Function<? super ConnectableObservable, ? extends ConnectableObservable> f39899m;
    @Nullable

    /* renamed from: n */
    public static volatile Function<? super Maybe, ? extends Maybe> f39900n;
    @Nullable

    /* renamed from: o */
    public static volatile Function<? super Single, ? extends Single> f39901o;
    @Nullable

    /* renamed from: p */
    public static volatile Function<? super Completable, ? extends Completable> f39902p;
    @Nullable

    /* renamed from: q */
    public static volatile BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> f39903q;
    @Nullable

    /* renamed from: r */
    public static volatile BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> f39904r;
    @Nullable

    /* renamed from: s */
    public static volatile BiFunction<? super Observable, ? super Observer, ? extends Observer> f39905s;
    @Nullable

    /* renamed from: t */
    public static volatile BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> f39906t;
    @Nullable

    /* renamed from: u */
    public static volatile BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> f39907u;
    @Nullable

    /* renamed from: v */
    public static volatile BooleanSupplier f39908v;

    /* renamed from: w */
    public static volatile boolean f39909w;

    /* renamed from: x */
    public static volatile boolean f39910x;

    public RxJavaPlugins() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static boolean m4605a() {
        return f39910x;
    }

    @NonNull
    /* renamed from: b */
    public static Scheduler m4581b(@NonNull Callable<Scheduler> callable) {
        ObjectHelper.m5573a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = f39889c;
        if (function == null) {
            return m4585a(callable);
        }
        return m4589a(function, callable);
    }

    @NonNull
    /* renamed from: c */
    public static Scheduler m4578c(@NonNull Callable<Scheduler> callable) {
        ObjectHelper.m5573a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = f39891e;
        if (function == null) {
            return m4585a(callable);
        }
        return m4589a(function, callable);
    }

    @NonNull
    /* renamed from: d */
    public static Scheduler m4577d(@NonNull Callable<Scheduler> callable) {
        ObjectHelper.m5573a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = f39892f;
        if (function == null) {
            return m4585a(callable);
        }
        return m4589a(function, callable);
    }

    @NonNull
    /* renamed from: e */
    public static Scheduler m4576e(@NonNull Callable<Scheduler> callable) {
        ObjectHelper.m5573a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<Scheduler>, ? extends Scheduler> function = f39890d;
        if (function == null) {
            return m4585a(callable);
        }
        return m4589a(function, callable);
    }

    @NonNull
    /* renamed from: a */
    public static Scheduler m4596a(@NonNull Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = f39893g;
        return function == null ? scheduler : (Scheduler) m4590a((Function<Scheduler, Object>) function, scheduler);
    }

    /* renamed from: a */
    public static boolean m4586a(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* renamed from: b */
    public static void m4582b(@NonNull Throwable th) {
        Consumer<? super Throwable> consumer = f39887a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m4586a(th)) {
            th = new UndeliverableException(th);
        }
        if (consumer != null) {
            try {
                consumer.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m4579c(th2);
            }
        }
        th.printStackTrace();
        m4579c(th);
    }

    /* renamed from: c */
    public static void m4579c(@NonNull Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    @NonNull
    /* renamed from: c */
    public static Scheduler m4580c(@NonNull Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = f39894h;
        return function == null ? scheduler : (Scheduler) m4590a((Function<Scheduler, Object>) function, scheduler);
    }

    @NonNull
    /* renamed from: a */
    public static Runnable m4587a(@NonNull Runnable runnable) {
        ObjectHelper.m5573a(runnable, "run is null");
        Function<? super Runnable, ? extends Runnable> function = f39888b;
        return function == null ? runnable : (Runnable) m4590a((Function<Runnable, Object>) function, runnable);
    }

    /* renamed from: a */
    public static void m4591a(@Nullable Consumer<? super Throwable> consumer) {
        if (!f39909w) {
            f39887a = consumer;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @NonNull
    /* renamed from: b */
    public static Scheduler m4583b(@NonNull Scheduler scheduler) {
        Function<? super Scheduler, ? extends Scheduler> function = f39895i;
        return function == null ? scheduler : (Scheduler) m4590a((Function<Scheduler, Object>) function, scheduler);
    }

    @NonNull
    /* renamed from: a */
    public static <T> Subscriber<? super T> m4601a(@NonNull Flowable<T> flowable, @NonNull Subscriber<? super T> subscriber) {
        BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> biFunction = f39903q;
        return biFunction != null ? (Subscriber) m4592a(biFunction, flowable, subscriber) : subscriber;
    }

    /* renamed from: b */
    public static boolean m4584b() {
        BooleanSupplier booleanSupplier = f39908v;
        if (booleanSupplier == null) {
            return false;
        }
        try {
            return booleanSupplier.getAsBoolean();
        } catch (Throwable th) {
            throw ExceptionHelper.m4673b(th);
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T> Observer<? super T> m4597a(@NonNull Observable<T> observable, @NonNull Observer<? super T> observer) {
        BiFunction<? super Observable, ? super Observer, ? extends Observer> biFunction = f39905s;
        return biFunction != null ? (Observer) m4592a(biFunction, observable, observer) : observer;
    }

    @NonNull
    /* renamed from: a */
    public static <T> SingleObserver<? super T> m4594a(@NonNull Single<T> single, @NonNull SingleObserver<? super T> singleObserver) {
        BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> biFunction = f39906t;
        return biFunction != null ? (SingleObserver) m4592a(biFunction, single, singleObserver) : singleObserver;
    }

    @NonNull
    /* renamed from: a */
    public static CompletableObserver m4603a(@NonNull Completable completable, @NonNull CompletableObserver completableObserver) {
        BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> biFunction = f39907u;
        return biFunction != null ? (CompletableObserver) m4592a(biFunction, completable, completableObserver) : completableObserver;
    }

    @NonNull
    /* renamed from: a */
    public static <T> MaybeObserver<? super T> m4599a(@NonNull Maybe<T> maybe, @NonNull MaybeObserver<? super T> maybeObserver) {
        BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> biFunction = f39904r;
        return biFunction != null ? (MaybeObserver) m4592a(biFunction, maybe, maybeObserver) : maybeObserver;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Maybe<T> m4600a(@NonNull Maybe<T> maybe) {
        Function<? super Maybe, ? extends Maybe> function = f39900n;
        return function != null ? (Maybe) m4590a((Function<Maybe<T>, Object>) function, maybe) : maybe;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Flowable<T> m4602a(@NonNull Flowable<T> flowable) {
        Function<? super Flowable, ? extends Flowable> function = f39896j;
        return function != null ? (Flowable) m4590a((Function<Flowable<T>, Object>) function, flowable) : flowable;
    }

    @NonNull
    /* renamed from: a */
    public static <T> ConnectableFlowable<T> m4593a(@NonNull ConnectableFlowable<T> connectableFlowable) {
        Function<? super ConnectableFlowable, ? extends ConnectableFlowable> function = f39897k;
        return function != null ? (ConnectableFlowable) m4590a((Function<ConnectableFlowable<T>, Object>) function, connectableFlowable) : connectableFlowable;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Observable<T> m4598a(@NonNull Observable<T> observable) {
        Function<? super Observable, ? extends Observable> function = f39898l;
        return function != null ? (Observable) m4590a((Function<Observable<T>, Object>) function, observable) : observable;
    }

    @NonNull
    /* renamed from: a */
    public static <T> ConnectableObservable<T> m4588a(@NonNull ConnectableObservable<T> connectableObservable) {
        Function<? super ConnectableObservable, ? extends ConnectableObservable> function = f39899m;
        return function != null ? (ConnectableObservable) m4590a((Function<ConnectableObservable<T>, Object>) function, connectableObservable) : connectableObservable;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Single<T> m4595a(@NonNull Single<T> single) {
        Function<? super Single, ? extends Single> function = f39901o;
        return function != null ? (Single) m4590a((Function<Single<T>, Object>) function, single) : single;
    }

    @NonNull
    /* renamed from: a */
    public static Completable m4604a(@NonNull Completable completable) {
        Function<? super Completable, ? extends Completable> function = f39902p;
        return function != null ? (Completable) m4590a((Function<Completable, Object>) function, completable) : completable;
    }

    @NonNull
    /* renamed from: a */
    public static <T, R> R m4590a(@NonNull Function<T, R> function, @NonNull T t) {
        try {
            return function.apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.m4673b(th);
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T, U, R> R m4592a(@NonNull BiFunction<T, U, R> biFunction, @NonNull T t, @NonNull U u) {
        try {
            return biFunction.apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.m4673b(th);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Scheduler m4585a(@NonNull Callable<Scheduler> callable) {
        try {
            Scheduler call = callable.call();
            ObjectHelper.m5573a(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw ExceptionHelper.m4673b(th);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Scheduler m4589a(@NonNull Function<? super Callable<Scheduler>, ? extends Scheduler> function, Callable<Scheduler> callable) {
        Object a = m4590a((Function<Callable<Scheduler>, Object>) function, callable);
        ObjectHelper.m5573a(a, "Scheduler Callable result can't be null");
        return (Scheduler) a;
    }
}
