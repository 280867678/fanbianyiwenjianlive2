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
import io.reactivex.internal.operators.flowable.C17993ae;
import io.reactivex.internal.operators.flowable.C18089n;
import io.reactivex.internal.operators.maybe.C18135aa;
import io.reactivex.internal.operators.maybe.C18137ab;
import io.reactivex.internal.operators.maybe.C18138ac;
import io.reactivex.internal.operators.maybe.C18140ad;
import io.reactivex.internal.operators.maybe.C18142ae;
import io.reactivex.internal.operators.maybe.C18144af;
import io.reactivex.internal.operators.maybe.C18146ag;
import io.reactivex.internal.operators.maybe.C18147ah;
import io.reactivex.internal.operators.maybe.C18149b;
import io.reactivex.internal.operators.maybe.C18151c;
import io.reactivex.internal.operators.maybe.C18153d;
import io.reactivex.internal.operators.maybe.C18154e;
import io.reactivex.internal.operators.maybe.C18156f;
import io.reactivex.internal.operators.maybe.C18158g;
import io.reactivex.internal.operators.maybe.C18160h;
import io.reactivex.internal.operators.maybe.C18161i;
import io.reactivex.internal.operators.maybe.C18162j;
import io.reactivex.internal.operators.maybe.C18163k;
import io.reactivex.internal.operators.maybe.C18167m;
import io.reactivex.internal.operators.maybe.C18171p;
import io.reactivex.internal.operators.maybe.C18173q;
import io.reactivex.internal.operators.maybe.C18175s;
import io.reactivex.internal.operators.maybe.C18177t;
import io.reactivex.internal.operators.maybe.C18181v;
import io.reactivex.internal.operators.maybe.C18185x;
import io.reactivex.internal.operators.maybe.C18187y;
import io.reactivex.internal.operators.maybe.C18188z;
import io.reactivex.internal.operators.maybe.CallableC18169n;
import io.reactivex.internal.operators.maybe.CallableC18170o;
import io.reactivex.internal.operators.maybe.CallableC18174r;
import io.reactivex.internal.operators.maybe.MaybeAmb;
import io.reactivex.internal.operators.maybe.MaybeCache;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeConcatArray;
import io.reactivex.internal.operators.maybe.MaybeConcatArrayDelayError;
import io.reactivex.internal.operators.maybe.MaybeConcatIterable;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDelay;
import io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.internal.operators.maybe.MaybeEqualSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapBiSelector;
import io.reactivex.internal.operators.maybe.MaybeFlatMapCompletable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapNotification;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import io.reactivex.internal.operators.maybe.MaybeMergeArray;
import io.reactivex.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimeoutPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimer;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.MaybeUnsubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeUsing;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.internal.operators.mixed.MaybeFlatMapObservable;
import io.reactivex.internal.operators.mixed.MaybeFlatMapPublisher;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p468c.AbstractC17771e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17775i;
import io.reactivex.p468c.AbstractC17776j;
import io.reactivex.p468c.AbstractC17777k;
import io.reactivex.p468c.AbstractC17778l;
import io.reactivex.p468c.AbstractC17779m;
import io.reactivex.p468c.AbstractC17780n;
import io.reactivex.p468c.AbstractC17781o;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.q */
/* loaded from: classes3.dex */
public abstract class AbstractC18571q<T> implements AbstractC18587w<T> {
    /* renamed from: b */
    protected abstract void mo15638b(AbstractC18584t<? super T> tVar);

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15770a(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17095a(new MaybeAmb(null, iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15756a(AbstractC18587w<? extends T>... wVarArr) {
        if (wVarArr.length == 0) {
            return m15811a();
        }
        if (wVarArr.length == 1) {
            return m15724c((AbstractC18587w) wVarArr[0]);
        }
        return C17793a.m17095a(new MaybeAmb(wVarArr, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15739b(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17098a(new MaybeConcatIterable(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m15784a(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        return m15734b(wVar, wVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m15781a(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        return m15734b(wVar, wVar2, wVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m15779a(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3, AbstractC18587w<? extends T> wVar4) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        return m15734b(wVar, wVar2, wVar3, wVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m15760a(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar) {
        return m15759a(bVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m15759a(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar, int i) {
        C17871a.m16931a(bVar, "sources is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new C18089n(bVar, MaybeToPublisher.instance(), i, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15734b(AbstractC18587w<? extends T>... wVarArr) {
        C17871a.m16931a(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return AbstractC18536j.m16306b();
        }
        if (wVarArr.length == 1) {
            return C17793a.m17098a(new MaybeToFlowable(wVarArr[0]));
        }
        return C17793a.m17098a(new MaybeConcatArray(wVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15715c(AbstractC18587w<? extends T>... wVarArr) {
        if (wVarArr.length == 0) {
            return AbstractC18536j.m16306b();
        }
        if (wVarArr.length == 1) {
            return C17793a.m17098a(new MaybeToFlowable(wVarArr[0]));
        }
        return C17793a.m17098a(new MaybeConcatArrayDelayError(wVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m15703d(AbstractC18587w<? extends T>... wVarArr) {
        return AbstractC18536j.m16310a((Object[]) wVarArr).m16162e(MaybeToPublisher.instance());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15720c(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return AbstractC18536j.m16157e((Iterable) iterable).m16186d(MaybeToPublisher.instance());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15736b(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar) {
        return AbstractC18536j.m16177d((AbstractC20359b) bVar).m16186d(MaybeToPublisher.instance());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m15706d(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        return AbstractC18536j.m16157e((Iterable) iterable).m16162e(MaybeToPublisher.instance());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15717c(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar) {
        return AbstractC18536j.m16177d((AbstractC20359b) bVar).m16162e(MaybeToPublisher.instance());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15788a(AbstractC18585u<T> uVar) {
        C17871a.m16931a(uVar, "onSubscribe is null");
        return C17793a.m17095a(new MaybeCreate(uVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15765a(Callable<? extends AbstractC18587w<? extends T>> callable) {
        C17871a.m16931a(callable, "maybeSupplier is null");
        return C17793a.m17095a(new C18153d(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15811a() {
        return C17793a.m17095a((AbstractC18571q) C18160h.f57620a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15766a(Throwable th) {
        C17871a.m16931a(th, "exception is null");
        return C17793a.m17095a(new C18161i(th));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18571q<T> m15737b(Callable<? extends Throwable> callable) {
        C17871a.m16931a(callable, "errorSupplier is null");
        return C17793a.m17095a(new C18162j(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15802a(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "run is null");
        return C17793a.m17095a((AbstractC18571q) new CallableC18169n(aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15790a(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "completableSource is null");
        return C17793a.m17095a(new C18171p(gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15803a(AbstractC17761ao<T> aoVar) {
        C17871a.m16931a(aoVar, "singleSource is null");
        return C17793a.m17095a(new C18175s(aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18571q<T> m15718c(@AbstractC17758e Callable<? extends T> callable) {
        C17871a.m16931a(callable, "callable is null");
        return C17793a.m17095a((AbstractC18571q) new CallableC18170o(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15762a(Future<? extends T> future) {
        C17871a.m16931a(future, "future is null");
        return C17793a.m17095a(new C18173q(future, 0L, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15761a(Future<? extends T> future, long j, TimeUnit timeUnit) {
        C17871a.m16931a(future, "future is null");
        C17871a.m16931a(timeUnit, "unit is null");
        return C17793a.m17095a(new C18173q(future, j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15767a(Runnable runnable) {
        C17871a.m16931a(runnable, "run is null");
        return C17793a.m17095a((AbstractC18571q) new CallableC18174r(runnable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15768a(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return C17793a.m17095a((AbstractC18571q) new C18187y(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m15696e(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        return m15704d((AbstractC20359b) AbstractC18536j.m16157e((Iterable) iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m15704d(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar) {
        return m15735b(bVar, Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15735b(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar, int i) {
        C17871a.m16931a(bVar, "source is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17098a(new C17993ae(bVar, MaybeToPublisher.instance(), false, i, 1));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m15786a(AbstractC18587w<? extends AbstractC18587w<? extends T>> wVar) {
        C17871a.m16931a(wVar, "source is null");
        return C17793a.m17095a(new MaybeFlatten(wVar, Functions.m16992a()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15743b(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        return m15693e(wVar, wVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15742b(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        return m15693e(wVar, wVar2, wVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m15741b(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3, AbstractC18587w<? extends T> wVar4) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        return m15693e(wVar, wVar2, wVar3, wVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m15693e(AbstractC18587w<? extends T>... wVarArr) {
        C17871a.m16931a(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return AbstractC18536j.m16306b();
        }
        if (wVarArr.length == 1) {
            return C17793a.m17098a(new MaybeToFlowable(wVarArr[0]));
        }
        return C17793a.m17098a(new MaybeMergeArray(wVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public static <T> AbstractC18536j<T> m15686f(AbstractC18587w<? extends T>... wVarArr) {
        if (wVarArr.length == 0) {
            return AbstractC18536j.m16306b();
        }
        return AbstractC18536j.m16310a((Object[]) wVarArr).m16183d(MaybeToPublisher.instance(), true, wVarArr.length);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public static <T> AbstractC18536j<T> m15689f(Iterable<? extends AbstractC18587w<? extends T>> iterable) {
        return AbstractC18536j.m16157e((Iterable) iterable).m16160e(MaybeToPublisher.instance(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m15694e(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar) {
        return m15716c(bVar, Integer.MAX_VALUE);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15716c(AbstractC20359b<? extends AbstractC18587w<? extends T>> bVar, int i) {
        C17871a.m16931a(bVar, "source is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17098a(new C17993ae(bVar, MaybeToPublisher.instance(), true, i, 1));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15723c(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        return m15686f(wVar, wVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15722c(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        return m15686f(wVar, wVar2, wVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m15721c(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC18587w<? extends T> wVar3, AbstractC18587w<? extends T> wVar4) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        return m15686f(wVar, wVar2, wVar3, wVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18571q<T> m15755b() {
        return C17793a.m17095a(C18137ab.f57575a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC17748ai<Boolean> m15707d(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2) {
        return m15782a(wVar, wVar2, C17871a.m16938a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m15782a(AbstractC18587w<? extends T> wVar, AbstractC18587w<? extends T> wVar2, AbstractC17770d<? super T, ? super T> dVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(dVar, "isEqual is null");
        return C17793a.m17109a(new MaybeEqualSingle(wVar, wVar2, dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC18571q<Long> m15808a(long j, TimeUnit timeUnit) {
        return m15807a(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC18571q<Long> m15807a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17095a(new MaybeTimer(Math.max(0L, j), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18571q<T> m15744b(AbstractC18587w<T> wVar) {
        if (!(wVar instanceof AbstractC18571q)) {
            C17871a.m16931a(wVar, "onSubscribe is null");
            return C17793a.m17095a(new C18146ag(wVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, D> AbstractC18571q<T> m15764a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC18587w<? extends T>> hVar, AbstractC17773g<? super D> gVar) {
        return m15763a((Callable) callable, (AbstractC17774h) hVar, (AbstractC17773g) gVar, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, D> AbstractC18571q<T> m15763a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC18587w<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        C17871a.m16931a(callable, "resourceSupplier is null");
        C17871a.m16931a(hVar, "sourceSupplier is null");
        C17871a.m16931a(gVar, "disposer is null");
        return C17793a.m17095a(new MaybeUsing(callable, hVar, gVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18571q<T> m15724c(AbstractC18587w<T> wVar) {
        if (wVar instanceof AbstractC18571q) {
            return C17793a.m17095a((AbstractC18571q) wVar);
        }
        C17871a.m16931a(wVar, "onSubscribe is null");
        return C17793a.m17095a(new C18146ag(wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18571q<R> m15769a(Iterable<? extends AbstractC18587w<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17095a(new C18147ah(iterable, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18571q<R> m15783a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        return m15792a(Functions.m16989a((AbstractC17769c) cVar), wVar, wVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, R> AbstractC18571q<R> m15780a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        return m15792a(Functions.m16983a((AbstractC17775i) iVar), wVar, wVar2, wVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, R> AbstractC18571q<R> m15778a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        return m15792a(Functions.m16982a((AbstractC17776j) jVar), wVar, wVar2, wVar3, wVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> AbstractC18571q<R> m15777a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC18587w<? extends T5> wVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        C17871a.m16931a(wVar5, "source5 is null");
        return m15792a(Functions.m16981a((AbstractC17777k) kVar), wVar, wVar2, wVar3, wVar4, wVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC18571q<R> m15776a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC18587w<? extends T5> wVar5, AbstractC18587w<? extends T6> wVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        C17871a.m16931a(wVar5, "source5 is null");
        C17871a.m16931a(wVar6, "source6 is null");
        return m15792a(Functions.m16980a((AbstractC17778l) lVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC18571q<R> m15775a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC18587w<? extends T5> wVar5, AbstractC18587w<? extends T6> wVar6, AbstractC18587w<? extends T7> wVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        C17871a.m16931a(wVar5, "source5 is null");
        C17871a.m16931a(wVar6, "source6 is null");
        C17871a.m16931a(wVar7, "source7 is null");
        return m15792a(Functions.m16979a((AbstractC17779m) mVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC18571q<R> m15774a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC18587w<? extends T5> wVar5, AbstractC18587w<? extends T6> wVar6, AbstractC18587w<? extends T7> wVar7, AbstractC18587w<? extends T8> wVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        C17871a.m16931a(wVar5, "source5 is null");
        C17871a.m16931a(wVar6, "source6 is null");
        C17871a.m16931a(wVar7, "source7 is null");
        C17871a.m16931a(wVar8, "source8 is null");
        return m15792a(Functions.m16978a((AbstractC17780n) nVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC18571q<R> m15773a(AbstractC18587w<? extends T1> wVar, AbstractC18587w<? extends T2> wVar2, AbstractC18587w<? extends T3> wVar3, AbstractC18587w<? extends T4> wVar4, AbstractC18587w<? extends T5> wVar5, AbstractC18587w<? extends T6> wVar6, AbstractC18587w<? extends T7> wVar7, AbstractC18587w<? extends T8> wVar8, AbstractC18587w<? extends T9> wVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(wVar, "source1 is null");
        C17871a.m16931a(wVar2, "source2 is null");
        C17871a.m16931a(wVar3, "source3 is null");
        C17871a.m16931a(wVar4, "source4 is null");
        C17871a.m16931a(wVar5, "source5 is null");
        C17871a.m16931a(wVar6, "source6 is null");
        C17871a.m16931a(wVar7, "source7 is null");
        C17871a.m16931a(wVar8, "source8 is null");
        C17871a.m16931a(wVar9, "source9 is null");
        return m15792a(Functions.m16977a((AbstractC17781o) oVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8, wVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18571q<R> m15792a(AbstractC17774h<? super Object[], ? extends R> hVar, AbstractC18587w<? extends T>... wVarArr) {
        C17871a.m16931a(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return m15811a();
        }
        C17871a.m16931a(hVar, "zipper is null");
        return C17793a.m17095a(new MaybeZipArray(wVarArr, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18571q<T> m15708d(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return m15756a(this, wVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final <R> R m15789a(@AbstractC17758e AbstractC18572r<T, ? extends R> rVar) {
        return (R) ((AbstractC18572r) C17871a.m16931a(rVar, "converter is null")).m15657a(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final T m15733c() {
        C17878f fVar = new C17878f();
        mo15538a((AbstractC18584t) fVar);
        return (T) fVar.m16920b();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final T m15738b(T t) {
        C17871a.m16931a((Object) t, "defaultValue is null");
        C17878f fVar = new C17878f();
        mo15538a((AbstractC18584t) fVar);
        return (T) fVar.m16921a(t);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18571q<T> m15714d() {
        return C17793a.m17095a(new MaybeCache(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U> AbstractC18571q<U> m15771a(Class<? extends U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return (AbstractC18571q<U>) m15672j(Functions.m16976a((Class) cls));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18571q<R> m15772a(AbstractC18588x<? super T, ? extends R> xVar) {
        return m15724c(((AbstractC18588x) C17871a.m16931a(xVar, "transformer is null")).apply(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18571q<R> m15795a(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17095a(new MaybeFlatten(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m15698e(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return m15784a(this, wVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17748ai<Boolean> m15719c(Object obj) {
        C17871a.m16931a(obj, "item is null");
        return C17793a.m17109a(new C18149b(this, obj));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17748ai<Long> m15702e() {
        return C17793a.m17109a(new C18151c(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18571q<T> m15705d(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m15675i(m15768a(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: b */
    public final AbstractC18571q<T> m15753b(long j, TimeUnit timeUnit) {
        return m15752b(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC18571q<T> m15752b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17095a(new MaybeDelay(this, Math.max(0L, j), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: f */
    public final <U, V> AbstractC18571q<T> m15687f(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "delayIndicator is null");
        return C17793a.m17095a(new MaybeDelayOtherPublisher(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: g */
    public final <U> AbstractC18571q<T> m15682g(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "subscriptionIndicator is null");
        return C17793a.m17095a(new MaybeDelaySubscriptionOtherPublisher(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: c */
    public final AbstractC18571q<T> m15732c(long j, TimeUnit timeUnit) {
        return m15731c(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18571q<T> m15731c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15682g(AbstractC18536j.m16297b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15798a(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "doAfterSuccess is null");
        return C17793a.m17095a(new C18156f(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18571q<T> m15749b(AbstractC17767a aVar) {
        return C17793a.m17095a(new C18142ae(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, (AbstractC17767a) C17871a.m16931a(aVar, "onAfterTerminate is null"), Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18571q<T> m15729c(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return C17793a.m17095a(new MaybeDoFinally(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18571q<T> m15711d(AbstractC17767a aVar) {
        return C17793a.m17095a(new C18142ae(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, (AbstractC17767a) C17871a.m16931a(aVar, "onDispose is null")));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18571q<T> m15701e(AbstractC17767a aVar) {
        return C17793a.m17095a(new C18142ae(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), (AbstractC17767a) C17871a.m16931a(aVar, "onComplete is null"), Functions.f56466c, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18571q<T> m15747b(AbstractC17773g<? super Throwable> gVar) {
        return C17793a.m17095a(new C18142ae(this, Functions.m16971b(), Functions.m16971b(), (AbstractC17773g) C17871a.m16931a(gVar, "onError is null"), Functions.f56466c, Functions.f56466c, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15801a(AbstractC17768b<? super T, ? super Throwable> bVar) {
        C17871a.m16931a(bVar, "onEvent is null");
        return C17793a.m17095a(new C18158g(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18571q<T> m15728c(AbstractC17773g<? super AbstractC17789b> gVar) {
        return C17793a.m17095a(new C18142ae(this, (AbstractC17773g) C17871a.m16931a(gVar, "onSubscribe is null"), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18571q<T> m15710d(AbstractC17773g<? super T> gVar) {
        return C17793a.m17095a(new C18142ae(this, Functions.m16971b(), (AbstractC17773g) C17871a.m16931a(gVar, "onSubscribe is null"), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15791a(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17095a(new C18163k(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <R> AbstractC18571q<R> m15746b(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17095a(new MaybeFlatten(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18571q<R> m15793a(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends R>> hVar2, Callable<? extends AbstractC18587w<? extends R>> callable) {
        C17871a.m16931a(hVar, "onSuccessMapper is null");
        C17871a.m16931a(hVar2, "onErrorMapper is null");
        C17871a.m16931a(callable, "onCompleteSupplier is null");
        return C17793a.m17095a(new MaybeFlatMapNotification(this, hVar, hVar2, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18571q<R> m15794a(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return C17793a.m17095a(new MaybeFlatMapBiSelector(this, hVar, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <U> AbstractC18536j<U> m15727c(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new MaybeFlatMapIterableFlowable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <U> AbstractC18590z<U> m15709d(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new C18167m(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <R> AbstractC18590z<R> m15699e(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new MaybeFlatMapObservable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <R> AbstractC18536j<R> m15691f(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new MaybeFlatMapPublisher(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final <R> AbstractC17748ai<R> m15684g(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17109a(new MaybeFlatMapSingle(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final <R> AbstractC18571q<R> m15680h(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17095a(new MaybeFlatMapSingleElement(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC17725a m15676i(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new MaybeFlatMapCompletable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18571q<T> m15692f() {
        return C17793a.m17095a(new C18177t(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17725a m15685g() {
        return C17793a.m17112a(new C18181v(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC17748ai<Boolean> m15681h() {
        return C17793a.m17109a(new C18185x(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18571q<R> m15787a(AbstractC18586v<? extends R, ? super T> vVar) {
        C17871a.m16931a(vVar, "onLift is null");
        return C17793a.m17095a(new C18188z(this, vVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final <R> AbstractC18571q<R> m15672j(AbstractC17774h<? super T, ? extends R> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17095a(new C18135aa(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m15690f(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return m15743b(this, wVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18571q<T> m15804a(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17095a(new MaybeObserveOn(this, ahVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <U> AbstractC18571q<U> m15740b(Class<U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return m15791a((AbstractC17784r) Functions.m16968b((Class) cls)).m15771a((Class) cls);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final <R> R m15669k(AbstractC17774h<? super AbstractC18571q<T>, R> hVar) {
        try {
            return (R) ((AbstractC17774h) C17871a.m16931a(hVar, "convert is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final AbstractC18536j<T> m15677i() {
        if (this instanceof AbstractC17818b) {
            return ((AbstractC17818b) this).mo16805M_();
        }
        return C17793a.m17098a(new MaybeToFlowable(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC18590z<T> m15673j() {
        if (this instanceof AbstractC17820d) {
            return ((AbstractC17820d) this).mo16682R_();
        }
        return C17793a.m17093a(new MaybeToObservable(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17748ai<T> m15695e(T t) {
        C17871a.m16931a((Object) t, "defaultValue is null");
        return C17793a.m17109a(new C18144af(this, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final AbstractC17748ai<T> m15670k() {
        return C17793a.m17109a(new C18144af(this, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final AbstractC18571q<T> m15667l() {
        return m15745b(Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18571q<T> m15745b(AbstractC17784r<? super Throwable> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17095a(new C18138ac(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC18571q<T> m15683g(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "next is null");
        return m15666l(Functions.m16967b(wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final AbstractC18571q<T> m15666l(AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends T>> hVar) {
        C17871a.m16931a(hVar, "resumeFunction is null");
        return C17793a.m17095a(new MaybeOnErrorNext(this, hVar, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final AbstractC18571q<T> m15664m(AbstractC17774h<? super Throwable, ? extends T> hVar) {
        C17871a.m16931a(hVar, "valueSupplier is null");
        return C17793a.m17095a(new C18140ad(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18571q<T> m15688f(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m15664m(Functions.m16967b(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC18571q<T> m15679h(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "next is null");
        return C17793a.m17095a(new MaybeOnErrorNext(this, Functions.m16967b(wVar), false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final AbstractC18571q<T> m15665m() {
        return C17793a.m17095a(new C18154e(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: n */
    public final AbstractC18536j<T> m15663n() {
        return m15810a(Long.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m15810a(long j) {
        return m15677i().m16196d(j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m15799a(AbstractC17771e eVar) {
        return m15677i().m16436a(eVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: n */
    public final AbstractC18536j<T> m15662n(AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> hVar) {
        return m15677i().m16024y(hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final AbstractC18571q<T> m15661o() {
        return m15809a(Long.MAX_VALUE, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15800a(AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        return m15677i().m16288b(dVar).m16500J();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18571q<T> m15754b(long j) {
        return m15809a(j, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15809a(long j, AbstractC17784r<? super Throwable> rVar) {
        return m15677i().m16462a(j, rVar).m16500J();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18571q<T> m15726c(AbstractC17784r<? super Throwable> rVar) {
        return m15809a(Long.MAX_VALUE, rVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18571q<T> m15748b(AbstractC17771e eVar) {
        C17871a.m16931a(eVar, "stop is null");
        return m15809a(Long.MAX_VALUE, Functions.m16988a(eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final AbstractC18571q<T> m15660o(AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> hVar) {
        return m15677i().m16517A(hVar).m16500J();
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: p */
    public final AbstractC17789b m15659p() {
        return m15796a(Functions.m16971b(), Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17789b m15700e(AbstractC17773g<? super T> gVar) {
        return m15796a(gVar, Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m15797a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        return m15796a(gVar, gVar2, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m15796a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        C17871a.m16931a(gVar, "onSuccess is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        return (AbstractC17789b) m15725c((AbstractC18571q<T>) new MaybeCallbackObserver(gVar, gVar2, aVar));
    }

    @Override // io.reactivex.AbstractC18587w
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final void mo15538a(AbstractC18584t<? super T> tVar) {
        C17871a.m16931a(tVar, "observer is null");
        AbstractC18584t<? super T> a = C17793a.m17094a(this, tVar);
        C17871a.m16931a(a, "observer returned by the RxJavaPlugins hook is null");
        try {
            mo15638b((AbstractC18584t) a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC18571q<T> m15751b(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17095a(new MaybeSubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <E extends AbstractC18584t<? super T>> E m15725c(E e) {
        mo15538a((AbstractC18584t) e);
        return e;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC18571q<T> m15675i(AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17095a(new MaybeSwitchIfEmpty(this, wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC17748ai<T> m15750b(AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17109a(new MaybeSwitchIfEmptySingle(this, aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final <U> AbstractC18571q<T> m15671j(AbstractC18587w<U> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17095a(new MaybeTakeUntilMaybe(this, wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: h */
    public final <U> AbstractC18571q<T> m15678h(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17095a(new MaybeTakeUntilPublisher(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: d */
    public final AbstractC18571q<T> m15713d(long j, TimeUnit timeUnit) {
        return m15712d(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18571q<T> m15805a(long j, TimeUnit timeUnit, AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return m15806a(j, timeUnit, C17800b.m17022a(), wVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18571q<T> m15806a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "fallback is null");
        return m15697e(m15807a(j, timeUnit, ahVar), wVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: d */
    public final AbstractC18571q<T> m15712d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15668k(m15807a(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final <U> AbstractC18571q<T> m15668k(AbstractC18587w<U> wVar) {
        C17871a.m16931a(wVar, "timeoutIndicator is null");
        return C17793a.m17095a(new MaybeTimeoutMaybe(this, wVar, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <U> AbstractC18571q<T> m15697e(AbstractC18587w<U> wVar, AbstractC18587w<? extends T> wVar2) {
        C17871a.m16931a(wVar, "timeoutIndicator is null");
        C17871a.m16931a(wVar2, "fallback is null");
        return C17793a.m17095a(new MaybeTimeoutMaybe(this, wVar, wVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: i */
    public final <U> AbstractC18571q<T> m15674i(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "timeoutIndicator is null");
        return C17793a.m17095a(new MaybeTimeoutPublisher(this, bVar, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final <U> AbstractC18571q<T> m15758a(AbstractC20359b<U> bVar, AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(bVar, "timeoutIndicator is null");
        C17871a.m16931a(wVar, "fallback is null");
        return C17793a.m17095a(new MaybeTimeoutPublisher(this, bVar, wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18571q<T> m15730c(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17095a(new MaybeUnsubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18571q<R> m15785a(AbstractC18587w<? extends U> wVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(wVar, "other is null");
        return m15783a(this, wVar, cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: q */
    public final TestObserver<T> m15658q() {
        TestObserver<T> testObserver = new TestObserver<>();
        mo15538a((AbstractC18584t) testObserver);
        return testObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final TestObserver<T> m15757a(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.m15955z();
        }
        mo15538a((AbstractC18584t) testObserver);
        return testObserver;
    }
}
