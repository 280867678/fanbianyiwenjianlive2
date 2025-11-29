package io.reactivex;

import io.reactivex.annotations.AbstractC17754a;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.C17878f;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.C17889a;
import io.reactivex.internal.operators.completable.C17891aa;
import io.reactivex.internal.operators.completable.C17893b;
import io.reactivex.internal.operators.completable.C17894c;
import io.reactivex.internal.operators.completable.C17896d;
import io.reactivex.internal.operators.completable.C17898e;
import io.reactivex.internal.operators.completable.C17900f;
import io.reactivex.internal.operators.completable.C17901g;
import io.reactivex.internal.operators.completable.C17902h;
import io.reactivex.internal.operators.completable.C17903i;
import io.reactivex.internal.operators.completable.C17904j;
import io.reactivex.internal.operators.completable.C17905k;
import io.reactivex.internal.operators.completable.C17907l;
import io.reactivex.internal.operators.completable.C17909m;
import io.reactivex.internal.operators.completable.C17910n;
import io.reactivex.internal.operators.completable.C17912o;
import io.reactivex.internal.operators.completable.C17913p;
import io.reactivex.internal.operators.completable.C17915q;
import io.reactivex.internal.operators.completable.C17916r;
import io.reactivex.internal.operators.completable.C17918s;
import io.reactivex.internal.operators.completable.C17919t;
import io.reactivex.internal.operators.completable.C17920u;
import io.reactivex.internal.operators.completable.C17922v;
import io.reactivex.internal.operators.completable.C17924w;
import io.reactivex.internal.operators.completable.C17927x;
import io.reactivex.internal.operators.completable.C17931y;
import io.reactivex.internal.operators.completable.C17932z;
import io.reactivex.internal.operators.completable.CompletableCache;
import io.reactivex.internal.operators.completable.CompletableConcat;
import io.reactivex.internal.operators.completable.CompletableConcatArray;
import io.reactivex.internal.operators.completable.CompletableConcatIterable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableMerge;
import io.reactivex.internal.operators.completable.CompletableMergeArray;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTakeUntilCompletable;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.completable.CompletableUsing;
import io.reactivex.internal.operators.maybe.C18171p;
import io.reactivex.internal.operators.maybe.C18181v;
import io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import io.reactivex.internal.operators.mixed.CompletableAndThenPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.p472a.AbstractC17819c;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p468c.AbstractC17771e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17725a implements AbstractC17814g {
    /* renamed from: b */
    protected abstract void mo15648b(AbstractC17785d dVar);

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17385a(AbstractC17814g... gVarArr) {
        C17871a.m16931a(gVarArr, "sources is null");
        if (gVarArr.length == 0) {
            return m17423a();
        }
        if (gVarArr.length == 1) {
            return m17372b(gVarArr[0]);
        }
        return C17793a.m17112a(new C17889a(gVarArr, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17397a(Iterable<? extends AbstractC17814g> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17112a(new C17889a(null, iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17423a() {
        return C17793a.m17112a(C17900f.f56638a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static AbstractC17725a m17365b(AbstractC17814g... gVarArr) {
        C17871a.m16931a(gVarArr, "sources is null");
        if (gVarArr.length == 0) {
            return m17423a();
        }
        if (gVarArr.length == 1) {
            return m17372b(gVarArr[0]);
        }
        return C17793a.m17112a(new CompletableConcatArray(gVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static AbstractC17725a m17370b(Iterable<? extends AbstractC17814g> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17112a(new CompletableConcatIterable(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static AbstractC17725a m17389a(AbstractC20359b<? extends AbstractC17814g> bVar) {
        return m17388a(bVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static AbstractC17725a m17388a(AbstractC20359b<? extends AbstractC17814g> bVar, int i) {
        C17871a.m16931a(bVar, "sources is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17112a(new CompletableConcat(bVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17403a(AbstractC17792e eVar) {
        C17871a.m16931a(eVar, "source is null");
        return C17793a.m17112a(new CompletableCreate(eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17401a(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "source is null");
        if (!(gVar instanceof AbstractC17725a)) {
            return C17793a.m17112a(new C17912o(gVar));
        }
        throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17393a(Callable<? extends AbstractC17814g> callable) {
        C17871a.m16931a(callable, "completableSupplier");
        return C17793a.m17112a(new C17893b(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static AbstractC17725a m17368b(Callable<? extends Throwable> callable) {
        C17871a.m16931a(callable, "errorSupplier is null");
        return C17793a.m17112a(new C17902h(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17394a(Throwable th) {
        C17871a.m16931a(th, "error is null");
        return C17793a.m17112a(new C17901g(th));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17411a(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "run is null");
        return C17793a.m17112a(new C17903i(aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static AbstractC17725a m17354c(Callable<?> callable) {
        C17871a.m16931a(callable, "callable is null");
        return C17793a.m17112a(new C17904j(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17390a(Future<?> future) {
        C17871a.m16931a(future, "future is null");
        return m17411a(Functions.m16973a(future));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17725a m17399a(AbstractC18587w<T> wVar) {
        C17871a.m16931a(wVar, "maybe is null");
        return C17793a.m17112a(new C18181v(wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC17725a m17395a(Runnable runnable) {
        C17871a.m16931a(runnable, "run is null");
        return C17793a.m17112a(new C17909m(runnable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17725a m17415a(AbstractC17740ae<T> aeVar) {
        C17871a.m16931a(aeVar, "observable is null");
        return C17793a.m17112a(new C17905k(aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public static <T> AbstractC17725a m17367b(AbstractC20359b<T> bVar) {
        C17871a.m16931a(bVar, "publisher is null");
        return C17793a.m17112a(new C17907l(bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17725a m17413a(AbstractC17761ao<T> aoVar) {
        C17871a.m16931a(aoVar, "single is null");
        return C17793a.m17112a(new C17910n(aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static AbstractC17725a m17351c(AbstractC17814g... gVarArr) {
        C17871a.m16931a(gVarArr, "sources is null");
        if (gVarArr.length == 0) {
            return m17423a();
        }
        if (gVarArr.length == 1) {
            return m17372b(gVarArr[0]);
        }
        return C17793a.m17112a(new CompletableMergeArray(gVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static AbstractC17725a m17355c(Iterable<? extends AbstractC17814g> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17112a(new CompletableMergeIterable(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public static AbstractC17725a m17353c(AbstractC20359b<? extends AbstractC17814g> bVar) {
        return m17387a(bVar, Integer.MAX_VALUE, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static AbstractC17725a m17366b(AbstractC20359b<? extends AbstractC17814g> bVar, int i) {
        return m17387a(bVar, i, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    private static AbstractC17725a m17387a(AbstractC20359b<? extends AbstractC17814g> bVar, int i, boolean z) {
        C17871a.m16931a(bVar, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17112a(new CompletableMerge(bVar, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static AbstractC17725a m17342d(AbstractC17814g... gVarArr) {
        C17871a.m16931a(gVarArr, "sources is null");
        return C17793a.m17112a(new C17916r(gVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static AbstractC17725a m17345d(Iterable<? extends AbstractC17814g> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17112a(new C17918s(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: d */
    public static AbstractC17725a m17343d(AbstractC20359b<? extends AbstractC17814g> bVar) {
        return m17387a(bVar, Integer.MAX_VALUE, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static AbstractC17725a m17352c(AbstractC20359b<? extends AbstractC17814g> bVar, int i) {
        return m17387a(bVar, i, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static AbstractC17725a m17384b() {
        return C17793a.m17112a(C17919t.f56663a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC17725a m17420a(long j, TimeUnit timeUnit) {
        return m17419a(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC17725a m17419a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new CompletableTimer(j, timeUnit, ahVar));
    }

    /* renamed from: b */
    private static NullPointerException m17369b(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <R> AbstractC17725a m17392a(Callable<R> callable, AbstractC17774h<? super R, ? extends AbstractC17814g> hVar, AbstractC17773g<? super R> gVar) {
        return m17391a((Callable) callable, (AbstractC17774h) hVar, (AbstractC17773g) gVar, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <R> AbstractC17725a m17391a(Callable<R> callable, AbstractC17774h<? super R, ? extends AbstractC17814g> hVar, AbstractC17773g<? super R> gVar, boolean z) {
        C17871a.m16931a(callable, "resourceSupplier is null");
        C17871a.m16931a(hVar, "completableFunction is null");
        C17871a.m16931a(gVar, "disposer is null");
        return C17793a.m17112a(new CompletableUsing(callable, hVar, gVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static AbstractC17725a m17372b(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "source is null");
        if (gVar instanceof AbstractC17725a) {
            return C17793a.m17112a((AbstractC17725a) gVar);
        }
        return C17793a.m17112a(new C17912o(gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17725a m17356c(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17385a(this, gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <T> AbstractC18590z<T> m17379b(AbstractC17740ae<T> aeVar) {
        C17871a.m16931a(aeVar, "next is null");
        return C17793a.m17093a(new CompletableAndThenObservable(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final <T> AbstractC18536j<T> m17337e(AbstractC20359b<T> bVar) {
        C17871a.m16931a(bVar, "next is null");
        return C17793a.m17098a(new CompletableAndThenPublisher(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <T> AbstractC17748ai<T> m17377b(AbstractC17761ao<T> aoVar) {
        C17871a.m16931a(aoVar, "next is null");
        return C17793a.m17109a(new SingleDelayWithCompletable(aoVar, this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <T> AbstractC18571q<T> m17371b(AbstractC18587w<T> wVar) {
        C17871a.m16931a(wVar, "next is null");
        return C17793a.m17095a(new MaybeDelayWithCompletable(wVar, this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17725a m17346d(AbstractC17814g gVar) {
        return m17338e(gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final <R> R m17412a(@AbstractC17758e AbstractC17763b<? extends R> bVar) {
        return (R) ((AbstractC17763b) C17871a.m16931a(bVar, "converter is null")).m17162a(this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final void m17364c() {
        C17878f fVar = new C17878f();
        mo16999a((AbstractC17785d) fVar);
        fVar.m16920b();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final boolean m17382b(long j, TimeUnit timeUnit) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17878f fVar = new C17878f();
        mo16999a((AbstractC17785d) fVar);
        return fVar.m16919b(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final Throwable m17350d() {
        C17878f fVar = new C17878f();
        mo16999a((AbstractC17785d) fVar);
        return fVar.m16918c();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final Throwable m17363c(long j, TimeUnit timeUnit) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17878f fVar = new C17878f();
        mo16999a((AbstractC17785d) fVar);
        return fVar.m16922a(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17725a m17341e() {
        return C17793a.m17112a(new CompletableCache(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17400a(AbstractC17815h hVar) {
        return m17372b(((AbstractC17815h) C17871a.m16931a(hVar, "transformer is null")).apply(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17725a m17338e(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17365b(this, gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: d */
    public final AbstractC17725a m17349d(long j, TimeUnit timeUnit) {
        return m17417a(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC17725a m17381b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17417a(j, timeUnit, ahVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17725a m17417a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new CompletableDelay(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17725a m17376b(AbstractC17767a aVar) {
        return m17406a(Functions.m16971b(), Functions.m16971b(), aVar, Functions.f56466c, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17725a m17360c(AbstractC17767a aVar) {
        return m17406a(Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.f56466c, aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17407a(AbstractC17773g<? super Throwable> gVar) {
        return m17406a(Functions.m16971b(), gVar, Functions.f56466c, Functions.f56466c, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17725a m17375b(AbstractC17773g<? super Throwable> gVar) {
        C17871a.m16931a(gVar, "onEvent is null");
        return C17793a.m17112a(new C17898e(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    private AbstractC17725a m17406a(AbstractC17773g<? super AbstractC17789b> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2, AbstractC17767a aVar3, AbstractC17767a aVar4) {
        C17871a.m16931a(gVar, "onSubscribe is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16931a(aVar2, "onTerminate is null");
        C17871a.m16931a(aVar3, "onAfterTerminate is null");
        C17871a.m16931a(aVar4, "onDispose is null");
        return C17793a.m17112a(new C17922v(this, gVar, gVar2, aVar, aVar2, aVar3, aVar4));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17725a m17359c(AbstractC17773g<? super AbstractC17789b> gVar) {
        return m17406a(gVar, Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17725a m17348d(AbstractC17767a aVar) {
        return m17406a(Functions.m16971b(), Functions.m16971b(), Functions.f56466c, aVar, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17725a m17339e(AbstractC17767a aVar) {
        return m17406a(Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, aVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC17725a m17335f(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return C17793a.m17112a(new CompletableDoFinally(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17402a(AbstractC17798f fVar) {
        C17871a.m16931a(fVar, "onLift is null");
        return C17793a.m17112a(new C17915q(this, fVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC17725a m17334f(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17351c(this, gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17725a m17414a(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new CompletableObserveOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC17725a m17336f() {
        return m17404a(Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17404a(AbstractC17784r<? super Throwable> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17112a(new C17920u(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17405a(AbstractC17774h<? super Throwable, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "errorMapper is null");
        return C17793a.m17112a(new C17924w(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: g */
    public final AbstractC17725a m17332g() {
        return C17793a.m17112a(new C17894c(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC17725a m17329h() {
        return m17367b(m17324l().m16510E());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17422a(long j) {
        return m17367b(m17324l().m16196d(j));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17408a(AbstractC17771e eVar) {
        return m17367b(m17324l().m16436a(eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17725a m17374b(AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> hVar) {
        return m17367b(m17324l().m16024y(hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC17725a m17327i() {
        return m17367b(m17324l().m16506G());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17725a m17409a(AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        return m17367b(m17324l().m16288b(dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17725a m17383b(long j) {
        return m17367b(m17324l().m16170e(j));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC17725a m17421a(long j, AbstractC17784r<? super Throwable> rVar) {
        return m17367b(m17324l().m16462a(j, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17725a m17373b(AbstractC17784r<? super Throwable> rVar) {
        return m17367b(m17324l().m16158e(rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17725a m17358c(AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> hVar) {
        return m17367b(m17324l().m16517A(hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17725a m17330g(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17365b(gVar, this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <T> AbstractC18590z<T> m17398a(AbstractC18590z<T> zVar) {
        C17871a.m16931a(zVar, "other is null");
        return zVar.m15114l((AbstractC17740ae) m17322n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <T> AbstractC18536j<T> m17333f(AbstractC20359b<T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m17324l().m16039s(bVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC17725a m17326j() {
        return C17793a.m17112a(new C17913p(this));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final AbstractC17789b m17325k() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        mo16999a((AbstractC17785d) emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @Override // io.reactivex.AbstractC17814g
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final void mo16999a(AbstractC17785d dVar) {
        C17871a.m16931a(dVar, "s is null");
        try {
            mo15648b(C17793a.m17111a(this, dVar));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
            throw m17369b(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <E extends AbstractC17785d> E m17357c(E e) {
        mo16999a((AbstractC17785d) e);
        return e;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m17410a(AbstractC17767a aVar, AbstractC17773g<? super Throwable> gVar) {
        C17871a.m16931a(gVar, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(gVar, aVar);
        mo16999a((AbstractC17785d) callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17789b m17331g(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(aVar);
        mo16999a((AbstractC17785d) callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC17725a m17378b(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new CompletableSubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: h */
    public final AbstractC17725a m17328h(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17112a(new CompletableTakeUntilCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: e */
    public final AbstractC17725a m17340e(long j, TimeUnit timeUnit) {
        return m17380b(j, timeUnit, C17800b.m17022a(), null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC17725a m17416a(long j, TimeUnit timeUnit, AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17380b(j, timeUnit, C17800b.m17022a(), gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC17725a m17362c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17380b(j, timeUnit, ahVar, null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17725a m17418a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17380b(j, timeUnit, ahVar, gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    private AbstractC17725a m17380b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17814g gVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new C17927x(this, j, timeUnit, ahVar, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <U> U m17347d(AbstractC17774h<? super AbstractC17725a, U> hVar) {
        try {
            return (U) ((AbstractC17774h) C17871a.m16931a(hVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final <T> AbstractC18536j<T> m17324l() {
        if (this instanceof AbstractC17818b) {
            return ((AbstractC17818b) this).mo16805M_();
        }
        return C17793a.m17098a(new C17931y(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final <T> AbstractC18571q<T> m17323m() {
        if (this instanceof AbstractC17819c) {
            return ((AbstractC17819c) this).mo16794Q_();
        }
        return C17793a.m17095a(new C18171p(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: n */
    public final <T> AbstractC18590z<T> m17322n() {
        if (this instanceof AbstractC17820d) {
            return ((AbstractC17820d) this).mo16682R_();
        }
        return C17793a.m17093a(new C17932z(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <T> AbstractC17748ai<T> m17344d(Callable<? extends T> callable) {
        C17871a.m16931a(callable, "completionValueSupplier is null");
        return C17793a.m17109a(new C17891aa(this, callable, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <T> AbstractC17748ai<T> m17396a(T t) {
        C17871a.m16931a((Object) t, "completionValue is null");
        return C17793a.m17109a(new C17891aa(this, null, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC17725a m17361c(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17112a(new C17896d(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final TestObserver<Void> m17321o() {
        TestObserver<Void> testObserver = new TestObserver<>();
        mo16999a((AbstractC17785d) testObserver);
        return testObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final TestObserver<Void> m17386a(boolean z) {
        TestObserver<Void> testObserver = new TestObserver<>();
        if (z) {
            testObserver.m15955z();
        }
        mo16999a((AbstractC17785d) testObserver);
        return testObserver;
    }
}
