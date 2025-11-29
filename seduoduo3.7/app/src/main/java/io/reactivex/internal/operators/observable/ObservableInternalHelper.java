package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ObservableInternalHelper {

    /* loaded from: classes2.dex */
    static final class BufferedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* renamed from: a */
        public final Observable<T> f38453a;

        /* renamed from: b */
        public final int f38454b;

        @Override // java.util.concurrent.Callable
        public ConnectableObservable<T> call() {
            return this.f38453a.m5713a(this.f38454b);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferedTimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* renamed from: a */
        public final Observable<T> f38455a;

        /* renamed from: b */
        public final int f38456b;

        /* renamed from: c */
        public final long f38457c;

        /* renamed from: d */
        public final TimeUnit f38458d;

        /* renamed from: e */
        public final Scheduler f38459e;

        @Override // java.util.concurrent.Callable
        public ConnectableObservable<T> call() {
            return this.f38455a.m5711a(this.f38456b, this.f38457c, this.f38458d, this.f38459e);
        }
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIntoIterable<T, U> implements Function<T, ObservableSource<U>> {

        /* renamed from: a */
        public final Function<? super T, ? extends Iterable<? extends U>> f38460a;

        @Override // io.reactivex.functions.Function
        public ObservableSource<U> apply(T t) throws Exception {
            Iterable<? extends U> apply = this.f38460a.apply(t);
            ObjectHelper.m5573a(apply, "The mapper returned a null Iterable");
            return new ObservableFromIterable(apply);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {

        /* renamed from: a */
        public final BiFunction<? super T, ? super U, ? extends R> f38461a;

        /* renamed from: b */
        public final T f38462b;

        public FlatMapWithCombinerInner(BiFunction<? super T, ? super U, ? extends R> biFunction, T t) {
            this.f38461a = biFunction;
            this.f38462b = t;
        }

        @Override // io.reactivex.functions.Function
        public R apply(U u) throws Exception {
            return this.f38461a.apply((T) this.f38462b, u);
        }
    }

    /* loaded from: classes2.dex */
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, ObservableSource<R>> {

        /* renamed from: a */
        public final BiFunction<? super T, ? super U, ? extends R> f38463a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends U>> f38464b;

        @Override // io.reactivex.functions.Function
        public ObservableSource<R> apply(T t) throws Exception {
            ObservableSource<? extends U> apply = this.f38464b.apply(t);
            ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
            return new ObservableMap(apply, new FlatMapWithCombinerInner(this.f38463a, t));
        }
    }

    /* loaded from: classes2.dex */
    static final class ItemDelayFunction<T, U> implements Function<T, ObservableSource<T>> {

        /* renamed from: a */
        public final Function<? super T, ? extends ObservableSource<U>> f38465a;

        @Override // io.reactivex.functions.Function
        public ObservableSource<T> apply(T t) throws Exception {
            ObservableSource<U> apply = this.f38465a.apply(t);
            ObjectHelper.m5573a(apply, "The itemDelay returned a null ObservableSource");
            return new ObservableTake(apply, 1L).m5687b(Functions.m5595b(t)).m5686b((Observable<R>) t);
        }
    }

    /* loaded from: classes2.dex */
    enum MapToInt implements Function<Object, Object> {
        INSTANCE;

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    static final class ObserverOnComplete<T> implements Action {

        /* renamed from: a */
        public final Observer<T> f38468a;

        @Override // io.reactivex.functions.Action
        public void run() throws Exception {
            this.f38468a.mo115c();
        }
    }

    /* loaded from: classes2.dex */
    static final class ObserverOnError<T> implements Consumer<Throwable> {

        /* renamed from: a */
        public final Observer<T> f38469a;

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f38469a.mo117a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ObserverOnNext<T> implements Consumer<T> {

        /* renamed from: a */
        public final Observer<T> f38470a;

        @Override // io.reactivex.functions.Consumer
        public void accept(T t) throws Exception {
            this.f38470a.mo118a((Observer<T>) t);
        }
    }

    /* loaded from: classes2.dex */
    static final class ReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* renamed from: a */
        public final Observable<T> f38471a;

        @Override // java.util.concurrent.Callable
        public ConnectableObservable<T> call() {
            return this.f38471a.m5678g();
        }
    }

    /* loaded from: classes2.dex */
    static final class ReplayFunction<T, R> implements Function<Observable<T>, ObservableSource<R>> {

        /* renamed from: a */
        public final Function<? super Observable<T>, ? extends ObservableSource<R>> f38472a;

        /* renamed from: b */
        public final Scheduler f38473b;

        /* renamed from: a */
        public ObservableSource<R> apply(Observable<T> observable) throws Exception {
            ObservableSource<R> apply = this.f38472a.apply(observable);
            ObjectHelper.m5573a(apply, "The selector returned a null ObservableSource");
            return Observable.m5689b((ObservableSource) apply).m5703a(this.f38473b);
        }
    }

    /* loaded from: classes2.dex */
    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* renamed from: a */
        public final BiConsumer<S, Emitter<T>> f38474a;

        /* renamed from: a */
        public S apply(S s, Emitter<T> emitter) throws Exception {
            this.f38474a.accept(s, emitter);
            return s;
        }
    }

    /* loaded from: classes2.dex */
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* renamed from: a */
        public final Consumer<Emitter<T>> f38475a;

        /* renamed from: a */
        public S apply(S s, Emitter<T> emitter) throws Exception {
            this.f38475a.accept(emitter);
            return s;
        }
    }

    /* loaded from: classes2.dex */
    static final class TimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* renamed from: a */
        public final Observable<T> f38476a;

        /* renamed from: b */
        public final long f38477b;

        /* renamed from: c */
        public final TimeUnit f38478c;

        /* renamed from: d */
        public final Scheduler f38479d;

        @Override // java.util.concurrent.Callable
        public ConnectableObservable<T> call() {
            return this.f38476a.m5709a(this.f38477b, this.f38478c, this.f38479d);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipIterableFunction<T, R> implements Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> {

        /* renamed from: a */
        public final Function<? super Object[], ? extends R> f38480a;

        /* renamed from: a */
        public ObservableSource<? extends R> apply(List<ObservableSource<? extends T>> list) {
            return Observable.m5693a((Iterable) list, (Function) this.f38480a, false, Observable.m5691b());
        }
    }

    public ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
}
