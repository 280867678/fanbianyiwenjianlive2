package io.reactivex;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableFilter;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableFromPublisher;
import io.reactivex.internal.operators.flowable.FlowableJust;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableSwitchIfEmpty;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.subscribers.BlockingFirstSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public abstract class Flowable<T> implements Publisher<T> {

    /* renamed from: a */
    public static final int f35518a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Flowable<T> m5740a(Iterable<? extends T> iterable) {
        ObjectHelper.m5573a(iterable, "source is null");
        return RxJavaPlugins.m4602a(new FlowableFromIterable(iterable));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: d */
    public static <T> Flowable<T> m5734d(T t) {
        ObjectHelper.m5573a((Object) t, "item is null");
        return RxJavaPlugins.m4602a((Flowable) new FlowableJust(t));
    }

    /* renamed from: e */
    public static int m5733e() {
        return f35518a;
    }

    @CheckReturnValue
    /* renamed from: b */
    public final T m5737b() {
        BlockingFirstSubscriber blockingFirstSubscriber = new BlockingFirstSubscriber();
        m5745a((FlowableSubscriber) blockingFirstSubscriber);
        T a = blockingFirstSubscriber.m4738a();
        if (a != null) {
            return a;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    public abstract void mo4536b(Subscriber<? super T> subscriber);

    @CheckReturnValue
    @NonNull
    /* renamed from: c */
    public final Flowable<T> m5735c(T t) {
        ObjectHelper.m5573a((Object) t, "defaultItem is null");
        return m5736b(m5734d(t));
    }

    @CheckReturnValue
    /* renamed from: f */
    public final Flowable<Notification<T>> m5732f() {
        return RxJavaPlugins.m4602a(new FlowableMaterialize(this));
    }

    @CheckReturnValue
    /* renamed from: g */
    public final Flowable<T> m5731g() {
        return m5747a(m5733e(), false, true);
    }

    @CheckReturnValue
    /* renamed from: h */
    public final Flowable<T> m5730h() {
        return RxJavaPlugins.m4602a((Flowable) new FlowableOnBackpressureDrop(this));
    }

    @CheckReturnValue
    /* renamed from: i */
    public final Flowable<T> m5729i() {
        return RxJavaPlugins.m4602a(new FlowableOnBackpressureLatest(this));
    }

    @CheckReturnValue
    /* renamed from: j */
    public final ConnectableFlowable<T> m5728j() {
        return FlowableReplay.m5341a((Flowable) this);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> Flowable<T> m5738a(Publisher<? extends T> publisher) {
        if (publisher instanceof Flowable) {
            return RxJavaPlugins.m4602a((Flowable) publisher);
        }
        ObjectHelper.m5573a(publisher, "source is null");
        return RxJavaPlugins.m4602a(new FlowableFromPublisher(publisher));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public final Flowable<T> m5736b(Publisher<? extends T> publisher) {
        ObjectHelper.m5573a(publisher, "other is null");
        return RxJavaPlugins.m4602a(new FlowableSwitchIfEmpty(this, publisher));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T, R> Flowable<R> m5739a(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, boolean z, int i) {
        ObjectHelper.m5573a(function, "zipper is null");
        ObjectHelper.m5573a(iterable, "sources is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return RxJavaPlugins.m4602a(new FlowableZip(null, iterable, function, i, z));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final Flowable<T> m5741a(Predicate<? super T> predicate) {
        ObjectHelper.m5573a(predicate, "predicate is null");
        return RxJavaPlugins.m4602a(new FlowableFilter(this, predicate));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final <R> Flowable<R> m5742a(Function<? super T, ? extends R> function) {
        ObjectHelper.m5573a(function, "mapper is null");
        return RxJavaPlugins.m4602a(new FlowableMap(this, function));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Flowable<T> m5744a(Scheduler scheduler) {
        return m5743a(scheduler, false, m5733e());
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final Flowable<T> m5743a(Scheduler scheduler, boolean z, int i) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return RxJavaPlugins.m4602a(new FlowableObserveOn(this, scheduler, z, i));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final Flowable<T> m5747a(int i, boolean z, boolean z2) {
        ObjectHelper.m5576a(i, "capacity");
        return RxJavaPlugins.m4602a(new FlowableOnBackpressureBuffer(this, i, z2, z, Functions.f35574c));
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableFlowable<T> m5749a(int i) {
        ObjectHelper.m5576a(i, "bufferSize");
        return FlowableReplay.m5340a(this, i);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableFlowable<T> m5748a(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m5576a(i, "bufferSize");
        ObjectHelper.m5573a(timeUnit, "unit is null");
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        ObjectHelper.m5576a(i, "bufferSize");
        return FlowableReplay.m5338a(this, j, timeUnit, scheduler, i);
    }

    @CheckReturnValue
    /* renamed from: a */
    public final ConnectableFlowable<T> m5746a(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m5573a(timeUnit, "unit is null");
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return FlowableReplay.m5339a(this, j, timeUnit, scheduler);
    }

    @Override // org.reactivestreams.Publisher
    /* renamed from: a */
    public final void mo292a(Subscriber<? super T> subscriber) {
        if (subscriber instanceof FlowableSubscriber) {
            m5745a((FlowableSubscriber) ((FlowableSubscriber) subscriber));
            return;
        }
        ObjectHelper.m5573a(subscriber, "s is null");
        m5745a((FlowableSubscriber) new StrictSubscriber(subscriber));
    }

    /* renamed from: a */
    public final void m5745a(FlowableSubscriber<? super T> flowableSubscriber) {
        ObjectHelper.m5573a(flowableSubscriber, "s is null");
        try {
            Subscriber<? super T> a = RxJavaPlugins.m4601a(this, flowableSubscriber);
            ObjectHelper.m5573a(a, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo4536b(a);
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
}
