package io1.reactivex;

import io.reactivex.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import java.util.concurrent.TimeUnit;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.functions.LongConsumer;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p489e.p491b.FlowableDelay;
import io1.reactivex.p484b0.p489e.p491b.FlowableDoOnEach;
import io1.reactivex.p484b0.p489e.p491b.FlowableDoOnLifecycle;
import io1.reactivex.p484b0.p489e.p491b.FlowableEmpty;
import io1.reactivex.p484b0.p489e.p491b.FlowableFilter;
import io1.reactivex.p484b0.p489e.p491b.FlowableJust;
import io1.reactivex.p484b0.p489e.p491b.FlowableMap;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;
import org1.p534b.Publisher;
import org1.p534b.Subscriber;

/* renamed from: f.a.f */
/* loaded from: classes2.dex */
public abstract class Flowable<T> implements Publisher<T> {

    /* renamed from: b */
    public static final int f20796b = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* renamed from: a */
    public static Flowable<Long> m575a(long j, long j2, TimeUnit timeUnit) {
        return m574a(j, j2, timeUnit, Schedulers.m550a());
    }

    /* renamed from: e */
    public static int m552e() {
        return f20796b;
    }

    /* renamed from: f */
    public static <T> Flowable<T> m551f() {
        return RxJavaPlugins.m598a(FlowableEmpty.f20584c);
    }

    /* renamed from: b */
    public final Flowable<T> m557b(Consumer<? super AbstractC6273c> eVar) {
        return m567a(eVar, Functions.f20531f, Functions.f20528c);
    }

    /* renamed from: b */
    public abstract void mo106b(Subscriber<? super T> bVar);

    /* renamed from: c */
    public final Flowable<T> m555c() {
        return RxJavaPlugins.m598a(new FlowableOnBackpressureLatest(this));
    }

    /* renamed from: d */
    public final Disposable m553d() {
        return m568a(Functions.m713a(), Functions.f20530e, Functions.f20528c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    /* renamed from: a */
    public static Flowable<Long> m574a(long j, long j2, TimeUnit timeUnit, AbstractC6211s sVar) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m598a(new FlowableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, sVar));
    }

    /* renamed from: b */
    public final <U> Flowable<U> m556b(Class<U> cls) {
        ObjectHelper.m694a(cls, "clazz is null");
        return m565a((AbstractC6140j) Functions.m706b(cls)).m560a((Class) cls);
    }

