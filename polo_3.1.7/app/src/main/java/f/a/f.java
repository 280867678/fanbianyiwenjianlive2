package f.a;

import f.a.a0.i;
import f.a.a0.j;
import f.a.b0.e.b.d;
import f.a.b0.e.b.e;
import f.a.b0.e.b.h;
import f.a.f0.b;
import h.b.a;
import h.b.c;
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

/* compiled from: Flowable.java */
/* loaded from: classes2.dex */
public abstract class f<T> implements a<T> {

    /* renamed from: b  reason: collision with root package name */
    public static final int f14517b = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static f<Long> a(long j, long j2, TimeUnit timeUnit) {
        return a(j, j2, timeUnit, b.a());
    }

    public static int e() {
        return f14517b;
    }

    public static <T> f<T> f() {
        return f.a.e0.a.a(e.f14319c);
    }

    public final f<T> b(f.a.a0.e<? super c> eVar) {
        return a(eVar, f.a.b0.b.a.f14268f, f.a.b0.b.a.f14265c);
    }

    public abstract void b(h.b.b<? super T> bVar);

    public final f<T> c() {
        return f.a.e0.a.a(new FlowableOnBackpressureLatest(this));
    }

    public final f.a.y.b d() {
        return a(f.a.b0.b.a.a(), f.a.b0.b.a.f14267e, f.a.b0.b.a.f14265c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    public static f<Long> a(long j, long j2, TimeUnit timeUnit, s sVar) {
        f.a.b0.b.b.a(timeUnit, "unit is null");
        f.a.b0.b.b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new FlowableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, sVar));
    }

    public final <U> f<U> b(Class<U> cls) {
        f.a.b0.b.b.a(cls, "clazz is null");
        return a((j) f.a.b0.b.a.b(cls)).a((Class) cls);
    }

    public final f.a.y.b c(f.a.a0.e<? super T> eVar) {
        return a(eVar, f.a.b0.b.a.f14267e, f.a.b0.b.a.f14265c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    public final f<T> b() {
        return f.a.e0.a.a((f) new FlowableOnBackpressureDrop(this));
    }

    public static f<Long> a(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return a(j, j2, j3, j4, timeUnit, b.a());
    }

    public static f<Long> a(long j, long j2, long j3, long j4, TimeUnit timeUnit, s sVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return f().a(j3, timeUnit, sVar);
        } else {
            long j5 = j + (j2 - 1);
            if (j <= 0 || j5 >= 0) {
                f.a.b0.b.b.a(timeUnit, "unit is null");
                f.a.b0.b.b.a(sVar, "scheduler is null");
                return f.a.e0.a.a(new FlowableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, sVar));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    public static <T> f<T> a(T t) {
        f.a.b0.b.b.a((Object) t, "item is null");
        return f.a.e0.a.a((f) new h(t));
    }

    public final <U> f<U> a(Class<U> cls) {
        f.a.b0.b.b.a(cls, "clazz is null");
        return (f<U>) a((f.a.a0.h) f.a.b0.b.a.a((Class) cls));
    }

    public final f<T> a(long j, TimeUnit timeUnit, s sVar) {
        return a(j, timeUnit, sVar, false);
    }

    public final f<T> a(long j, TimeUnit timeUnit, s sVar, boolean z) {
        f.a.b0.b.b.a(timeUnit, "unit is null");
        f.a.b0.b.b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new f.a.b0.e.b.b(this, Math.max(0L, j), timeUnit, sVar, z));
    }

    public final f<T> a(f.a.a0.a aVar) {
        return a(f.a.b0.b.a.a(), f.a.b0.b.a.a(), aVar, f.a.b0.b.a.f14265c);
    }

    public final f<T> a(f.a.a0.e<? super T> eVar, f.a.a0.e<? super Throwable> eVar2, f.a.a0.a aVar, f.a.a0.a aVar2) {
        f.a.b0.b.b.a(eVar, "onNext is null");
        f.a.b0.b.b.a(eVar2, "onError is null");
        f.a.b0.b.b.a(aVar, "onComplete is null");
        f.a.b0.b.b.a(aVar2, "onAfterTerminate is null");
        return f.a.e0.a.a(new f.a.b0.e.b.c(this, eVar, eVar2, aVar, aVar2));
    }

    public final f<T> a(f.a.a0.e<? super c> eVar, i iVar, f.a.a0.a aVar) {
        f.a.b0.b.b.a(eVar, "onSubscribe is null");
        f.a.b0.b.b.a(iVar, "onRequest is null");
        f.a.b0.b.b.a(aVar, "onCancel is null");
        return f.a.e0.a.a(new d(this, eVar, iVar, aVar));
    }

    public final f<T> a(f.a.a0.e<? super T> eVar) {
        f.a.a0.e<? super Throwable> a2 = f.a.b0.b.a.a();
        f.a.a0.a aVar = f.a.b0.b.a.f14265c;
        return a(eVar, a2, aVar, aVar);
    }

    public final f<T> a(j<? super T> jVar) {
        f.a.b0.b.b.a(jVar, "predicate is null");
        return f.a.e0.a.a(new f.a.b0.e.b.f(this, jVar));
    }

    public final <R> f<R> a(f.a.a0.h<? super T, ? extends R> hVar) {
        f.a.b0.b.b.a(hVar, "mapper is null");
        return f.a.e0.a.a(new f.a.b0.e.b.i(this, hVar));
    }

    public final f<T> a(s sVar) {
        return a(sVar, false, e());
    }

    public final f<T> a(s sVar, boolean z, int i2) {
        f.a.b0.b.b.a(sVar, "scheduler is null");
        f.a.b0.b.b.a(i2, "bufferSize");
        return f.a.e0.a.a(new FlowableObserveOn(this, sVar, z, i2));
    }

    public final f<T> a() {
        return a(e(), false, true);
    }

    public final f<T> a(int i2, boolean z, boolean z2) {
        f.a.b0.b.b.a(i2, "capacity");
        return f.a.e0.a.a(new FlowableOnBackpressureBuffer(this, i2, z2, z, f.a.b0.b.a.f14265c));
    }

    public final f.a.y.b a(f.a.a0.e<? super T> eVar, f.a.a0.e<? super Throwable> eVar2, f.a.a0.a aVar, f.a.a0.e<? super c> eVar3) {
        f.a.b0.b.b.a(eVar, "onNext is null");
        f.a.b0.b.b.a(eVar2, "onError is null");
        f.a.b0.b.b.a(aVar, "onComplete is null");
        f.a.b0.b.b.a(eVar3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(eVar, eVar2, aVar, eVar3);
        a((g) lambdaSubscriber);
        return lambdaSubscriber;
    }

    @Override // h.b.a
    public final void a(h.b.b<? super T> bVar) {
        if (bVar instanceof g) {
            a((g) ((g) bVar));
            return;
        }
        f.a.b0.b.b.a(bVar, "s is null");
        a((g) new StrictSubscriber(bVar));
    }

    public final void a(g<? super T> gVar) {
        f.a.b0.b.b.a(gVar, "s is null");
        try {
            h.b.b<? super T> a2 = f.a.e0.a.a(this, gVar);
            f.a.b0.b.b.a(a2, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            b(a2);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            f.a.z.a.b(th);
            f.a.e0.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final <U> f<T> a(a<U> aVar) {
        f.a.b0.b.b.a(aVar, "other is null");
        return f.a.e0.a.a(new FlowableTakeUntil(this, aVar));
    }
}
