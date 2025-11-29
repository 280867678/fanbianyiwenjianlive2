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
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.C17878f;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.observers.FutureC17881i;
import io.reactivex.internal.operators.completable.C17910n;
import io.reactivex.internal.operators.completable.C17931y;
import io.reactivex.internal.operators.flowable.C17993ae;
import io.reactivex.internal.operators.flowable.C18032bb;
import io.reactivex.internal.operators.flowable.C18089n;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.maybe.C18165l;
import io.reactivex.internal.operators.maybe.C18175s;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.observable.C18302bk;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.single.C18431a;
import io.reactivex.internal.operators.single.C18433b;
import io.reactivex.internal.operators.single.C18434c;
import io.reactivex.internal.operators.single.C18438d;
import io.reactivex.internal.operators.single.C18440e;
import io.reactivex.internal.operators.single.C18442f;
import io.reactivex.internal.operators.single.C18444g;
import io.reactivex.internal.operators.single.C18446h;
import io.reactivex.internal.operators.single.C18448i;
import io.reactivex.internal.operators.single.C18450j;
import io.reactivex.internal.operators.single.C18452k;
import io.reactivex.internal.operators.single.C18454l;
import io.reactivex.internal.operators.single.C18455m;
import io.reactivex.internal.operators.single.C18456n;
import io.reactivex.internal.operators.single.C18458o;
import io.reactivex.internal.operators.single.C18459p;
import io.reactivex.internal.operators.single.C18461q;
import io.reactivex.internal.operators.single.C18462r;
import io.reactivex.internal.operators.single.C18463s;
import io.reactivex.internal.operators.single.C18465t;
import io.reactivex.internal.operators.single.C18466u;
import io.reactivex.internal.operators.single.C18468v;
import io.reactivex.internal.operators.single.SingleAmb;
import io.reactivex.internal.operators.single.SingleCache;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithSingle;
import io.reactivex.internal.operators.single.SingleDoFinally;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import io.reactivex.internal.operators.single.SingleFlatMap;
import io.reactivex.internal.operators.single.SingleFlatMapCompletable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import io.reactivex.internal.operators.single.SingleFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleTimer;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleUsing;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.p472a.AbstractC17819c;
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
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.ai */
/* loaded from: classes3.dex */
public abstract class AbstractC17748ai<T> implements AbstractC17761ao<T> {
    /* renamed from: b */
    protected abstract void mo15609b(@AbstractC17758e AbstractC17751al<? super T> alVar);

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17262a(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17109a(new SingleAmb(null, iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17247a(AbstractC17761ao<? extends T>... aoVarArr) {
        if (aoVarArr.length == 0) {
            return m17227b((Callable<? extends Throwable>) SingleInternalHelper.m16673a());
        }
        if (aoVarArr.length == 1) {
            return m17218c((AbstractC17761ao) aoVarArr[0]);
        }
        return C17793a.m17109a(new SingleAmb(aoVarArr, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17229b(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        return m17250a((AbstractC20359b) AbstractC18536j.m16157e((Iterable) iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m17294a(AbstractC17740ae<? extends AbstractC17761ao<? extends T>> aeVar) {
        C17871a.m16931a(aeVar, "sources is null");
        return C17793a.m17093a(new ObservableConcatMap(aeVar, SingleInternalHelper.m16670c(), 2, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17250a(AbstractC20359b<? extends AbstractC17761ao<? extends T>> bVar) {
        return m17249a(bVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17249a(AbstractC20359b<? extends AbstractC17761ao<? extends T>> bVar, int i) {
        C17871a.m16931a(bVar, "sources is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new C18089n(bVar, SingleInternalHelper.m16671b(), i, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17287a(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        return m17250a((AbstractC20359b) AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17286a(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        return m17250a((AbstractC20359b) AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17285a(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3, AbstractC17761ao<? extends T> aoVar4) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        return m17250a((AbstractC20359b) AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3, aoVar4}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17225b(AbstractC17761ao<? extends T>... aoVarArr) {
        return C17793a.m17098a(new FlowableConcatMap(AbstractC18536j.m16310a((Object[]) aoVarArr), SingleInternalHelper.m16671b(), 2, ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m17207c(AbstractC17761ao<? extends T>... aoVarArr) {
        return AbstractC18536j.m16310a((Object[]) aoVarArr).m16162e(SingleInternalHelper.m16671b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17226b(AbstractC20359b<? extends AbstractC17761ao<? extends T>> bVar) {
        return AbstractC18536j.m16177d((AbstractC20359b) bVar).m16162e(SingleInternalHelper.m16671b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m17211c(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        return AbstractC18536j.m16157e((Iterable) iterable).m16162e(SingleInternalHelper.m16671b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17290a(AbstractC17752am<T> amVar) {
        C17871a.m16931a(amVar, "source is null");
        return C17793a.m17109a(new SingleCreate(amVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17257a(Callable<? extends AbstractC17761ao<? extends T>> callable) {
        C17871a.m16931a(callable, "singleSupplier is null");
        return C17793a.m17109a(new C18433b(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC17748ai<T> m17227b(Callable<? extends Throwable> callable) {
        C17871a.m16931a(callable, "errorSupplier is null");
        return C17793a.m17109a(new C18454l(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17258a(Throwable th) {
        C17871a.m16931a(th, "error is null");
        return m17227b((Callable<? extends Throwable>) Functions.m16975a(th));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC17748ai<T> m17209c(Callable<? extends T> callable) {
        C17871a.m16931a(callable, "callable is null");
        return C17793a.m17109a(new C18455m(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17254a(Future<? extends T> future) {
        return m17264a(AbstractC18536j.m16350a((Future) future));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17253a(Future<? extends T> future, long j, TimeUnit timeUnit) {
        return m17264a(AbstractC18536j.m16349a(future, j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17252a(Future<? extends T> future, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17264a(AbstractC18536j.m16348a(future, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17251a(Future<? extends T> future, AbstractC17743ah ahVar) {
        return m17264a(AbstractC18536j.m16347a((Future) future, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public static <T> AbstractC17748ai<T> m17208c(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "publisher is null");
        return C17793a.m17109a(new C18456n(bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC17748ai<T> m17241b(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "observableSource is null");
        return C17793a.m17109a(new C18302bk(aeVar, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17260a(T t) {
        C17871a.m16931a((Object) t, "value is null");
        return C17793a.m17109a(new C18461q(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m17199d(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        return m17198d(AbstractC18536j.m16157e((Iterable) iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m17198d(AbstractC20359b<? extends AbstractC17761ao<? extends T>> bVar) {
        C17871a.m16931a(bVar, "sources is null");
        return C17793a.m17098a(new C17993ae(bVar, SingleInternalHelper.m16671b(), false, Integer.MAX_VALUE, AbstractC18536j.m16486a()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17288a(AbstractC17761ao<? extends AbstractC17761ao<? extends T>> aoVar) {
        C17871a.m16931a(aoVar, "source is null");
        return C17793a.m17109a(new SingleFlatMap(aoVar, Functions.m16992a()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17238b(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        return m17198d(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17237b(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        return m17198d(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m17236b(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3, AbstractC17761ao<? extends T> aoVar4) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        return m17198d(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3, aoVar4}));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m17193e(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        return m17192e(AbstractC18536j.m16157e((Iterable) iterable));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m17192e(AbstractC20359b<? extends AbstractC17761ao<? extends T>> bVar) {
        C17871a.m16931a(bVar, "sources is null");
        return C17793a.m17098a(new C17993ae(bVar, SingleInternalHelper.m16671b(), true, Integer.MAX_VALUE, AbstractC18536j.m16486a()));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m17217c(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        return m17192e(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2}));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m17216c(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        return m17192e(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3}));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m17215c(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2, AbstractC17761ao<? extends T> aoVar3, AbstractC17761ao<? extends T> aoVar4) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        return m17192e(AbstractC18536j.m16310a((Object[]) new AbstractC17761ao[]{aoVar, aoVar2, aoVar3, aoVar4}));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: L_ */
    public static <T> AbstractC17748ai<T> m17303L_() {
        return C17793a.m17109a(C18465t.f58774a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC17748ai<Long> m17300a(long j, TimeUnit timeUnit) {
        return m17299a(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC17748ai<Long> m17299a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new SingleTimer(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC17748ai<Boolean> m17202d(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2) {
        C17871a.m16931a(aoVar, "first is null");
        C17871a.m16931a(aoVar2, "second is null");
        return C17793a.m17109a(new C18452k(aoVar, aoVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC17748ai<T> m17239b(AbstractC17761ao<T> aoVar) {
        C17871a.m16931a(aoVar, "onSubscribe is null");
        if (!(aoVar instanceof AbstractC17748ai)) {
            return C17793a.m17109a(new C18458o(aoVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, U> AbstractC17748ai<T> m17256a(Callable<U> callable, AbstractC17774h<? super U, ? extends AbstractC17761ao<? extends T>> hVar, AbstractC17773g<? super U> gVar) {
        return m17255a((Callable) callable, (AbstractC17774h) hVar, (AbstractC17773g) gVar, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, U> AbstractC17748ai<T> m17255a(Callable<U> callable, AbstractC17774h<? super U, ? extends AbstractC17761ao<? extends T>> hVar, AbstractC17773g<? super U> gVar, boolean z) {
        C17871a.m16931a(callable, "resourceSupplier is null");
        C17871a.m16931a(hVar, "singleFunction is null");
        C17871a.m16931a(gVar, "disposer is null");
        return C17793a.m17109a(new SingleUsing(callable, hVar, gVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC17748ai<T> m17218c(AbstractC17761ao<T> aoVar) {
        C17871a.m16931a(aoVar, "source is null");
        if (aoVar instanceof AbstractC17748ai) {
            return C17793a.m17109a((AbstractC17748ai) aoVar);
        }
        return C17793a.m17109a(new C18458o(aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC17748ai<R> m17261a(Iterable<? extends AbstractC17761ao<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17109a(new C18468v(iterable, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC17748ai<R> m17277a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        return m17267a(Functions.m16989a((AbstractC17769c) cVar), aoVar, aoVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, R> AbstractC17748ai<R> m17278a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        return m17267a(Functions.m16983a((AbstractC17775i) iVar), aoVar, aoVar2, aoVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, R> AbstractC17748ai<R> m17279a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        return m17267a(Functions.m16982a((AbstractC17776j) jVar), aoVar, aoVar2, aoVar3, aoVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> AbstractC17748ai<R> m17280a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17761ao<? extends T5> aoVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        C17871a.m16931a(aoVar5, "source5 is null");
        return m17267a(Functions.m16981a((AbstractC17777k) kVar), aoVar, aoVar2, aoVar3, aoVar4, aoVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC17748ai<R> m17281a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17761ao<? extends T5> aoVar5, AbstractC17761ao<? extends T6> aoVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        C17871a.m16931a(aoVar5, "source5 is null");
        C17871a.m16931a(aoVar6, "source6 is null");
        return m17267a(Functions.m16980a((AbstractC17778l) lVar), aoVar, aoVar2, aoVar3, aoVar4, aoVar5, aoVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC17748ai<R> m17282a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17761ao<? extends T5> aoVar5, AbstractC17761ao<? extends T6> aoVar6, AbstractC17761ao<? extends T7> aoVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        C17871a.m16931a(aoVar5, "source5 is null");
        C17871a.m16931a(aoVar6, "source6 is null");
        C17871a.m16931a(aoVar7, "source7 is null");
        return m17267a(Functions.m16979a((AbstractC17779m) mVar), aoVar, aoVar2, aoVar3, aoVar4, aoVar5, aoVar6, aoVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC17748ai<R> m17283a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17761ao<? extends T5> aoVar5, AbstractC17761ao<? extends T6> aoVar6, AbstractC17761ao<? extends T7> aoVar7, AbstractC17761ao<? extends T8> aoVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        C17871a.m16931a(aoVar5, "source5 is null");
        C17871a.m16931a(aoVar6, "source6 is null");
        C17871a.m16931a(aoVar7, "source7 is null");
        C17871a.m16931a(aoVar8, "source8 is null");
        return m17267a(Functions.m16978a((AbstractC17780n) nVar), aoVar, aoVar2, aoVar3, aoVar4, aoVar5, aoVar6, aoVar7, aoVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC17748ai<R> m17284a(AbstractC17761ao<? extends T1> aoVar, AbstractC17761ao<? extends T2> aoVar2, AbstractC17761ao<? extends T3> aoVar3, AbstractC17761ao<? extends T4> aoVar4, AbstractC17761ao<? extends T5> aoVar5, AbstractC17761ao<? extends T6> aoVar6, AbstractC17761ao<? extends T7> aoVar7, AbstractC17761ao<? extends T8> aoVar8, AbstractC17761ao<? extends T9> aoVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(aoVar, "source1 is null");
        C17871a.m16931a(aoVar2, "source2 is null");
        C17871a.m16931a(aoVar3, "source3 is null");
        C17871a.m16931a(aoVar4, "source4 is null");
        C17871a.m16931a(aoVar5, "source5 is null");
        C17871a.m16931a(aoVar6, "source6 is null");
        C17871a.m16931a(aoVar7, "source7 is null");
        C17871a.m16931a(aoVar8, "source8 is null");
        C17871a.m16931a(aoVar9, "source9 is null");
        return m17267a(Functions.m16977a((AbstractC17781o) oVar), aoVar, aoVar2, aoVar3, aoVar4, aoVar5, aoVar6, aoVar7, aoVar8, aoVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC17748ai<R> m17267a(AbstractC17774h<? super Object[], ? extends R> hVar, AbstractC17761ao<? extends T>... aoVarArr) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(aoVarArr, "sources is null");
        if (aoVarArr.length == 0) {
            return m17258a((Throwable) new NoSuchElementException());
        }
        return C17793a.m17109a(new SingleZipArray(aoVarArr, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17748ai<T> m17203d(AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return m17247a(this, aoVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final <R> R m17291a(@AbstractC17758e AbstractC17749aj<T, ? extends R> ajVar) {
        return (R) ((AbstractC17749aj) C17871a.m16931a(ajVar, "converter is null")).m17168a(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17246b() {
        return C17793a.m17109a(new C18459p(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC17748ai<R> m17275a(AbstractC17762ap<? super T, ? extends R> apVar) {
        return m17218c(((AbstractC17762ap) C17871a.m16931a(apVar, "transformer is null")).apply(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17224c() {
        return C17793a.m17109a(new SingleCache(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U> AbstractC17748ai<U> m17263a(Class<? extends U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return (AbstractC17748ai<U>) m17181h(Functions.m16976a((Class) cls));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m17196e(AbstractC17761ao<? extends T> aoVar) {
        return m17287a(this, aoVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17244b(long j, TimeUnit timeUnit) {
        return m17297a(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC17748ai<T> m17295a(long j, TimeUnit timeUnit, boolean z) {
        return m17297a(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17243b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17297a(j, timeUnit, ahVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC17748ai<T> m17297a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new C18434c(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17265a(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17109a(new SingleDelayWithCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <U> AbstractC17748ai<T> m17190f(AbstractC17761ao<U> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17109a(new SingleDelayWithSingle(this, aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <U> AbstractC17748ai<T> m17221c(AbstractC17740ae<U> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return C17793a.m17109a(new SingleDelayWithObservable(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <U> AbstractC17748ai<T> m17188f(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17109a(new SingleDelayWithPublisher(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17223c(long j, TimeUnit timeUnit) {
        return m17222c(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17222c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17221c((AbstractC17740ae) AbstractC18590z.m15325b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17270a(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "doAfterSuccess is null");
        return C17793a.m17109a(new C18440e(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17274a(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onAfterTerminate is null");
        return C17793a.m17109a(new C18442f(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17235b(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return C17793a.m17109a(new SingleDoFinally(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17233b(AbstractC17773g<? super AbstractC17789b> gVar) {
        C17871a.m16931a(gVar, "onSubscribe is null");
        return C17793a.m17109a(new C18448i(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17213c(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onSuccess is null");
        return C17793a.m17109a(new C18450j(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17273a(AbstractC17768b<? super T, ? super Throwable> bVar) {
        C17871a.m16931a(bVar, "onEvent is null");
        return C17793a.m17109a(new C18446h(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17748ai<T> m17201d(AbstractC17773g<? super Throwable> gVar) {
        C17871a.m16931a(gVar, "onError is null");
        return C17793a.m17109a(new C18444g(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17214c(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onDispose is null");
        return C17793a.m17109a(new SingleDoOnDispose(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m17266a(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17095a(new C18165l(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC17748ai<R> m17268a(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17109a(new SingleFlatMap(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <R> AbstractC18571q<R> m17232b(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17095a(new SingleFlatMapMaybe(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <R> AbstractC18536j<R> m17212c(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new SingleFlatMapPublisher(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final <U> AbstractC18536j<U> m17200d(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new SingleFlatMapIterableFlowable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <U> AbstractC18590z<U> m17194e(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new SingleFlatMapIterableObservable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <R> AbstractC18590z<R> m17189f(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new SingleFlatMapObservable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17725a m17185g(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new SingleFlatMapCompletable(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final T m17206d() {
        C17878f fVar = new C17878f();
        mo17163a((AbstractC17751al) fVar);
        return (T) fVar.m16920b();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC17748ai<R> m17289a(AbstractC17753an<? extends R, ? super T> anVar) {
        C17871a.m16931a(anVar, "onLift is null");
        return C17793a.m17109a(new C18462r(this, anVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final <R> AbstractC17748ai<R> m17181h(AbstractC17774h<? super T, ? extends R> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17109a(new C18463s(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<Boolean> m17228b(Object obj) {
        return m17259a(obj, C17871a.m16938a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<Boolean> m17259a(Object obj, AbstractC17770d<Object, Object> dVar) {
        C17871a.m16931a(obj, "value is null");
        C17871a.m16931a(dVar, "comparer is null");
        return C17793a.m17109a(new C18431a(this, obj, dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final AbstractC18536j<T> m17186g(AbstractC17761ao<? extends T> aoVar) {
        return m17238b(this, aoVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17293a(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new SingleObserveOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC17748ai<T> m17179i(AbstractC17774h<Throwable, ? extends T> hVar) {
        C17871a.m16931a(hVar, "resumeFunction is null");
        return C17793a.m17109a(new C18466u(this, hVar, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC17748ai<T> m17210c(T t) {
        C17871a.m16931a((Object) t, "value is null");
        return C17793a.m17109a(new C18466u(this, null, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17292a(AbstractC17748ai<? extends T> aiVar) {
        C17871a.m16931a(aiVar, "resumeSingleInCaseOfError is null");
        return m17177j(Functions.m16967b(aiVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC17748ai<T> m17177j(AbstractC17774h<? super Throwable, ? extends AbstractC17761ao<? extends T>> hVar) {
        C17871a.m16931a(hVar, "resumeFunctionInCaseOfError is null");
        return C17793a.m17109a(new SingleResumeNext(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: e */
    public final AbstractC17748ai<T> m17197e() {
        return C17793a.m17109a(new C18438d(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m17191f() {
        return m17176k().m16510E();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m17302a(long j) {
        return m17176k().m16196d(j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: k */
    public final AbstractC18536j<T> m17175k(AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> hVar) {
        return m17176k().m16024y(hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m17271a(AbstractC17771e eVar) {
        return m17176k().m16436a(eVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17748ai<T> m17187g() {
        return m17264a((AbstractC18536j) m17176k().m16506G());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17245b(long j) {
        return m17264a((AbstractC18536j) m17176k().m16170e(j));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17272a(AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        return m17264a((AbstractC18536j) m17176k().m16288b(dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC17748ai<T> m17301a(long j, AbstractC17784r<? super Throwable> rVar) {
        return m17264a((AbstractC18536j) m17176k().m16462a(j, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17231b(AbstractC17784r<? super Throwable> rVar) {
        return m17264a((AbstractC18536j) m17176k().m16158e(rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final AbstractC17748ai<T> m17173l(AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> hVar) {
        return m17264a((AbstractC18536j) m17176k().m16517A(hVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC17789b m17183h() {
        return m17269a(Functions.m16971b(), Functions.f56469f);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17789b m17234b(AbstractC17768b<? super T, ? super Throwable> bVar) {
        C17871a.m16931a(bVar, "onCallback is null");
        BiConsumerSingleObserver biConsumerSingleObserver = new BiConsumerSingleObserver(bVar);
        mo17163a((AbstractC17751al) biConsumerSingleObserver);
        return biConsumerSingleObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC17789b m17195e(AbstractC17773g<? super T> gVar) {
        return m17269a(gVar, Functions.f56469f);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m17269a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        C17871a.m16931a(gVar, "onSuccess is null");
        C17871a.m16931a(gVar2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(gVar, gVar2);
        mo17163a((AbstractC17751al) consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // io.reactivex.AbstractC17761ao
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final void mo17163a(AbstractC17751al<? super T> alVar) {
        C17871a.m16931a(alVar, "subscriber is null");
        AbstractC17751al<? super T> a = C17793a.m17108a(this, alVar);
        C17871a.m16931a(a, "subscriber returned by the RxJavaPlugins hook is null");
        try {
            mo15609b((AbstractC17751al) a);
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
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <E extends AbstractC17751al<? super T>> E m17219c(E e) {
        mo17163a((AbstractC17751al) e);
        return e;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17240b(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new SingleSubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m17230b(AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return m17184g(new C17931y(gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final <E> AbstractC17748ai<T> m17184g(AbstractC20359b<E> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17109a(new SingleTakeUntil(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final <E> AbstractC17748ai<T> m17182h(AbstractC17761ao<? extends E> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return m17184g(new SingleToFlowable(aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: d */
    public final AbstractC17748ai<T> m17205d(long j, TimeUnit timeUnit) {
        return m17242b(j, timeUnit, C17800b.m17022a(), (AbstractC17761ao) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: d */
    public final AbstractC17748ai<T> m17204d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17242b(j, timeUnit, ahVar, (AbstractC17761ao) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17298a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return m17242b(j, timeUnit, ahVar, aoVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC17748ai<T> m17296a(long j, TimeUnit timeUnit, AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return m17242b(j, timeUnit, C17800b.m17022a(), aoVar);
    }

    /* renamed from: b */
    private AbstractC17748ai<T> m17242b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new SingleTimeout(this, j, timeUnit, ahVar, aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final <R> R m17171m(AbstractC17774h<? super AbstractC17748ai<T>, R> hVar) {
        try {
            return (R) ((AbstractC17774h) C17871a.m16931a(hVar, "convert is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @Deprecated
    /* renamed from: i */
    public final AbstractC17725a m17180i() {
        return C17793a.m17112a(new C17910n(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC17725a m17178j() {
        return C17793a.m17112a(new C17910n(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: k */
    public final AbstractC18536j<T> m17176k() {
        if (this instanceof AbstractC17818b) {
            return ((AbstractC17818b) this).mo16805M_();
        }
        return C17793a.m17098a(new SingleToFlowable(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final Future<T> m17174l() {
        return (Future) m17219c((AbstractC17748ai<T>) new FutureC17881i());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final AbstractC18571q<T> m17172m() {
        if (this instanceof AbstractC17819c) {
            return ((AbstractC17819c) this).mo16794Q_();
        }
        return C17793a.m17095a(new C18175s(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: n */
    public final AbstractC18590z<T> m17170n() {
        if (this instanceof AbstractC17820d) {
            return ((AbstractC17820d) this).mo16682R_();
        }
        return C17793a.m17093a(new SingleToObservable(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: c */
    public final AbstractC17748ai<T> m17220c(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17109a(new SingleUnsubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC17748ai<R> m17276a(AbstractC17761ao<U> aoVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        return m17277a(this, aoVar, cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final TestObserver<T> m17169o() {
        TestObserver<T> testObserver = new TestObserver<>();
        mo17163a((AbstractC17751al) testObserver);
        return testObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final TestObserver<T> m17248a(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.m15955z();
        }
        mo17163a((AbstractC17751al) testObserver);
        return testObserver;
    }

    /* renamed from: a */
    private static <T> AbstractC17748ai<T> m17264a(AbstractC18536j<T> jVar) {
        return C17793a.m17109a(new C18032bb(jVar, null));
    }
}
