package f.a;

import f.a.a0.h;
import f.a.b0.b.b;
import f.a.b0.e.d.c;
import f.a.b0.e.d.d;
import f.a.b0.e.d.e;
import f.a.b0.e.d.f;
import f.a.b0.e.d.g;
import f.a.b0.e.d.i;
import f.a.b0.e.d.j;
import f.a.b0.e.d.k;
import f.a.b0.e.d.l;
import f.a.b0.e.d.n;
import f.a.b0.e.d.o;
import f.a.b0.e.d.p;
import f.a.b0.e.d.q;
import f.a.b0.e.d.r;
import f.a.b0.e.d.t;
import f.a.b0.e.d.u;
import f.a.b0.e.d.v;
import f.a.b0.e.d.w;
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

/* compiled from: Observable.java */
/* loaded from: classes2.dex */
public abstract class m<T> implements p<T> {

    /* compiled from: Observable.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14552a = new int[BackpressureStrategy.values().length];

        static {
            try {
                f14552a[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14552a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14552a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14552a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T, R> m<R> a(h<? super Object[], ? extends R> hVar, int i2, p<? extends T>... pVarArr) {
        return a(pVarArr, hVar, i2);
    }

    public static <T> m<T> b(p<? extends p<? extends T>> pVar) {
        return a(pVar, j());
    }

    public static m<Long> c(long j, TimeUnit timeUnit, s sVar) {
        b.a(timeUnit, "unit is null");
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new ObservableTimer(Math.max(j, 0L), timeUnit, sVar));
    }

    public static m<Long> d(long j, TimeUnit timeUnit) {
        return a(j, j, timeUnit, f.a.f0.b.a());
    }

    public static m<Long> e(long j, TimeUnit timeUnit) {
        return c(j, timeUnit, f.a.f0.b.a());
    }

    public static int j() {
        return f.e();
    }

    public static <T> m<T> k() {
        return f.a.e0.a.a(f.f14357b);
    }

    public abstract void b(r<? super T> rVar);

    public final f.a.c0.a<T> f() {
        return ObservablePublish.d(this);
    }

    public final m<T> g(h<? super m<Throwable>, ? extends p<?>> hVar) {
        b.a(hVar, "handler is null");
        return f.a.e0.a.a(new ObservableRetryWhen(this, hVar));
    }

    public final i<T> h() {
        return f.a.e0.a.a(new t(this));
    }

    public final t<T> i() {
        return f.a.e0.a.a(new u(this, null));
    }

    public static <T, R> m<R> a(p<? extends T>[] pVarArr, h<? super Object[], ? extends R> hVar, int i2) {
        b.a(pVarArr, "sources is null");
        if (pVarArr.length == 0) {
            return k();
        }
        b.a(hVar, "combiner is null");
        b.a(i2, "bufferSize");
        return f.a.e0.a.a(new ObservableCombineLatest(pVarArr, null, hVar, i2 << 1, false));
    }

    public static <T1, T2, R> m<R> b(p<? extends T1> pVar, p<? extends T2> pVar2, f.a.a0.b<? super T1, ? super T2, ? extends R> bVar) {
        b.a(pVar, "source1 is null");
        b.a(pVar2, "source2 is null");
        return a(f.a.b0.b.a.a((f.a.a0.b) bVar), false, j(), pVar, pVar2);
    }

    public final m<T> d() {
        return f.a.e0.a.a(new f.a.b0.e.d.m(this));
    }

    public final f.a.a e() {
        return f.a.e0.a.a(new n(this));
    }

    public final m<T> f(h<? super m<Object>, ? extends p<?>> hVar) {
        b.a(hVar, "handler is null");
        return f.a.e0.a.a(new ObservableRepeatWhen(this, hVar));
    }

    public final m<T> d(h<? super Throwable, ? extends p<? extends T>> hVar) {
        b.a(hVar, "resumeFunction is null");
        return f.a.e0.a.a(new q(this, hVar, false));
    }

    public final m<T> e(h<? super Throwable, ? extends T> hVar) {
        b.a(hVar, "valueSupplier is null");
        return f.a.e0.a.a(new r(this, hVar));
    }

    public final m<T> g() {
        return f().m();
    }

    public static <T> m<T> c(p<T> pVar) {
        b.a(pVar, "source is null");
        if (pVar instanceof m) {
            return f.a.e0.a.a((m) pVar);
        }
        return f.a.e0.a.a(new l(pVar));
    }

    public final m<T> b(long j, TimeUnit timeUnit) {
        return a(j, timeUnit, f.a.f0.b.a(), false);
    }

    public final m<T> d(long j) {
        if (j >= 0) {
            return f.a.e0.a.a(new w(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    public final t<T> b(long j) {
        if (j >= 0) {
            return f.a.e0.a.a(new e(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public static <T1, T2, R> m<R> a(p<? extends T1> pVar, p<? extends T2> pVar2, f.a.a0.b<? super T1, ? super T2, ? extends R> bVar) {
        b.a(pVar, "source1 is null");
        b.a(pVar2, "source2 is null");
        return a(f.a.b0.b.a.a((f.a.a0.b) bVar), j(), pVar, pVar2);
    }

    public final i<T> b() {
        return a(0L);
    }

    public final t<T> c() {
        return b(0L);
    }

    public final f.a.a b(h<? super T, ? extends c> hVar) {
        return b((h) hVar, false);
    }

    public final <R> m<R> c(h<? super T, ? extends R> hVar) {
        b.a(hVar, "mapper is null");
        return f.a.e0.a.a(new p(this, hVar));
    }

    public final f.a.a b(h<? super T, ? extends c> hVar, boolean z) {
        b.a(hVar, "mapper is null");
        return f.a.e0.a.a(new i(this, hVar, z));
    }

    public static <T1, T2, T3, T4, R> m<R> a(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, f.a.a0.f<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> fVar) {
        b.a(pVar, "source1 is null");
        b.a(pVar2, "source2 is null");
        b.a(pVar3, "source3 is null");
        b.a(pVar4, "source4 is null");
        return a(f.a.b0.b.a.a((f.a.a0.f) fVar), j(), pVar, pVar2, pVar3, pVar4);
    }

    public final m<T> c(long j) {
        if (j <= 0) {
            return f.a.e0.a.a(this);
        }
        return f.a.e0.a.a(new v(this, j));
    }

    public final f.a.y.b b(f.a.a0.e<? super T> eVar) {
        return a(eVar, f.a.b0.b.a.f14267e, f.a.b0.b.a.f14265c, f.a.b0.b.a.a());
    }

    public final m<T> b(s sVar) {
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new ObservableSubscribeOn(this, sVar));
    }

    public final m<T> c(long j, TimeUnit timeUnit) {
        return b(j, timeUnit, f.a.f0.b.a());
    }

    public final m<T> b(long j, TimeUnit timeUnit, s sVar) {
        b.a(timeUnit, "unit is null");
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new ObservableThrottleFirstTimed(this, j, timeUnit, sVar));
    }

    public static <T> m<T> a(p<? extends p<? extends T>> pVar, int i2) {
        b.a(pVar, "sources is null");
        b.a(i2, "prefetch");
        return f.a.e0.a.a(new ObservableConcatMap(pVar, f.a.b0.b.a.b(), i2, ErrorMode.IMMEDIATE));
    }

    public static <T> m<T> a(o<T> oVar) {
        b.a(oVar, "source is null");
        return f.a.e0.a.a(new ObservableCreate(oVar));
    }

    public static <T> m<T> a(Callable<? extends Throwable> callable) {
        b.a(callable, "errorSupplier is null");
        return f.a.e0.a.a(new g(callable));
    }

    public static <T> m<T> a(Throwable th) {
        b.a(th, "exception is null");
        return a((Callable<? extends Throwable>) f.a.b0.b.a.a(th));
    }

    public static <T> m<T> a(T... tArr) {
        b.a(tArr, "items is null");
        if (tArr.length == 0) {
            return k();
        }
        if (tArr.length == 1) {
            return a(tArr[0]);
        }
        return f.a.e0.a.a(new j(tArr));
    }

    public static <T> m<T> a(Iterable<? extends T> iterable) {
        b.a(iterable, "source is null");
        return f.a.e0.a.a(new k(iterable));
    }

    public static m<Long> a(long j, long j2, TimeUnit timeUnit) {
        return a(j, j2, timeUnit, f.a.f0.b.a());
    }

    public static m<Long> a(long j, long j2, TimeUnit timeUnit, s sVar) {
        b.a(timeUnit, "unit is null");
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, sVar));
    }

    public static <T> m<T> a(T t) {
        b.a((Object) t, "item is null");
        return f.a.e0.a.a((m) new o(t));
    }

    public static <T> m<T> a(p<? extends T> pVar, p<? extends T> pVar2) {
        b.a(pVar, "source1 is null");
        b.a(pVar2, "source2 is null");
        return a((Object[]) new p[]{pVar, pVar2}).a(f.a.b0.b.a.b(), false, 2);
    }

    public static <T1, T2, T3, T4, T5, R> m<R> a(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, f.a.a0.g<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> gVar) {
        b.a(pVar, "source1 is null");
        b.a(pVar2, "source2 is null");
        b.a(pVar3, "source3 is null");
        b.a(pVar4, "source4 is null");
        b.a(pVar5, "source5 is null");
        return a(f.a.b0.b.a.a((f.a.a0.g) gVar), false, j(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    public static <T, R> m<R> a(h<? super Object[], ? extends R> hVar, boolean z, int i2, p<? extends T>... pVarArr) {
        if (pVarArr.length == 0) {
            return k();
        }
        b.a(hVar, "zipper is null");
        b.a(i2, "bufferSize");
        return f.a.e0.a.a(new ObservableZip(pVarArr, null, hVar, i2, z));
    }

    public final m<List<T>> a(int i2) {
        return a(i2, i2);
    }

    public final m<List<T>> a(int i2, int i3) {
        return (m<List<T>>) a(i2, i3, ArrayListSupplier.asCallable());
    }

    public final <U extends Collection<? super T>> m<U> a(int i2, int i3, Callable<U> callable) {
        b.a(i2, "count");
        b.a(i3, "skip");
        b.a(callable, "bufferSupplier is null");
        return f.a.e0.a.a(new ObservableBuffer(this, i2, i3, callable));
    }

    public final <R> m<R> a(q<? super T, ? extends R> qVar) {
        b.a(qVar, "composer is null");
        return c(qVar.apply(this));
    }

    public final m<T> a(long j, TimeUnit timeUnit) {
        return a(j, timeUnit, f.a.f0.b.a());
    }

    public final m<T> a(long j, TimeUnit timeUnit, s sVar) {
        b.a(timeUnit, "unit is null");
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new ObservableDebounceTimed(this, j, timeUnit, sVar));
    }

    public final m<T> a(long j, TimeUnit timeUnit, s sVar, boolean z) {
        b.a(timeUnit, "unit is null");
        b.a(sVar, "scheduler is null");
        return f.a.e0.a.a(new f.a.b0.e.d.b(this, j, timeUnit, sVar, z));
    }

    public final m<T> a(f.a.a0.e<? super f.a.y.b> eVar, f.a.a0.a aVar) {
        b.a(eVar, "onSubscribe is null");
        b.a(aVar, "onDispose is null");
        return f.a.e0.a.a(new c(this, eVar, aVar));
    }

    public final m<T> a(f.a.a0.e<? super f.a.y.b> eVar) {
        return a(eVar, f.a.b0.b.a.f14265c);
    }

    public final i<T> a(long j) {
        if (j >= 0) {
            return f.a.e0.a.a(new d(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final m<T> a(f.a.a0.j<? super T> jVar) {
        b.a(jVar, "predicate is null");
        return f.a.e0.a.a(new f.a.b0.e.d.h(this, jVar));
    }

    public final <R> m<R> a(h<? super T, ? extends p<? extends R>> hVar) {
        return a((h) hVar, false);
    }

    public final <R> m<R> a(h<? super T, ? extends p<? extends R>> hVar, boolean z) {
        return a(hVar, z, Integer.MAX_VALUE);
    }

    public final <R> m<R> a(h<? super T, ? extends p<? extends R>> hVar, boolean z, int i2) {
        return a(hVar, z, i2, j());
    }

    public final <R> m<R> a(h<? super T, ? extends p<? extends R>> hVar, boolean z, int i2, int i3) {
        b.a(hVar, "mapper is null");
        b.a(i2, "maxConcurrency");
        b.a(i3, "bufferSize");
        if (!(this instanceof f.a.b0.c.i)) {
            return f.a.e0.a.a(new ObservableFlatMap(this, hVar, z, i2, i3));
        }
        Object call = ((f.a.b0.c.i) this).call();
        if (call == null) {
            return k();
        }
        return ObservableScalarXMap.a(call, hVar);
    }

    public final m<T> a(s sVar) {
        return a(sVar, false, j());
    }

    public final m<T> a(s sVar, boolean z, int i2) {
        b.a(sVar, "scheduler is null");
        b.a(i2, "bufferSize");
        return f.a.e0.a.a(new ObservableObserveOn(this, sVar, z, i2));
    }

    public final f.a.y.b a(f.a.a0.e<? super T> eVar, f.a.a0.e<? super Throwable> eVar2, f.a.a0.a aVar, f.a.a0.e<? super f.a.y.b> eVar3) {
        b.a(eVar, "onNext is null");
        b.a(eVar2, "onError is null");
        b.a(aVar, "onComplete is null");
        b.a(eVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(eVar, eVar2, aVar, eVar3);
        a((r) lambdaObserver);
        return lambdaObserver;
    }

    @Override // f.a.p
    public final void a(r<? super T> rVar) {
        b.a(rVar, "observer is null");
        try {
            r<? super T> a2 = f.a.e0.a.a(this, rVar);
            b.a(a2, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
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

    public final <U> m<T> a(p<U> pVar) {
        b.a(pVar, "other is null");
        return f.a.e0.a.a(new ObservableTakeUntil(this, pVar));
    }

    public final f<T> a(BackpressureStrategy backpressureStrategy) {
        f.a.b0.e.b.g gVar = new f.a.b0.e.b.g(this);
        int i2 = a.f14552a[backpressureStrategy.ordinal()];
        if (i2 == 1) {
            return gVar.b();
        }
        if (i2 == 2) {
            return gVar.c();
        }
        if (i2 == 3) {
            return gVar;
        }
        if (i2 != 4) {
            return gVar.a();
        }
        return f.a.e0.a.a(new FlowableOnBackpressureError(gVar));
    }
}
