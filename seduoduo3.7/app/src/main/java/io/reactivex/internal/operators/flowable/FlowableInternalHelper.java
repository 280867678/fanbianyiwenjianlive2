package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableInternalHelper {

    /* loaded from: classes2.dex */
    static final class BufferedReplayCallable<T> implements Callable<ConnectableFlowable<T>> {

        /* renamed from: a */
        public final Flowable<T> f36500a;

        /* renamed from: b */
        public final int f36501b;

        @Override // java.util.concurrent.Callable
        public ConnectableFlowable<T> call() {
            return this.f36500a.m5749a(this.f36501b);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferedTimedReplay<T> implements Callable<ConnectableFlowable<T>> {

        /* renamed from: a */
        public final Flowable<T> f36502a;

        /* renamed from: b */
        public final int f36503b;

        /* renamed from: c */
        public final long f36504c;

        /* renamed from: d */
        public final TimeUnit f36505d;

        /* renamed from: e */
        public final Scheduler f36506e;

        @Override // java.util.concurrent.Callable
        public ConnectableFlowable<T> call() {
            return this.f36502a.m5748a(this.f36503b, this.f36504c, this.f36505d, this.f36506e);
        }
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIntoIterable<T, U> implements Function<T, Publisher<U>> {

        /* renamed from: a */
        public final Function<? super T, ? extends Iterable<? extends U>> f36507a;

        @Override // io.reactivex.functions.Function
        public Publisher<U> apply(T t) throws Exception {
            Iterable<? extends U> apply = this.f36507a.apply(t);
            ObjectHelper.m5573a(apply, "The mapper returned a null Iterable");
            return new FlowableFromIterable(apply);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {

        /* renamed from: a */
        public final BiFunction<? super T, ? super U, ? extends R> f36508a;

        /* renamed from: b */
        public final T f36509b;

        public FlatMapWithCombinerInner(BiFunction<? super T, ? super U, ? extends R> biFunction, T t) {
            this.f36508a = biFunction;
            this.f36509b = t;
        }

        @Override // io.reactivex.functions.Function
        public R apply(U u) throws Exception {
            return this.f36508a.apply((T) this.f36509b, u);
        }
    }

    /* loaded from: classes2.dex */
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, Publisher<R>> {

        /* renamed from: a */
        public final BiFunction<? super T, ? super U, ? extends R> f36510a;

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<? extends U>> f36511b;

        @Override // io.reactivex.functions.Function
        public Publisher<R> apply(T t) throws Exception {
            Publisher<? extends U> apply = this.f36511b.apply(t);
            ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
            return new FlowableMapPublisher(apply, new FlatMapWithCombinerInner(this.f36510a, t));
        }
    }

    /* loaded from: classes2.dex */
    static final class ItemDelayFunction<T, U> implements Function<T, Publisher<T>> {

        /* renamed from: a */
        public final Function<? super T, ? extends Publisher<U>> f36512a;

        @Override // io.reactivex.functions.Function
        public Publisher<T> apply(T t) throws Exception {
            Publisher<U> apply = this.f36512a.apply(t);
            ObjectHelper.m5573a(apply, "The itemDelay returned a null Publisher");
            return new FlowableTakePublisher(apply, 1L).m5742a(Functions.m5595b(t)).m5735c(t);
        }
    }

    /* loaded from: classes2.dex */
    static final class ReplayCallable<T> implements Callable<ConnectableFlowable<T>> {

        /* renamed from: a */
        public final Flowable<T> f36513a;

        @Override // java.util.concurrent.Callable
        public ConnectableFlowable<T> call() {
            return this.f36513a.m5728j();
        }
    }

    /* loaded from: classes2.dex */
    static final class ReplayFunction<T, R> implements Function<Flowable<T>, Publisher<R>> {

        /* renamed from: a */
        public final Function<? super Flowable<T>, ? extends Publisher<R>> f36514a;

        /* renamed from: b */
        public final Scheduler f36515b;

        /* renamed from: a */
        public Publisher<R> apply(Flowable<T> flowable) throws Exception {
            Publisher<R> apply = this.f36514a.apply(flowable);
            ObjectHelper.m5573a(apply, "The selector returned a null Publisher");
            return Flowable.m5738a(apply).m5744a(this.f36515b);
        }
    }

    /* loaded from: classes2.dex */
    public enum RequestMax implements Consumer<Subscription> {
        INSTANCE;

        /* renamed from: a */
        public void accept(Subscription subscription) throws Exception {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes2.dex */
    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* renamed from: a */
        public final BiConsumer<S, Emitter<T>> f36518a;

        /* renamed from: a */
        public S apply(S s, Emitter<T> emitter) throws Exception {
            this.f36518a.accept(s, emitter);
            return s;
        }
    }

    /* loaded from: classes2.dex */
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* renamed from: a */
        public final Consumer<Emitter<T>> f36519a;

        /* renamed from: a */
        public S apply(S s, Emitter<T> emitter) throws Exception {
            this.f36519a.accept(emitter);
            return s;
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscriberOnComplete<T> implements Action {

        /* renamed from: a */
        public final Subscriber<T> f36520a;

        @Override // io.reactivex.functions.Action
        public void run() throws Exception {
            this.f36520a.mo288c();
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscriberOnError<T> implements Consumer<Throwable> {

        /* renamed from: a */
        public final Subscriber<T> f36521a;

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f36521a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscriberOnNext<T> implements Consumer<T> {

        /* renamed from: a */
        public final Subscriber<T> f36522a;

        @Override // io.reactivex.functions.Consumer
        public void accept(T t) throws Exception {
            this.f36522a.mo291a((Subscriber<T>) t);
        }
    }

    /* loaded from: classes2.dex */
    static final class TimedReplay<T> implements Callable<ConnectableFlowable<T>> {

        /* renamed from: a */
        public final Flowable<T> f36523a;

        /* renamed from: b */
        public final long f36524b;

        /* renamed from: c */
        public final TimeUnit f36525c;

        /* renamed from: d */
        public final Scheduler f36526d;

        @Override // java.util.concurrent.Callable
        public ConnectableFlowable<T> call() {
            return this.f36523a.m5746a(this.f36524b, this.f36525c, this.f36526d);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipIterableFunction<T, R> implements Function<List<Publisher<? extends T>>, Publisher<? extends R>> {

        /* renamed from: a */
        public final Function<? super Object[], ? extends R> f36527a;

        /* renamed from: a */
        public Publisher<? extends R> apply(List<Publisher<? extends T>> list) {
            return Flowable.m5739a((Iterable) list, (Function) this.f36527a, false, Flowable.m5733e());
        }
    }

    public FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
}