    /* renamed from: c */
    public final Disposable m554c(Consumer<? super T> eVar) {
        return m568a(eVar, Functions.f20530e, Functions.f20528c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    /* renamed from: b */
    public final Flowable<T> m558b() {
        return RxJavaPlugins.m598a((Flowable) new FlowableOnBackpressureDrop(this));
    }

    /* renamed from: a */
    public static Flowable<Long> m577a(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return m576a(j, j2, j3, j4, timeUnit, Schedulers.m550a());
    }

    /* renamed from: a */
    public static Flowable<Long> m576a(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC6211s sVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return m551f().m573a(j3, timeUnit, sVar);
        } else {
            long j5 = j + (j2 - 1);
            if (j <= 0 || j5 >= 0) {
                ObjectHelper.m694a(timeUnit, "unit is null");
                ObjectHelper.m694a(sVar, "scheduler is null");
                return RxJavaPlugins.m598a(new FlowableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, sVar));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    /* renamed from: a */
    public static <T> Flowable<T> m559a(T t) {
        ObjectHelper.m694a((Object) t, "item is null");
        return RxJavaPlugins.m598a((Flowable) new FlowableJust(t));
    }

    /* renamed from: a */
    public final <U> Flowable<U> m560a(Class<U> cls) {
        ObjectHelper.m694a(cls, "clazz is null");
        return (Flowable<U>) m566a((Function) Functions.m709a((Class) cls));
    }

    /* renamed from: a */
    public final Flowable<T> m573a(long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        return m572a(j, timeUnit, sVar, false);
    }

    /* renamed from: a */
    public final Flowable<T> m572a(long j, TimeUnit timeUnit, AbstractC6211s sVar, boolean z) {
        ObjectHelper.m694a(timeUnit, "unit is null");
        ObjectHelper.m694a(sVar, "scheduler is null");
        return RxJavaPlugins.m598a(new FlowableDelay(this, Math.max(0L, j), timeUnit, sVar, z));
    }

    /* renamed from: a */
    public final Flowable<T> m571a(Action aVar) {
        return m569a(Functions.m713a(), Functions.m713a(), aVar, Functions.f20528c);
    }

    /* renamed from: a */
    public final Flowable<T> m569a(Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Action aVar2) {
        ObjectHelper.m694a(eVar, "onNext is null");
        ObjectHelper.m694a(eVar2, "onError is null");
        ObjectHelper.m694a(aVar, "onComplete is null");
        ObjectHelper.m694a(aVar2, "onAfterTerminate is null");
        return RxJavaPlugins.m598a(new FlowableDoOnEach(this, eVar, eVar2, aVar, aVar2));
    }

    /* renamed from: a */
    public final Flowable<T> m567a(Consumer<? super AbstractC6273c> eVar, LongConsumer iVar, Action aVar) {
        ObjectHelper.m694a(eVar, "onSubscribe is null");
        ObjectHelper.m694a(iVar, "onRequest is null");
        ObjectHelper.m694a(aVar, "onCancel is null");
        return RxJavaPlugins.m598a(new FlowableDoOnLifecycle(this, eVar, iVar, aVar));
    }

    /* renamed from: a */
    public final Flowable<T> m570a(Consumer<? super T> eVar) {
        Consumer<? super Throwable> a = Functions.m713a();
        Action aVar = Functions.f20528c;
        return m569a(eVar, a, aVar, aVar);
    }

    /* renamed from: a */
    public final Flowable<T> m565a(AbstractC6140j<? super T> jVar) {
        ObjectHelper.m694a(jVar, "predicate is null");
        return RxJavaPlugins.m598a(new FlowableFilter(this, jVar));
    }

    /* renamed from: a */
    public final <R> Flowable<R> m566a(Function<? super T, ? extends R> hVar) {
        ObjectHelper.m694a(hVar, "mapper is null");
        return RxJavaPlugins.m598a(new FlowableMap(this, hVar));
    }

    /* renamed from: a */
    public final Flowable<T> m563a(AbstractC6211s sVar) {
        return m562a(sVar, false, m552e());
    }

    /* renamed from: a */
    public final Flowable<T> m562a(AbstractC6211s sVar, boolean z, int i) {
        ObjectHelper.m694a(sVar, "scheduler is null");
        ObjectHelper.m697a(i, "bufferSize");
        return RxJavaPlugins.m598a(new FlowableObserveOn(this, sVar, z, i));
    }

    /* renamed from: a */
    public final Flowable<T> m579a() {
        return m578a(m552e(), false, true);
    }

    /* renamed from: a */
    public final Flowable<T> m578a(int i, boolean z, boolean z2) {
        ObjectHelper.m697a(i, "capacity");
        return RxJavaPlugins.m598a(new FlowableOnBackpressureBuffer(this, i, z2, z, Functions.f20528c));
    }

    /* renamed from: a */
    public final Disposable m568a(Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Consumer<? super AbstractC6273c> eVar3) {
        ObjectHelper.m694a(eVar, "onNext is null");
        ObjectHelper.m694a(eVar2, "onError is null");
        ObjectHelper.m694a(aVar, "onComplete is null");
        ObjectHelper.m694a(eVar3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(eVar, eVar2, aVar, eVar3);
        m564a((FlowableSubscriber) lambdaSubscriber);
        return lambdaSubscriber;
    }

    @Override // p522h.p534b.Publisher
    /* renamed from: a */
    public final void mo158a(Subscriber<? super T> bVar) {
        if (bVar instanceof FlowableSubscriber) {
            m564a((FlowableSubscriber) ((FlowableSubscriber) bVar));
            return;
        }
        ObjectHelper.m694a(bVar, "s is null");
        m564a((FlowableSubscriber) new StrictSubscriber(bVar));
    }

    /* renamed from: a */
    public final void m564a(FlowableSubscriber<? super T> gVar) {
        ObjectHelper.m694a(gVar, "s is null");
        try {
            Subscriber<? super T> a = RxJavaPlugins.m597a(this, gVar);
            ObjectHelper.m694a(a, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo106b(a);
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
    public final <U> Flowable<T> m561a(Publisher<U> aVar) {
        ObjectHelper.m694a(aVar, "other is null");
        return RxJavaPlugins.m598a(new FlowableTakeUntil(this, aVar));
    }
}
