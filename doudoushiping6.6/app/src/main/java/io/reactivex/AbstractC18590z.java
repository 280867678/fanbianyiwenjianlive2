package io.reactivex;

import com.p117c.p118a.p119a.C3917u;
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
import io.reactivex.internal.observers.C17876d;
import io.reactivex.internal.observers.C17877e;
import io.reactivex.internal.observers.ForEachWhileObserver;
import io.reactivex.internal.observers.FutureC17880h;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.C17996ah;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.mixed.ObservableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableConcatMapSingle;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle;
import io.reactivex.internal.operators.observable.BlockingObservableIterable;
import io.reactivex.internal.operators.observable.C18239aa;
import io.reactivex.internal.operators.observable.C18241ab;
import io.reactivex.internal.operators.observable.C18244ad;
import io.reactivex.internal.operators.observable.C18246ae;
import io.reactivex.internal.operators.observable.C18248af;
import io.reactivex.internal.operators.observable.C18249ag;
import io.reactivex.internal.operators.observable.C18250ah;
import io.reactivex.internal.operators.observable.C18252ai;
import io.reactivex.internal.operators.observable.C18254aj;
import io.reactivex.internal.operators.observable.C18257al;
import io.reactivex.internal.operators.observable.C18258am;
import io.reactivex.internal.operators.observable.C18260an;
import io.reactivex.internal.operators.observable.C18262ao;
import io.reactivex.internal.operators.observable.C18263ap;
import io.reactivex.internal.operators.observable.C18265aq;
import io.reactivex.internal.operators.observable.C18267ar;
import io.reactivex.internal.operators.observable.C18269as;
import io.reactivex.internal.operators.observable.C18271at;
import io.reactivex.internal.operators.observable.C18272au;
import io.reactivex.internal.operators.observable.C18274av;
import io.reactivex.internal.operators.observable.C18276aw;
import io.reactivex.internal.operators.observable.C18277ax;
import io.reactivex.internal.operators.observable.C18279ay;
import io.reactivex.internal.operators.observable.C18281az;
import io.reactivex.internal.operators.observable.C18283b;
import io.reactivex.internal.operators.observable.C18285ba;
import io.reactivex.internal.operators.observable.C18286bb;
import io.reactivex.internal.operators.observable.C18288bc;
import io.reactivex.internal.operators.observable.C18290bd;
import io.reactivex.internal.operators.observable.C18292be;
import io.reactivex.internal.operators.observable.C18294bf;
import io.reactivex.internal.operators.observable.C18295bg;
import io.reactivex.internal.operators.observable.C18297bh;
import io.reactivex.internal.operators.observable.C18299bi;
import io.reactivex.internal.operators.observable.C18300bj;
import io.reactivex.internal.operators.observable.C18302bk;
import io.reactivex.internal.operators.observable.C18304bl;
import io.reactivex.internal.operators.observable.C18306bm;
import io.reactivex.internal.operators.observable.C18309bn;
import io.reactivex.internal.operators.observable.C18311bo;
import io.reactivex.internal.operators.observable.C18313bp;
import io.reactivex.internal.operators.observable.C18315bq;
import io.reactivex.internal.operators.observable.C18317br;
import io.reactivex.internal.operators.observable.C18319bs;
import io.reactivex.internal.operators.observable.C18321bt;
import io.reactivex.internal.operators.observable.C18323bu;
import io.reactivex.internal.operators.observable.C18325bv;
import io.reactivex.internal.operators.observable.C18327bw;
import io.reactivex.internal.operators.observable.C18332bx;
import io.reactivex.internal.operators.observable.C18339by;
import io.reactivex.internal.operators.observable.C18341c;
import io.reactivex.internal.operators.observable.C18344d;
import io.reactivex.internal.operators.observable.C18349f;
import io.reactivex.internal.operators.observable.C18353h;
import io.reactivex.internal.operators.observable.C18356j;
import io.reactivex.internal.operators.observable.C18357k;
import io.reactivex.internal.operators.observable.C18360l;
import io.reactivex.internal.operators.observable.C18363m;
import io.reactivex.internal.operators.observable.C18371o;
import io.reactivex.internal.operators.observable.C18375q;
import io.reactivex.internal.operators.observable.C18377r;
import io.reactivex.internal.operators.observable.C18380s;
import io.reactivex.internal.operators.observable.C18381t;
import io.reactivex.internal.operators.observable.C18386u;
import io.reactivex.internal.operators.observable.C18389v;
import io.reactivex.internal.operators.observable.C18391w;
import io.reactivex.internal.operators.observable.C18393x;
import io.reactivex.internal.operators.observable.C18395y;
import io.reactivex.internal.operators.observable.C18397z;
import io.reactivex.internal.operators.observable.CallableC18256ak;
import io.reactivex.internal.operators.observable.ObservableAmb;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableCache;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithCompletable;
import io.reactivex.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.internal.operators.observable.ObservableGroupBy;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.operators.observable.ObservableInternalHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableJoin;
import io.reactivex.internal.operators.observable.ObservableMergeWithCompletable;
import io.reactivex.internal.operators.observable.ObservableMergeWithMaybe;
import io.reactivex.internal.operators.observable.ObservableMergeWithSingle;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservablePublishSelector;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableRangeLong;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSampleWithObservable;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import io.reactivex.internal.operators.observable.ObservableSkipLast;
import io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeout;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableUsing;
import io.reactivex.internal.operators.observable.ObservableWindow;
import io.reactivex.internal.operators.observable.ObservableWindowBoundary;
import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.p472a.AbstractCallableC17829m;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observers.C18559k;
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
import io.reactivex.p469d.AbstractC17786a;
import io.reactivex.p469d.AbstractC17787b;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import io.reactivex.p471f.C17813d;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.z */
/* loaded from: classes3.dex */
public abstract class AbstractC18590z<T> implements AbstractC17740ae<T> {
    /* renamed from: a */
    protected abstract void mo409a(AbstractC17742ag<? super T> agVar);

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15376a(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17093a(new ObservableAmb(null, iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15337a(AbstractC17740ae<? extends T>... aeVarArr) {
        C17871a.m16931a(aeVarArr, "sources is null");
        int length = aeVarArr.length;
        if (length == 0) {
            return m15205e();
        }
        if (length == 1) {
            return m15136i((AbstractC17740ae) aeVarArr[0]);
        }
        return C17793a.m17093a(new ObservableAmb(aeVarArr, null));
    }

    /* renamed from: d */
    public static int m15232d() {
        return AbstractC18536j.m16486a();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15403a(AbstractC17774h<? super Object[], ? extends R> hVar, int i, AbstractC17740ae<? extends T>... aeVarArr) {
        return m15335a(aeVarArr, hVar, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15372a(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m15371a(iterable, hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15371a(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableCombineLatest(null, iterable, hVar, i << 1, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15336a(AbstractC17740ae<? extends T>[] aeVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m15335a(aeVarArr, hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15335a(AbstractC17740ae<? extends T>[] aeVarArr, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(aeVarArr, "sources is null");
        if (aeVarArr.length == 0) {
            return m15205e();
        }
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableCombineLatest(aeVarArr, null, hVar, i << 1, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18590z<R> m15442a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15403a(Functions.m16989a((AbstractC17769c) cVar), m15232d(), aeVar, aeVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, R> AbstractC18590z<R> m15444a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        return m15403a(Functions.m16983a((AbstractC17775i) iVar), m15232d(), aeVar, aeVar2, aeVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, R> AbstractC18590z<R> m15446a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        return m15403a(Functions.m16982a((AbstractC17776j) jVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> AbstractC18590z<R> m15447a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        return m15403a(Functions.m16981a((AbstractC17777k) kVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC18590z<R> m15448a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        return m15403a(Functions.m16980a((AbstractC17778l) lVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC18590z<R> m15449a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        return m15403a(Functions.m16979a((AbstractC17779m) mVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC18590z<R> m15450a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17740ae<? extends T8> aeVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        C17871a.m16931a(aeVar8, "source8 is null");
        return m15403a(Functions.m16978a((AbstractC17780n) nVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7, aeVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC18590z<R> m15451a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17740ae<? extends T8> aeVar8, AbstractC17740ae<? extends T9> aeVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        C17871a.m16931a(aeVar8, "source8 is null");
        C17871a.m16931a(aeVar9, "source9 is null");
        return m15403a(Functions.m16977a((AbstractC17781o) oVar), m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7, aeVar8, aeVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T, R> AbstractC18590z<R> m15269b(AbstractC17740ae<? extends T>[] aeVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m15268b(aeVarArr, hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T, R> AbstractC18590z<R> m15293b(AbstractC17774h<? super Object[], ? extends R> hVar, int i, AbstractC17740ae<? extends T>... aeVarArr) {
        return m15268b(aeVarArr, hVar, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T, R> AbstractC18590z<R> m15268b(AbstractC17740ae<? extends T>[] aeVarArr, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(hVar, "combiner is null");
        if (aeVarArr.length == 0) {
            return m15205e();
        }
        return C17793a.m17093a(new ObservableCombineLatest(aeVarArr, null, hVar, i << 1, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T, R> AbstractC18590z<R> m15280b(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m15279b(iterable, hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T, R> AbstractC18590z<R> m15279b(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableCombineLatest(null, iterable, hVar, i << 1, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15283b(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return m15187e((Iterable) iterable).m15404a(Functions.m16992a(), m15232d(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15459a(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        return m15458a(aeVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15458a(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableConcatMap(aeVar, Functions.m16992a(), i, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15455a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15270b(aeVar, aeVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15453a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        return m15270b(aeVar, aeVar2, aeVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15452a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3, AbstractC17740ae<? extends T> aeVar4) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        return m15270b(aeVar, aeVar2, aeVar3, aeVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15270b(AbstractC17740ae<? extends T>... aeVarArr) {
        if (aeVarArr.length == 0) {
            return m15205e();
        }
        if (aeVarArr.length == 1) {
            return m15136i((AbstractC17740ae) aeVarArr[0]);
        }
        return C17793a.m17093a(new ObservableConcatMap(m15334a((Object[]) aeVarArr), Functions.m16992a(), m15232d(), ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15234c(AbstractC17740ae<? extends T>... aeVarArr) {
        if (aeVarArr.length == 0) {
            return m15205e();
        }
        if (aeVarArr.length == 1) {
            return m15136i((AbstractC17740ae) aeVarArr[0]);
        }
        return m15321b((AbstractC17740ae) m15334a((Object[]) aeVarArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC18590z<T> m15206d(AbstractC17740ae<? extends T>... aeVarArr) {
        return m15496a(m15232d(), m15232d(), aeVarArr);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15496a(int i, int i2, AbstractC17740ae<? extends T>... aeVarArr) {
        return m15334a((Object[]) aeVarArr).m15408a(Functions.m16992a(), i, i2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15240c(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return m15321b((AbstractC17740ae) m15187e((Iterable) iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15321b(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        return m15456a((AbstractC17740ae) aeVar, m15232d(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15456a(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i, boolean z) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "prefetch is null");
        return C17793a.m17093a(new ObservableConcatMap(aeVar, Functions.m16992a(), i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15257c(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        return m15457a(aeVar, m15232d(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15457a(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i, int i2) {
        return m15136i((AbstractC17740ae) aeVar).m15409a(Functions.m16992a(), i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC18590z<T> m15210d(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        return m15374a(iterable, m15232d(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15374a(Iterable<? extends AbstractC17740ae<? extends T>> iterable, int i, int i2) {
        return m15187e((Iterable) iterable).m15408a(Functions.m16992a(), i, i2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15461a(AbstractC17738ac<T> acVar) {
        C17871a.m16931a(acVar, "source is null");
        return C17793a.m17093a(new ObservableCreate(acVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15354a(Callable<? extends AbstractC17740ae<? extends T>> callable) {
        C17871a.m16931a(callable, "supplier is null");
        return C17793a.m17093a(new C18380s(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public static <T> AbstractC18590z<T> m15205e() {
        return C17793a.m17093a(C18248af.f58089a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15275b(Callable<? extends Throwable> callable) {
        C17871a.m16931a(callable, "errorSupplier is null");
        return C17793a.m17093a(new C18249ag(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15357a(Throwable th) {
        C17871a.m16931a(th, "e is null");
        return m15275b((Callable<? extends Throwable>) Functions.m16975a(th));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15334a(T... tArr) {
        C17871a.m16931a(tArr, "items is null");
        if (tArr.length == 0) {
            return m15205e();
        }
        if (tArr.length == 1) {
            return m15369a(tArr[0]);
        }
        return C17793a.m17093a(new C18254aj(tArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15236c(Callable<? extends T> callable) {
        C17871a.m16931a(callable, "supplier is null");
        return C17793a.m17093a((AbstractC18590z) new CallableC18256ak(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15345a(Future<? extends T> future) {
        C17871a.m16931a(future, "future is null");
        return C17793a.m17093a(new C18257al(future, 0L, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15344a(Future<? extends T> future, long j, TimeUnit timeUnit) {
        C17871a.m16931a(future, "future is null");
        C17871a.m16931a(timeUnit, "unit is null");
        return C17793a.m17093a(new C18257al(future, j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15343a(Future<? extends T> future, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return m15344a(future, j, timeUnit).m15250c(ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15342a(Future<? extends T> future, AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return m15345a((Future) future).m15250c(ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public static <T> AbstractC18590z<T> m15187e(Iterable<? extends T> iterable) {
        C17871a.m16931a(iterable, "source is null");
        return C17793a.m17093a(new C18258am(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15339a(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "publisher is null");
        return C17793a.m17093a(new C18260an(bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15417a(AbstractC17773g<AbstractC17816i<T>> gVar) {
        C17871a.m16931a(gVar, "generator  is null");
        return m15349a(Functions.m16962e(), ObservableInternalHelper.m16766a(gVar), Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, S> AbstractC18590z<T> m15352a(Callable<S> callable, AbstractC17768b<S, AbstractC17816i<T>> bVar) {
        C17871a.m16931a(bVar, "generator  is null");
        return m15349a((Callable) callable, ObservableInternalHelper.m16767a(bVar), Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, S> AbstractC18590z<T> m15351a(Callable<S> callable, AbstractC17768b<S, AbstractC17816i<T>> bVar, AbstractC17773g<? super S> gVar) {
        C17871a.m16931a(bVar, "generator  is null");
        return m15349a((Callable) callable, ObservableInternalHelper.m16767a(bVar), (AbstractC17773g) gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, S> AbstractC18590z<T> m15350a(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar) {
        return m15349a((Callable) callable, (AbstractC17769c) cVar, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, S> AbstractC18590z<T> m15349a(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar, AbstractC17773g<? super S> gVar) {
        C17871a.m16931a(callable, "initialState is null");
        C17871a.m16931a(cVar, "generator  is null");
        C17871a.m16931a(gVar, "disposeState is null");
        return C17793a.m17093a(new C18263ap(callable, cVar, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15486a(long j, long j2, TimeUnit timeUnit) {
        return m15485a(j, j2, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15485a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15479a(long j, TimeUnit timeUnit) {
        return m15485a(j, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15473a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15485a(j, j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15488a(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return m15487a(j, j2, j3, j4, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15487a(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return m15205e().m15201e(j3, timeUnit, ahVar);
        } else {
            long j5 = j + (j2 - 1);
            if (j <= 0 || j5 >= 0) {
                C17871a.m16931a(timeUnit, "unit is null");
                C17871a.m16931a(ahVar, "scheduler is null");
                return C17793a.m17093a(new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, ahVar));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15369a(T t) {
        C17871a.m16931a((Object) t, "The item is null");
        return C17793a.m17093a((AbstractC18590z) new C18271at(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15366a(T t, T t2) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        return m15334a(t, t2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15365a(T t, T t2, T t3) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        return m15334a(t, t2, t3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15364a(T t, T t2, T t3, T t4) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        return m15334a(t, t2, t3, t4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15363a(T t, T t2, T t3, T t4, T t5) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        return m15334a(t, t2, t3, t4, t5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15362a(T t, T t2, T t3, T t4, T t5, T t6) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        return m15334a(t, t2, t3, t4, t5, t6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15361a(T t, T t2, T t3, T t4, T t5, T t6, T t7) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        return m15334a(t, t2, t3, t4, t5, t6, t7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15360a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        C17871a.m16931a((Object) t8, "The eighth item is null");
        return m15334a(t, t2, t3, t4, t5, t6, t7, t8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15359a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        C17871a.m16931a((Object) t8, "The eighth item is null");
        C17871a.m16931a((Object) t9, "The ninth item is null");
        return m15334a(t, t2, t3, t4, t5, t6, t7, t8, t9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15358a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        C17871a.m16931a((Object) t8, "The eighth item is null");
        C17871a.m16931a((Object) t9, "The ninth item is null");
        C17871a.m16931a((Object) t10, "The tenth item is null");
        return m15334a(t, t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15281b(Iterable<? extends AbstractC17740ae<? extends T>> iterable, int i, int i2) {
        return m15187e((Iterable) iterable).m15384a(Functions.m16992a(), false, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15331b(int i, int i2, AbstractC17740ae<? extends T>... aeVarArr) {
        return m15334a((Object[]) aeVarArr).m15384a(Functions.m16992a(), false, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public static <T> AbstractC18590z<T> m15169f(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        return m15187e((Iterable) iterable).m15097o(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m15375a(Iterable<? extends AbstractC17740ae<? extends T>> iterable, int i) {
        return m15187e((Iterable) iterable).m15172f(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC18590z<T> m15223d(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        C17871a.m16931a(aeVar, "sources is null");
        return C17793a.m17093a(new ObservableFlatMap(aeVar, Functions.m16992a(), false, Integer.MAX_VALUE, m15232d()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15320b(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17093a(new ObservableFlatMap(aeVar, Functions.m16992a(), false, i, m15232d()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15319b(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2}).m15212d(Functions.m16992a(), false, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15318b(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2, aeVar3}).m15212d(Functions.m16992a(), false, 3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15317b(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3, AbstractC17740ae<? extends T> aeVar4) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2, aeVar3, aeVar4}).m15212d(Functions.m16992a(), false, 4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public static <T> AbstractC18590z<T> m15184e(AbstractC17740ae<? extends T>... aeVarArr) {
        return m15334a((Object[]) aeVarArr).m15172f(Functions.m16992a(), aeVarArr.length);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public static <T> AbstractC18590z<T> m15153g(Iterable<? extends AbstractC17740ae<? extends T>> iterable) {
        return m15187e((Iterable) iterable).m15189e(Functions.m16992a(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15239c(Iterable<? extends AbstractC17740ae<? extends T>> iterable, int i, int i2) {
        return m15187e((Iterable) iterable).m15384a(Functions.m16992a(), true, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15265c(int i, int i2, AbstractC17740ae<? extends T>... aeVarArr) {
        return m15334a((Object[]) aeVarArr).m15384a(Functions.m16992a(), true, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T> AbstractC18590z<T> m15282b(Iterable<? extends AbstractC17740ae<? extends T>> iterable, int i) {
        return m15187e((Iterable) iterable).m15212d(Functions.m16992a(), true, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public static <T> AbstractC18590z<T> m15198e(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        C17871a.m16931a(aeVar, "sources is null");
        return C17793a.m17093a(new ObservableFlatMap(aeVar, Functions.m16992a(), true, Integer.MAX_VALUE, m15232d()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15256c(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17093a(new ObservableFlatMap(aeVar, Functions.m16992a(), true, i, m15232d()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15255c(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2}).m15212d(Functions.m16992a(), true, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15254c(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2, aeVar3}).m15212d(Functions.m16992a(), true, 3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T> AbstractC18590z<T> m15253c(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17740ae<? extends T> aeVar3, AbstractC17740ae<? extends T> aeVar4) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        return m15334a((Object[]) new AbstractC17740ae[]{aeVar, aeVar2, aeVar3, aeVar4}).m15212d(Functions.m16992a(), true, 4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public static <T> AbstractC18590z<T> m15166f(AbstractC17740ae<? extends T>... aeVarArr) {
        return m15334a((Object[]) aeVarArr).m15212d(Functions.m16992a(), true, aeVarArr.length);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public static <T> AbstractC18590z<T> m15183f() {
        return C17793a.m17093a(C18285ba.f58163a);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC18590z<Integer> m15498a(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        } else if (i2 == 0) {
            return m15205e();
        } else {
            if (i2 == 1) {
                return m15369a(Integer.valueOf(i));
            }
            if (i + (i2 - 1) <= 2147483647L) {
                return C17793a.m17093a(new ObservableRange(i, i2));
            }
            throw new IllegalArgumentException("Integer overflow");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static AbstractC18590z<Long> m15490a(long j, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return m15205e();
        } else {
            if (j2 == 1) {
                return m15369a(Long.valueOf(j));
            }
            long j3 = (j2 - 1) + j;
            if (j <= 0 || j3 >= 0) {
                return C17793a.m17093a(new ObservableRangeLong(j, j2));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC17748ai<Boolean> m15221d(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2) {
        return m15438a(aeVar, aeVar2, C17871a.m16938a(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m15439a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar) {
        return m15438a(aeVar, aeVar2, dVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m15438a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(dVar, "isEqual is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17109a(new ObservableSequenceEqualSingle(aeVar, aeVar2, dVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m15454a(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, int i) {
        return m15438a(aeVar, aeVar2, C17871a.m16938a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public static <T> AbstractC18590z<T> m15222d(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableSwitchMap(aeVar, Functions.m16992a(), i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public static <T> AbstractC18590z<T> m15178f(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        return m15222d(aeVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public static <T> AbstractC18590z<T> m15160g(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar) {
        return m15197e(aeVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public static <T> AbstractC18590z<T> m15197e(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, int i) {
        C17871a.m16931a(aeVar, "sources is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableSwitchMap(aeVar, Functions.m16992a(), i, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: b */
    public static AbstractC18590z<Long> m15326b(long j, TimeUnit timeUnit) {
        return m15325b(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public static AbstractC18590z<Long> m15325b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableTimer(Math.max(j, 0L), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public static <T> AbstractC18590z<T> m15147h(AbstractC17740ae<T> aeVar) {
        C17871a.m16931a(aeVar, "source is null");
        C17871a.m16931a(aeVar, "onSubscribe is null");
        if (!(aeVar instanceof AbstractC18590z)) {
            return C17793a.m17093a(new C18262ao(aeVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, D> AbstractC18590z<T> m15348a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC17740ae<? extends T>> hVar, AbstractC17773g<? super D> gVar) {
        return m15347a((Callable) callable, (AbstractC17774h) hVar, (AbstractC17773g) gVar, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, D> AbstractC18590z<T> m15347a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC17740ae<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        C17871a.m16931a(callable, "resourceSupplier is null");
        C17871a.m16931a(hVar, "sourceSupplier is null");
        C17871a.m16931a(gVar, "disposer is null");
        return C17793a.m17093a(new ObservableUsing(callable, hVar, gVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public static <T> AbstractC18590z<T> m15136i(AbstractC17740ae<T> aeVar) {
        C17871a.m16931a(aeVar, "source is null");
        if (aeVar instanceof AbstractC18590z) {
            return C17793a.m17093a((AbstractC18590z) aeVar);
        }
        return C17793a.m17093a(new C18262ao(aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public static <T, R> AbstractC18590z<R> m15238c(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17093a(new ObservableZip(null, iterable, hVar, m15232d(), false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15433a(AbstractC17740ae<? extends AbstractC17740ae<? extends T>> aeVar, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(aeVar, "sources is null");
        return C17793a.m17093a(new C18323bu(aeVar, 16).m15097o(ObservableInternalHelper.m16755c(hVar)));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, R> AbstractC18590z<R> m15309b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15383a(Functions.m16989a((AbstractC17769c) cVar), false, m15232d(), aeVar, aeVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18590z<R> m15441a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar, boolean z) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15383a(Functions.m16989a((AbstractC17769c) cVar), z, m15232d(), aeVar, aeVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18590z<R> m15440a(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar, boolean z, int i) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        return m15383a(Functions.m16989a((AbstractC17769c) cVar), z, i, aeVar, aeVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, R> AbstractC18590z<R> m15310b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        return m15383a(Functions.m16983a((AbstractC17775i) iVar), false, m15232d(), aeVar, aeVar2, aeVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, R> AbstractC18590z<R> m15311b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        return m15383a(Functions.m16982a((AbstractC17776j) jVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, R> AbstractC18590z<R> m15312b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        return m15383a(Functions.m16981a((AbstractC17777k) kVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC18590z<R> m15313b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        return m15383a(Functions.m16980a((AbstractC17778l) lVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC18590z<R> m15314b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        return m15383a(Functions.m16979a((AbstractC17779m) mVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC18590z<R> m15315b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17740ae<? extends T8> aeVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        C17871a.m16931a(aeVar8, "source8 is null");
        return m15383a(Functions.m16978a((AbstractC17780n) nVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7, aeVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC18590z<R> m15316b(AbstractC17740ae<? extends T1> aeVar, AbstractC17740ae<? extends T2> aeVar2, AbstractC17740ae<? extends T3> aeVar3, AbstractC17740ae<? extends T4> aeVar4, AbstractC17740ae<? extends T5> aeVar5, AbstractC17740ae<? extends T6> aeVar6, AbstractC17740ae<? extends T7> aeVar7, AbstractC17740ae<? extends T8> aeVar8, AbstractC17740ae<? extends T9> aeVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(aeVar, "source1 is null");
        C17871a.m16931a(aeVar2, "source2 is null");
        C17871a.m16931a(aeVar3, "source3 is null");
        C17871a.m16931a(aeVar4, "source4 is null");
        C17871a.m16931a(aeVar5, "source5 is null");
        C17871a.m16931a(aeVar6, "source6 is null");
        C17871a.m16931a(aeVar7, "source7 is null");
        C17871a.m16931a(aeVar8, "source8 is null");
        C17871a.m16931a(aeVar9, "source9 is null");
        return m15383a(Functions.m16977a((AbstractC17781o) oVar), false, m15232d(), aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7, aeVar8, aeVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15383a(AbstractC17774h<? super Object[], ? extends R> hVar, boolean z, int i, AbstractC17740ae<? extends T>... aeVarArr) {
        if (aeVarArr.length == 0) {
            return m15205e();
        }
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableZip(aeVarArr, null, hVar, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public static <T, R> AbstractC18590z<R> m15370a(Iterable<? extends AbstractC17740ae<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableZip(null, iterable, hVar, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<Boolean> m15382a(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17109a(new C18349f(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC18590z<T> m15127j(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15337a(this, aeVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<Boolean> m15287b(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17109a(new C18353h(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final <R> R m15462a(@AbstractC17758e AbstractC17736aa<T, ? extends R> aaVar) {
        return (R) ((AbstractC17736aa) C17871a.m16931a(aaVar, "converter is null")).m17307a(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final T m15165g() {
        C17876d dVar = new C17876d();
        subscribe(dVar);
        T a = dVar.m16924a();
        if (a != null) {
            return a;
        }
        throw new NoSuchElementException();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final T m15278b(T t) {
        C17876d dVar = new C17876d();
        subscribe(dVar);
        T a = dVar.m16924a();
        return a != null ? a : t;
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final void m15298b(AbstractC17773g<? super T> gVar) {
        Iterator<T> it2 = m15151h().iterator();
        while (it2.hasNext()) {
            try {
                gVar.accept(it2.next());
            } catch (Throwable th) {
                C17797a.m17024b(th);
                ((AbstractC17789b) it2).dispose();
                throw ExceptionHelper.m16589a(th);
            }
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final Iterable<T> m15151h() {
        return m15499a(m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final Iterable<T> m15499a(int i) {
        C17871a.m16936a(i, "bufferSize");
        return new BlockingObservableIterable(this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final T m15139i() {
        C17877e eVar = new C17877e();
        subscribe(eVar);
        T a = eVar.m16924a();
        if (a != null) {
            return a;
        }
        throw new NoSuchElementException();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final T m15237c(T t) {
        C17877e eVar = new C17877e();
        subscribe(eVar);
        T a = eVar.m16924a();
        return a != null ? a : t;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final Iterable<T> m15130j() {
        return new C18283b(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final Iterable<T> m15208d(T t) {
        return new C18341c(this, t);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final Iterable<T> m15123k() {
        return new C18344d(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final T m15117l() {
        T c = m15513I().m15733c();
        if (c != null) {
            return c;
        }
        throw new NoSuchElementException();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final T m15186e(T t) {
        return m15118k((AbstractC18590z<T>) t).m17206d();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final Future<T> m15111m() {
        return (Future) m15176f((AbstractC18590z<T>) new FutureC17880h());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: n */
    public final void m15106n() {
        C18356j.m16696a(this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final void m15248c(AbstractC17773g<? super T> gVar) {
        C18356j.m16694a(this, gVar, Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final void m15415a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        C18356j.m16694a(this, gVar, gVar2, Functions.f56466c);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final void m15414a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        C18356j.m16694a(this, gVar, gVar2, aVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final void m15251c(AbstractC17742ag<? super T> agVar) {
        C18356j.m16695a(this, agVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<List<T>> m15333b(int i) {
        return m15332b(i, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<List<T>> m15332b(int i, int i2) {
        return (AbstractC18590z<List<T>>) m15497a(i, i2, ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18590z<U> m15497a(int i, int i2, Callable<U> callable) {
        C17871a.m16936a(i, "count");
        C17871a.m16936a(i2, C3917u.f11561a);
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17093a(new ObservableBuffer(this, i, i2, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18590z<U> m15492a(int i, Callable<U> callable) {
        return m15497a(i, i, callable);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: b */
    public final AbstractC18590z<List<T>> m15328b(long j, long j2, TimeUnit timeUnit) {
        return (AbstractC18590z<List<T>>) m15483a(j, j2, timeUnit, C17800b.m17022a(), ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC18590z<List<T>> m15327b(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return (AbstractC18590z<List<T>>) m15483a(j, j2, timeUnit, ahVar, ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18590z<U> m15483a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, Callable<U> callable) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17093a(new C18363m(this, j, j2, timeUnit, ahVar, callable, Integer.MAX_VALUE, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: c */
    public final AbstractC18590z<List<T>> m15261c(long j, TimeUnit timeUnit) {
        return m15472a(j, timeUnit, C17800b.m17022a(), Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18590z<List<T>> m15478a(long j, TimeUnit timeUnit, int i) {
        return m15472a(j, timeUnit, C17800b.m17022a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<List<T>> m15472a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return (AbstractC18590z<List<T>>) m15471a(j, timeUnit, ahVar, i, (Callable) ArrayListSupplier.asCallable(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18590z<U> m15471a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, Callable<U> callable, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        C17871a.m16936a(i, "count");
        return C17793a.m17093a(new C18363m(this, j, j, timeUnit, ahVar, callable, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18590z<List<T>> m15260c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return (AbstractC18590z<List<T>>) m15471a(j, timeUnit, ahVar, Integer.MAX_VALUE, (Callable) ArrayListSupplier.asCallable(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <TOpening, TClosing> AbstractC18590z<List<T>> m15307b(AbstractC17740ae<? extends TOpening> aeVar, AbstractC17774h<? super TOpening, ? extends AbstractC17740ae<? extends TClosing>> hVar) {
        return (AbstractC18590z<List<T>>) m15429a((AbstractC17740ae) aeVar, (AbstractC17774h) hVar, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <TOpening, TClosing, U extends Collection<? super T>> AbstractC18590z<U> m15429a(AbstractC17740ae<? extends TOpening> aeVar, AbstractC17774h<? super TOpening, ? extends AbstractC17740ae<? extends TClosing>> hVar, Callable<U> callable) {
        C17871a.m16931a(aeVar, "openingIndicator is null");
        C17871a.m16931a(hVar, "closingIndicator is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17093a(new ObservableBufferBoundary(this, aeVar, hVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final <B> AbstractC18590z<List<T>> m15120k(AbstractC17740ae<B> aeVar) {
        return (AbstractC18590z<List<T>>) m15428a((AbstractC17740ae) aeVar, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <B> AbstractC18590z<List<T>> m15177f(AbstractC17740ae<B> aeVar, int i) {
        C17871a.m16936a(i, "initialCapacity");
        return (AbstractC18590z<List<T>>) m15428a((AbstractC17740ae) aeVar, (Callable) Functions.m16991a(i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <B, U extends Collection<? super T>> AbstractC18590z<U> m15428a(AbstractC17740ae<B> aeVar, Callable<U> callable) {
        C17871a.m16931a(aeVar, "boundary is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17093a(new C18360l(this, aeVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <B> AbstractC18590z<List<T>> m15207d(Callable<? extends AbstractC17740ae<B>> callable) {
        return (AbstractC18590z<List<T>>) m15346a((Callable) callable, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <B, U extends Collection<? super T>> AbstractC18590z<U> m15346a(Callable<? extends AbstractC17740ae<B>> callable, Callable<U> callable2) {
        C17871a.m16931a(callable, "boundarySupplier is null");
        C17871a.m16931a(callable2, "bufferSupplier is null");
        return C17793a.m17093a(new C18357k(this, callable, callable2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final AbstractC18590z<T> m15101o() {
        return ObservableCache.m16780a((AbstractC18590z) this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18590z<T> m15266c(int i) {
        return ObservableCache.m16779a((AbstractC18590z) this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U> AbstractC18590z<U> m15377a(Class<U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return (AbstractC18590z<U>) m15073u(Functions.m16976a((Class) cls));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <U> AbstractC17748ai<U> m15274b(Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        C17871a.m16931a(callable, "initialValueSupplier is null");
        C17871a.m16931a(bVar, "collector is null");
        return C17793a.m17109a(new C18371o(this, callable, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U> AbstractC17748ai<U> m15368a(U u, AbstractC17768b<? super U, ? super T> bVar) {
        C17871a.m16931a(u, "initialValue is null");
        return m15274b(Functions.m16975a(u), bVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15426a(AbstractC17741af<? super T, ? extends R> afVar) {
        return m15136i(((AbstractC17741af) C17871a.m16931a(afVar, "composer is null")).apply(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15411a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15410a(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15410a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17093a(new ObservableConcatMap(this, hVar, i, ErrorMode.IMMEDIATE));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m15205e();
        }
        return ObservableScalarXMap.m16725a(call, hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <R> AbstractC18590z<R> m15295b(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15404a((AbstractC17774h) hVar, m15232d(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15404a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        if (this instanceof AbstractCallableC17829m) {
            Object call = ((AbstractCallableC17829m) this).call();
            if (call == null) {
                return m15205e();
            }
            return ObservableScalarXMap.m16725a(call, hVar);
        }
        return C17793a.m17093a(new ObservableConcatMap(this, hVar, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <R> AbstractC18590z<R> m15247c(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15409a(hVar, Integer.MAX_VALUE, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15409a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapEager(this, hVar, ErrorMode.IMMEDIATE, i, i2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15386a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, boolean z) {
        return m15408a(hVar, Integer.MAX_VALUE, m15232d(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15408a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i, int i2, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapEager(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i, i2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: d */
    public final AbstractC17725a m15215d(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m15294b(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC17725a m15294b(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17112a(new ObservableConcatMapCompletable(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: e */
    public final AbstractC17725a m15191e(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m15385a((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC17725a m15289b(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        return m15385a(hVar, z, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC17725a m15385a(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17112a(new ObservableConcatMapCompletable(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <U> AbstractC18590z<U> m15173f(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new C18252ai(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <U> AbstractC18590z<U> m15246c(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return (AbstractC18590z<U>) m15410a(ObservableInternalHelper.m16757b(hVar), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: g */
    public final <R> AbstractC18590z<R> m15157g(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m15214d(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: d */
    public final <R> AbstractC18590z<R> m15214d(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapMaybe(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: h */
    public final <R> AbstractC18590z<R> m15145h(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m15288b((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: c */
    public final <R> AbstractC18590z<R> m15243c(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z) {
        return m15288b(hVar, z, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final <R> AbstractC18590z<R> m15288b(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapMaybe(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: i */
    public final <R> AbstractC18590z<R> m15134i(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m15190e(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: e */
    public final <R> AbstractC18590z<R> m15190e(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapSingle(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: j */
    public final <R> AbstractC18590z<R> m15125j(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m15242c((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: d */
    public final <R> AbstractC18590z<R> m15213d(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z) {
        return m15242c(hVar, z, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: c */
    public final <R> AbstractC18590z<R> m15242c(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17093a(new ObservableConcatMapSingle(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final AbstractC18590z<T> m15114l(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15455a((AbstractC17740ae) this, (AbstractC17740ae) aeVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC18590z<T> m15422a(@AbstractC17758e AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17093a(new ObservableConcatWithSingle(this, aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC18590z<T> m15378a(@AbstractC17758e AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17093a(new ObservableConcatWithMaybe(this, wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC18590z<T> m15379a(@AbstractC17758e AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17093a(new ObservableConcatWithCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC17748ai<Boolean> m15168f(Object obj) {
        C17871a.m16931a(obj, "element is null");
        return m15287b((AbstractC17784r) Functions.m16964c(obj));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: p */
    public final AbstractC17748ai<Long> m15096p() {
        return C17793a.m17109a(new C18375q(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final <U> AbstractC18590z<T> m15119k(AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
        C17871a.m16931a(hVar, "debounceSelector is null");
        return C17793a.m17093a(new C18377r(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: d */
    public final AbstractC18590z<T> m15227d(long j, TimeUnit timeUnit) {
        return m15226d(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: d */
    public final AbstractC18590z<T> m15226d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableDebounceTimed(this, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC18590z<T> m15152g(T t) {
        C17871a.m16931a((Object) t, "defaultItem is null");
        return m15077t(m15369a(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final <U> AbstractC18590z<T> m15113l(AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
        C17871a.m16931a(hVar, "itemDelay is null");
        return (AbstractC18590z<T>) m15097o(ObservableInternalHelper.m16765a(hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: e */
    public final AbstractC18590z<T> m15202e(long j, TimeUnit timeUnit) {
        return m15466a(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18590z<T> m15464a(long j, TimeUnit timeUnit, boolean z) {
        return m15466a(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: e */
    public final AbstractC18590z<T> m15201e(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15466a(j, timeUnit, ahVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15466a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new C18381t(this, j, timeUnit, ahVar, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <U, V> AbstractC18590z<T> m15252c(AbstractC17740ae<U> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar) {
        return m15108m(aeVar).m15113l((AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final <U> AbstractC18590z<T> m15108m(AbstractC17740ae<U> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return C17793a.m17093a(new C18386u(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: f */
    public final AbstractC18590z<T> m15180f(long j, TimeUnit timeUnit) {
        return m15179f(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: f */
    public final AbstractC18590z<T> m15179f(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15108m(m15325b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: q */
    public final <T2> AbstractC18590z<T2> m15091q() {
        return C17793a.m17093a(new C18389v(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: r */
    public final AbstractC18590z<T> m15086r() {
        return m15387a((AbstractC17774h) Functions.m16992a(), (Callable) Functions.m16960g());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: m */
    public final <K> AbstractC18590z<T> m15107m(AbstractC17774h<? super T, K> hVar) {
        return m15387a((AbstractC17774h) hVar, (Callable) Functions.m16960g());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <K> AbstractC18590z<T> m15387a(AbstractC17774h<? super T, K> hVar, Callable<? extends Collection<? super K>> callable) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(callable, "collectionSupplier is null");
        return C17793a.m17093a(new C18393x(this, hVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: s */
    public final AbstractC18590z<T> m15081s() {
        return m15102n(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: n */
    public final <K> AbstractC18590z<T> m15102n(AbstractC17774h<? super T, K> hVar) {
        C17871a.m16931a(hVar, "keySelector is null");
        return C17793a.m17093a(new C18395y(this, hVar, C17871a.m16938a()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15419a(AbstractC17770d<? super T, ? super T> dVar) {
        C17871a.m16931a(dVar, "comparer is null");
        return C17793a.m17093a(new C18395y(this, Functions.m16992a(), dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18590z<T> m15216d(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onAfterNext is null");
        return C17793a.m17093a(new C18397z(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15421a(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return m15413a((AbstractC17773g) Functions.m16971b(), Functions.m16971b(), Functions.f56466c, aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<T> m15302b(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return C17793a.m17093a(new ObservableDoFinally(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18590z<T> m15249c(AbstractC17767a aVar) {
        return m15416a(Functions.m16971b(), aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18590z<T> m15217d(AbstractC17767a aVar) {
        return m15413a((AbstractC17773g) Functions.m16971b(), Functions.m16971b(), aVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    private AbstractC18590z<T> m15413a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16931a(aVar2, "onAfterTerminate is null");
        return C17793a.m17093a(new C18239aa(this, gVar, gVar2, aVar, aVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<T> m15192e(AbstractC17773g<? super C18589y<T>> gVar) {
        C17871a.m16931a(gVar, "consumer is null");
        return m15413a((AbstractC17773g) Functions.m16987a((AbstractC17773g) gVar), (AbstractC17773g<? super Throwable>) Functions.m16969b((AbstractC17773g) gVar), Functions.m16965c((AbstractC17773g) gVar), Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18590z<T> m15219d(AbstractC17742ag<? super T> agVar) {
        C17871a.m16931a(agVar, "observer is null");
        return m15413a((AbstractC17773g) ObservableInternalHelper.m16768a(agVar), (AbstractC17773g<? super Throwable>) ObservableInternalHelper.m16758b(agVar), ObservableInternalHelper.m16756c(agVar), Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18590z<T> m15174f(AbstractC17773g<? super Throwable> gVar) {
        return m15413a((AbstractC17773g) Functions.m16971b(), gVar, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15416a(AbstractC17773g<? super AbstractC17789b> gVar, AbstractC17767a aVar) {
        C17871a.m16931a(gVar, "onSubscribe is null");
        C17871a.m16931a(aVar, "onDispose is null");
        return C17793a.m17093a(new C18241ab(this, gVar, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC18590z<T> m15158g(AbstractC17773g<? super T> gVar) {
        return m15413a((AbstractC17773g) gVar, Functions.m16971b(), Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC18590z<T> m15146h(AbstractC17773g<? super AbstractC17789b> gVar) {
        return m15416a(gVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<T> m15193e(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onTerminate is null");
        return m15413a((AbstractC17773g) Functions.m16971b(), Functions.m16990a(aVar), aVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15491a(long j) {
        if (j >= 0) {
            return C17793a.m17095a(new C18244ad(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<T> m15480a(long j, T t) {
        if (j >= 0) {
            C17871a.m16931a((Object) t, "defaultItem is null");
            return C17793a.m17109a(new C18246ae(this, j, t));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<T> m15330b(long j) {
        if (j >= 0) {
            return C17793a.m17109a(new C18246ae(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18590z<T> m15241c(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17093a(new C18250ah(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: t */
    public final AbstractC18571q<T> m15078t() {
        return m15491a(0L);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC17748ai<T> m15140h(T t) {
        return m15480a(0L, (long) t);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: u */
    public final AbstractC17748ai<T> m15075u() {
        return m15330b(0L);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final <R> AbstractC18590z<R> m15097o(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15189e((AbstractC17774h) hVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <R> AbstractC18590z<R> m15189e(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, boolean z) {
        return m15212d(hVar, z, Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <R> AbstractC18590z<R> m15212d(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, boolean z, int i) {
        return m15384a(hVar, z, i, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15384a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, boolean z, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "bufferSize");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17093a(new ObservableFlatMap(this, hVar, z, i, i2));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m15205e();
        }
        return ObservableScalarXMap.m16725a(call, hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15392a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends R>> hVar2, Callable<? extends AbstractC17740ae<? extends R>> callable) {
        C17871a.m16931a(hVar, "onNextMapper is null");
        C17871a.m16931a(hVar2, "onErrorMapper is null");
        C17871a.m16931a(callable, "onCompleteSupplier is null");
        return m15223d((AbstractC17740ae) new C18279ay(this, hVar, hVar2, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15391a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, AbstractC17774h<Throwable, ? extends AbstractC17740ae<? extends R>> hVar2, Callable<? extends AbstractC17740ae<? extends R>> callable, int i) {
        C17871a.m16931a(hVar, "onNextMapper is null");
        C17871a.m16931a(hVar2, "onErrorMapper is null");
        C17871a.m16931a(callable, "onCompleteSupplier is null");
        return m15320b(new C18279ay(this, hVar, hVar2, callable), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <R> AbstractC18590z<R> m15172f(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i) {
        return m15384a((AbstractC17774h) hVar, false, i, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15398a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        return m15394a((AbstractC17774h) hVar, (AbstractC17769c) cVar, false, m15232d(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15396a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return m15394a(hVar, cVar, z, m15232d(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15395a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return m15394a(hVar, cVar, z, i, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15394a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "combiner is null");
        return m15384a(ObservableInternalHelper.m16763a(hVar, cVar), z, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15397a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, int i) {
        return m15394a((AbstractC17774h) hVar, (AbstractC17769c) cVar, false, i, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: p */
    public final AbstractC17725a m15092p(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m15171f((AbstractC17774h) hVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC17725a m15171f(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new ObservableFlatMapCompletableCompletable(this, hVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: q */
    public final <U> AbstractC18590z<U> m15087q(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new C18252ai(this, hVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <U, V> AbstractC18590z<V> m15292b(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends V> cVar) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return (AbstractC18590z<V>) m15394a((AbstractC17774h) ObservableInternalHelper.m16757b(hVar), (AbstractC17769c) cVar, false, m15232d(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: r */
    public final <R> AbstractC18590z<R> m15082r(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m15155g((AbstractC17774h) hVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final <R> AbstractC18590z<R> m15155g(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableFlatMapMaybe(this, hVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: s */
    public final <R> AbstractC18590z<R> m15079s(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m15143h((AbstractC17774h) hVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final <R> AbstractC18590z<R> m15143h(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableFlatMapSingle(this, hVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC17789b m15135i(AbstractC17773g<? super T> gVar) {
        return m15126j((AbstractC17773g) gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17789b m15211d(AbstractC17784r<? super T> rVar) {
        return m15380a((AbstractC17784r) rVar, (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m15381a(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar) {
        return m15380a((AbstractC17784r) rVar, gVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m15380a(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar, AbstractC17767a aVar) {
        C17871a.m16931a(rVar, "onNext is null");
        C17871a.m16931a(gVar, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        ForEachWhileObserver forEachWhileObserver = new ForEachWhileObserver(rVar, gVar, aVar);
        subscribe(forEachWhileObserver);
        return forEachWhileObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: t */
    public final <K> AbstractC18590z<AbstractC17787b<K, T>> m15076t(AbstractC17774h<? super T, ? extends K> hVar) {
        return (AbstractC18590z<AbstractC17787b<K, T>>) m15388a((AbstractC17774h) hVar, (AbstractC17774h) Functions.m16992a(), false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final <K> AbstractC18590z<AbstractC17787b<K, T>> m15132i(AbstractC17774h<? super T, ? extends K> hVar, boolean z) {
        return (AbstractC18590z<AbstractC17787b<K, T>>) m15388a(hVar, Functions.m16992a(), z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <K, V> AbstractC18590z<AbstractC17787b<K, V>> m15393a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        return m15388a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <K, V> AbstractC18590z<AbstractC17787b<K, V>> m15389a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, boolean z) {
        return m15388a(hVar, hVar2, z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <K, V> AbstractC18590z<AbstractC17787b<K, V>> m15388a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, boolean z, int i) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableGroupBy(this, hVar, hVar2, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC18590z<R> m15430a(AbstractC17740ae<? extends TRight> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super T, ? super AbstractC18590z<TRight>, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "other is null");
        C17871a.m16931a(hVar, "leftEnd is null");
        C17871a.m16931a(hVar2, "rightEnd is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return C17793a.m17093a(new ObservableGroupJoin(this, aeVar, hVar, hVar2, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: v */
    public final AbstractC18590z<T> m15072v() {
        return C17793a.m17093a(new C18265aq(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: w */
    public final AbstractC17725a m15069w() {
        return C17793a.m17112a(new C18269as(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: x */
    public final AbstractC17748ai<Boolean> m15067x() {
        return m15382a((AbstractC17784r) Functions.m16963d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC18590z<R> m15305b(AbstractC17740ae<? extends TRight> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super T, ? super TRight, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "other is null");
        C17871a.m16931a(hVar, "leftEnd is null");
        C17871a.m16931a(hVar2, "rightEnd is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return C17793a.m17093a(new ObservableJoin(this, aeVar, hVar, hVar2, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: y */
    public final AbstractC18571q<T> m15065y() {
        return C17793a.m17095a(new C18272au(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final AbstractC17748ai<T> m15131i(T t) {
        C17871a.m16931a((Object) t, "defaultItem is null");
        return C17793a.m17109a(new C18274av(this, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: z */
    public final AbstractC17748ai<T> m15063z() {
        return C17793a.m17109a(new C18274av(this, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15460a(AbstractC17739ad<? extends R, ? super T> adVar) {
        C17871a.m16931a(adVar, "onLift is null");
        return C17793a.m17093a(new C18276aw(this, adVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: u */
    public final <R> AbstractC18590z<R> m15073u(AbstractC17774h<? super T, ? extends R> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new C18277ax(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: A */
    public final AbstractC18590z<C18589y<T>> m15529A() {
        return C17793a.m17093a(new C18281az(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: n */
    public final AbstractC18590z<T> m15103n(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15319b(this, aeVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC18590z<T> m15303b(@AbstractC17758e AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17093a(new ObservableMergeWithSingle(this, aoVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC18590z<T> m15285b(@AbstractC17758e AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17093a(new ObservableMergeWithMaybe(this, wVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC18590z<T> m15286b(@AbstractC17758e AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17093a(new ObservableMergeWithCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15425a(AbstractC17743ah ahVar) {
        return m15423a(ahVar, false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15424a(AbstractC17743ah ahVar, boolean z) {
        return m15423a(ahVar, z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15423a(AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableObserveOn(this, ahVar, z, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <U> AbstractC18590z<U> m15284b(Class<U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return m15241c((AbstractC17784r) Functions.m16968b((Class) cls)).m15377a((Class) cls);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: v */
    public final AbstractC18590z<T> m15070v(AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends T>> hVar) {
        C17871a.m16931a(hVar, "resumeFunction is null");
        return C17793a.m17093a(new C18286bb(this, hVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: o */
    public final AbstractC18590z<T> m15098o(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "next is null");
        return m15070v(Functions.m16967b(aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: w */
    public final AbstractC18590z<T> m15068w(AbstractC17774h<? super Throwable, ? extends T> hVar) {
        C17871a.m16931a(hVar, "valueSupplier is null");
        return C17793a.m17093a(new C18288bc(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC18590z<T> m15124j(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m15068w(Functions.m16967b(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: p */
    public final AbstractC18590z<T> m15093p(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "next is null");
        return C17793a.m17093a(new C18286bb(this, Functions.m16967b(aeVar), true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: B */
    public final AbstractC18590z<T> m15527B() {
        return C17793a.m17093a(new C18391w(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: C */
    public final AbstractC17786a<T> m15525C() {
        return ObservablePublish.m16742w(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: x */
    public final <R> AbstractC18590z<R> m15066x(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar) {
        C17871a.m16931a(hVar, "selector is null");
        return C17793a.m17093a(new ObservablePublishSelector(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18571q<T> m15420a(AbstractC17769c<T, T, T> cVar) {
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17095a(new C18290bd(this, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <R> AbstractC17748ai<R> m15367a(R r, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(r, "seed is null");
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17109a(new C18292be(this, r, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <R> AbstractC17748ai<R> m15273b(Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(callable, "seedSupplier is null");
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17109a(new C18294bf(this, callable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: D */
    public final AbstractC18590z<T> m15523D() {
        return m15264c(Long.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final AbstractC18590z<T> m15264c(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("times >= 0 required but it was " + j);
        } else if (j == 0) {
            return m15205e();
        } else {
            return C17793a.m17093a(new ObservableRepeat(this, j));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15418a(AbstractC17771e eVar) {
        C17871a.m16931a(eVar, "stop is null");
        return C17793a.m17093a(new ObservableRepeatUntil(this, eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: y */
    public final AbstractC18590z<T> m15064y(AbstractC17774h<? super AbstractC18590z<Object>, ? extends AbstractC17740ae<?>> hVar) {
        C17871a.m16931a(hVar, "handler is null");
        return C17793a.m17093a(new ObservableRepeatWhen(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: E */
    public final AbstractC17786a<T> m15521E() {
        return ObservableReplay.m16730w(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: z */
    public final <R> AbstractC18590z<R> m15062z(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar) {
        C17871a.m16931a(hVar, "selector is null");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16762a(this), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final <R> AbstractC18590z<R> m15156g(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, int i) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16936a(i, "bufferSize");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16761a(this, i), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15407a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, int i, long j, TimeUnit timeUnit) {
        return m15406a(hVar, i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15406a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16760a(this, i, j, timeUnit, ahVar), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15405a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, int i, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16761a(this, i), ObservableInternalHelper.m16764a(hVar, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15402a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, long j, TimeUnit timeUnit) {
        return m15401a(hVar, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15401a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16759a(this, j, timeUnit, ahVar), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final <R> AbstractC18590z<R> m15399a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16732a(ObservableInternalHelper.m16762a(this), ObservableInternalHelper.m16764a(hVar, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC17786a<T> m15231d(int i) {
        C17871a.m16936a(i, "bufferSize");
        return ObservableReplay.m16731h(this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC17786a<T> m15495a(int i, long j, TimeUnit timeUnit) {
        return m15494a(i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17786a<T> m15494a(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16735a(this, j, timeUnit, ahVar, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC17786a<T> m15493a(int i, AbstractC17743ah ahVar) {
        C17871a.m16936a(i, "bufferSize");
        return ObservableReplay.m16733a((AbstractC17786a) m15231d(i), ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: g */
    public final AbstractC17786a<T> m15162g(long j, TimeUnit timeUnit) {
        return m15161g(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: g */
    public final AbstractC17786a<T> m15161g(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16736a(this, j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC17786a<T> m15304b(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return ObservableReplay.m16733a((AbstractC17786a) m15521E(), ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: F */
    public final AbstractC18590z<T> m15519F() {
        return m15481a(Long.MAX_VALUE, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<T> m15300b(AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        C17871a.m16931a(dVar, "predicate is null");
        return C17793a.m17093a(new ObservableRetryBiPredicate(this, dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18590z<T> m15230d(long j) {
        return m15481a(j, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15481a(long j, AbstractC17784r<? super Throwable> rVar) {
        if (j >= 0) {
            C17871a.m16931a(rVar, "predicate is null");
            return C17793a.m17093a(new ObservableRetryPredicate(this, j, rVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<T> m15188e(AbstractC17784r<? super Throwable> rVar) {
        return m15481a(Long.MAX_VALUE, rVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<T> m15299b(AbstractC17771e eVar) {
        C17871a.m16931a(eVar, "stop is null");
        return m15481a(Long.MAX_VALUE, Functions.m16988a(eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: A */
    public final AbstractC18590z<T> m15528A(AbstractC17774h<? super AbstractC18590z<Throwable>, ? extends AbstractC17740ae<?>> hVar) {
        C17871a.m16931a(hVar, "handler is null");
        return C17793a.m17093a(new ObservableRetryWhen(this, hVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final void m15195e(AbstractC17742ag<? super T> agVar) {
        C17871a.m16931a(agVar, "s is null");
        if (agVar instanceof C18559k) {
            subscribe(agVar);
        } else {
            subscribe(new C18559k(agVar));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: h */
    public final AbstractC18590z<T> m15149h(long j, TimeUnit timeUnit) {
        return m15148h(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: b */
    public final AbstractC18590z<T> m15322b(long j, TimeUnit timeUnit, boolean z) {
        return m15324b(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: h */
    public final AbstractC18590z<T> m15148h(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableSampleTimed(this, j, timeUnit, ahVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC18590z<T> m15324b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableSampleTimed(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: q */
    public final <U> AbstractC18590z<T> m15088q(AbstractC17740ae<U> aeVar) {
        C17871a.m16931a(aeVar, "sampler is null");
        return C17793a.m17093a(new ObservableSampleWithObservable(this, aeVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U> AbstractC18590z<T> m15427a(AbstractC17740ae<U> aeVar, boolean z) {
        C17871a.m16931a(aeVar, "sampler is null");
        return C17793a.m17093a(new ObservableSampleWithObservable(this, aeVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<T> m15301b(AbstractC17769c<T, T, T> cVar) {
        C17871a.m16931a(cVar, "accumulator is null");
        return C17793a.m17093a(new C18295bg(this, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <R> AbstractC18590z<R> m15277b(R r, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(r, "seed is null");
        return m15235c(Functions.m16975a(r), cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <R> AbstractC18590z<R> m15235c(Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(callable, "seedSupplier is null");
        C17871a.m16931a(cVar, "accumulator is null");
        return C17793a.m17093a(new C18297bh(this, callable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: G */
    public final AbstractC18590z<T> m15517G() {
        return C17793a.m17093a(new C18299bi(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: H */
    public final AbstractC18590z<T> m15515H() {
        return m15525C().m17138c();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: I */
    public final AbstractC18571q<T> m15513I() {
        return C17793a.m17095a(new C18300bj(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final AbstractC17748ai<T> m15118k(T t) {
        C17871a.m16931a((Object) t, "defaultItem is null");
        return C17793a.m17109a(new C18302bk(this, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: J */
    public final AbstractC17748ai<T> m15511J() {
        return C17793a.m17109a(new C18302bk(this, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<T> m15203e(long j) {
        if (j <= 0) {
            return C17793a.m17093a(this);
        }
        return C17793a.m17093a(new C18304bl(this, j));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: i */
    public final AbstractC18590z<T> m15138i(long j, TimeUnit timeUnit) {
        return m15083r(m15326b(j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: i */
    public final AbstractC18590z<T> m15137i(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15083r(m15325b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<T> m15204e(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
        } else if (i == 0) {
            return C17793a.m17093a(this);
        } else {
            return C17793a.m17093a(new ObservableSkipLast(this, i));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56397f)
    /* renamed from: j */
    public final AbstractC18590z<T> m15129j(long j, TimeUnit timeUnit) {
        return m15465a(j, timeUnit, C17800b.m17019c(), false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56397f)
    /* renamed from: c */
    public final AbstractC18590z<T> m15258c(long j, TimeUnit timeUnit, boolean z) {
        return m15465a(j, timeUnit, C17800b.m17019c(), z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: j */
    public final AbstractC18590z<T> m15128j(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15465a(j, timeUnit, ahVar, false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18590z<T> m15259c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        return m15465a(j, timeUnit, ahVar, z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15465a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableSkipLastTimed(this, j, timeUnit, ahVar, i << 1, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: r */
    public final <U> AbstractC18590z<T> m15083r(AbstractC17740ae<U> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return C17793a.m17093a(new C18306bm(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18590z<T> m15170f(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17093a(new C18309bn(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: K */
    public final AbstractC18590z<T> m15509K() {
        return m15502O().m17170n().m15073u(Functions.m16974a(Functions.m16959h())).m15087q(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<T> m15356a(Comparator<? super T> comparator) {
        C17871a.m16931a(comparator, "sortFunction is null");
        return m15502O().m17170n().m15073u(Functions.m16974a((Comparator) comparator)).m15087q(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC18590z<T> m15141h(Iterable<? extends T> iterable) {
        return m15270b(m15187e((Iterable) iterable), this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: s */
    public final AbstractC18590z<T> m15080s(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15270b(aeVar, this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: l */
    public final AbstractC18590z<T> m15112l(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m15270b(m15369a(t), this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<T> m15267b(T... tArr) {
        AbstractC18590z a = m15334a((Object[]) tArr);
        return a == m15205e() ? C17793a.m17093a(this) : m15270b(a, this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: L */
    public final AbstractC17789b m15507L() {
        return m15412a((AbstractC17773g) Functions.m16971b(), (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: j */
    public final AbstractC17789b m15126j(AbstractC17773g<? super T> gVar) {
        return m15412a((AbstractC17773g) gVar, (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17789b m15297b(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        return m15412a((AbstractC17773g) gVar, gVar2, Functions.f56466c, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17789b m15296b(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        return m15412a((AbstractC17773g) gVar, gVar2, aVar, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17789b m15412a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17773g<? super AbstractC17789b> gVar3) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16931a(gVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, gVar3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    @Override // io.reactivex.AbstractC17740ae
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    public final void subscribe(AbstractC17742ag<? super T> agVar) {
        C17871a.m16931a(agVar, "observer is null");
        try {
            AbstractC17742ag<? super T> a = C17793a.m17092a(this, agVar);
            C17871a.m16931a(a, "Plugin returned null Observer");
            mo409a((AbstractC17742ag) a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <E extends AbstractC17742ag<? super T>> E m15176f(E e) {
        subscribe(e);
        return e;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18590z<T> m15250c(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableSubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: t */
    public final AbstractC18590z<T> m15077t(AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return C17793a.m17093a(new C18311bo(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: B */
    public final <R> AbstractC18590z<R> m15526B(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15144h(hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final <R> AbstractC18590z<R> m15144h(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "bufferSize");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17093a(new ObservableSwitchMap(this, hVar, i, false));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m15205e();
        }
        return ObservableScalarXMap.m16725a(call, hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: C */
    public final AbstractC17725a m15524C(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new ObservableSwitchMapCompletable(this, hVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: D */
    public final AbstractC17725a m15522D(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new ObservableSwitchMapCompletable(this, hVar, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: E */
    public final <R> AbstractC18590z<R> m15520E(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableSwitchMapMaybe(this, hVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: F */
    public final <R> AbstractC18590z<R> m15518F(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableSwitchMapMaybe(this, hVar, true));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17758e
    @AbstractC17756c
    /* renamed from: G */
    public final <R> AbstractC18590z<R> m15516G(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableSwitchMapSingle(this, hVar, false));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17758e
    @AbstractC17756c
    /* renamed from: H */
    public final <R> AbstractC18590z<R> m15514H(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17093a(new ObservableSwitchMapSingle(this, hVar, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: I */
    public final <R> AbstractC18590z<R> m15512I(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        return m15133i(hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: i */
    public final <R> AbstractC18590z<R> m15133i(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "bufferSize");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17093a(new ObservableSwitchMap(this, hVar, i, true));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m15205e();
        }
        return ObservableScalarXMap.m16725a(call, hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18590z<T> m15181f(long j) {
        if (j >= 0) {
            return C17793a.m17093a(new C18313bp(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: k */
    public final AbstractC18590z<T> m15122k(long j, TimeUnit timeUnit) {
        return m15074u(m15326b(j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: k */
    public final AbstractC18590z<T> m15121k(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15074u(m15325b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final AbstractC18590z<T> m15182f(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
        } else if (i == 0) {
            return C17793a.m17093a(new C18267ar(this));
        } else {
            if (i == 1) {
                return C17793a.m17093a(new C18315bq(this));
            }
            return C17793a.m17093a(new ObservableTakeLast(this, i));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56397f)
    /* renamed from: c */
    public final AbstractC18590z<T> m15263c(long j, long j2, TimeUnit timeUnit) {
        return m15482a(j, j2, timeUnit, C17800b.m17019c(), false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: c */
    public final AbstractC18590z<T> m15262c(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15482a(j, j2, timeUnit, ahVar, false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15482a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        if (j >= 0) {
            return C17793a.m17093a(new ObservableTakeLastTimed(this, j, j2, timeUnit, ahVar, i, z));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56397f)
    /* renamed from: l */
    public final AbstractC18590z<T> m15116l(long j, TimeUnit timeUnit) {
        return m15323b(j, timeUnit, C17800b.m17019c(), false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56397f)
    /* renamed from: d */
    public final AbstractC18590z<T> m15224d(long j, TimeUnit timeUnit, boolean z) {
        return m15323b(j, timeUnit, C17800b.m17019c(), z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: l */
    public final AbstractC18590z<T> m15115l(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15323b(j, timeUnit, ahVar, false, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: d */
    public final AbstractC18590z<T> m15225d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        return m15323b(j, timeUnit, ahVar, z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: b */
    public final AbstractC18590z<T> m15323b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        return m15482a(Long.MAX_VALUE, j, timeUnit, ahVar, z, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: u */
    public final <U> AbstractC18590z<T> m15074u(AbstractC17740ae<U> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return C17793a.m17093a(new ObservableTakeUntil(this, aeVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC18590z<T> m15154g(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17093a(new C18317br(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC18590z<T> m15142h(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17093a(new C18319bs(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: m */
    public final AbstractC18590z<T> m15110m(long j, TimeUnit timeUnit) {
        return m15109m(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: m */
    public final AbstractC18590z<T> m15109m(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableThrottleFirstTimed(this, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: n */
    public final AbstractC18590z<T> m15105n(long j, TimeUnit timeUnit) {
        return m15149h(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: n */
    public final AbstractC18590z<T> m15104n(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15148h(j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    /* renamed from: o */
    public final AbstractC18590z<T> m15100o(long j, TimeUnit timeUnit) {
        return m15200e(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    /* renamed from: e */
    public final AbstractC18590z<T> m15199e(long j, TimeUnit timeUnit, boolean z) {
        return m15200e(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: o */
    public final AbstractC18590z<T> m15099o(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15200e(j, timeUnit, ahVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: e */
    public final AbstractC18590z<T> m15200e(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableThrottleLatest(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: p */
    public final AbstractC18590z<T> m15095p(long j, TimeUnit timeUnit) {
        return m15227d(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: p */
    public final AbstractC18590z<T> m15094p(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15226d(j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: M */
    public final AbstractC18590z<C17813d<T>> m15505M() {
        return m15340a(TimeUnit.MILLISECONDS, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final AbstractC18590z<C17813d<T>> m15218d(AbstractC17743ah ahVar) {
        return m15340a(TimeUnit.MILLISECONDS, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<C17813d<T>> m15341a(TimeUnit timeUnit) {
        return m15340a(timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<C17813d<T>> m15340a(TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new C18321bt(this, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: J */
    public final <V> AbstractC18590z<T> m15510J(AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar) {
        return m15306b((AbstractC17740ae) null, hVar, (AbstractC17740ae) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <V> AbstractC18590z<T> m15400a(AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar, AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15306b((AbstractC17740ae) null, hVar, aeVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: q */
    public final AbstractC18590z<T> m15090q(long j, TimeUnit timeUnit) {
        return m15474a(j, timeUnit, (AbstractC17740ae) null, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18590z<T> m15475a(long j, TimeUnit timeUnit, AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15474a(j, timeUnit, aeVar, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<T> m15467a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17740ae<? extends T> aeVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15474a(j, timeUnit, aeVar, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: q */
    public final AbstractC18590z<T> m15089q(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15474a(j, timeUnit, (AbstractC17740ae) null, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <U, V> AbstractC18590z<T> m15220d(AbstractC17740ae<U> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar) {
        C17871a.m16931a(aeVar, "firstTimeoutIndicator is null");
        return m15306b(aeVar, hVar, (AbstractC17740ae) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, V> AbstractC18590z<T> m15431a(AbstractC17740ae<U> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar, AbstractC17740ae<? extends T> aeVar2) {
        C17871a.m16931a(aeVar, "firstTimeoutIndicator is null");
        C17871a.m16931a(aeVar2, "other is null");
        return m15306b(aeVar, hVar, aeVar2);
    }

    /* renamed from: a */
    private AbstractC18590z<T> m15474a(long j, TimeUnit timeUnit, AbstractC17740ae<? extends T> aeVar, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "timeUnit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableTimeoutTimed(this, j, timeUnit, ahVar, aeVar));
    }

    /* renamed from: b */
    private <U, V> AbstractC18590z<T> m15306b(AbstractC17740ae<U> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar, AbstractC17740ae<? extends T> aeVar2) {
        C17871a.m16931a(hVar, "itemTimeoutIndicator is null");
        return C17793a.m17093a(new ObservableTimeout(this, aeVar, hVar, aeVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: N */
    public final AbstractC18590z<C17813d<T>> m15503N() {
        return m15271b(TimeUnit.MILLISECONDS, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final AbstractC18590z<C17813d<T>> m15194e(AbstractC17743ah ahVar) {
        return m15271b(TimeUnit.MILLISECONDS, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<C17813d<T>> m15272b(TimeUnit timeUnit) {
        return m15271b(timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<C17813d<T>> m15271b(TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return (AbstractC18590z<C17813d<T>>) m15073u(Functions.m16972a(timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: K */
    public final <R> R m15508K(AbstractC17774h<? super AbstractC18590z<T>, R> hVar) {
        try {
            return (R) ((AbstractC17774h) C17871a.m16931a(hVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: O */
    public final AbstractC17748ai<List<T>> m15502O() {
        return m15164g(16);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC17748ai<List<T>> m15164g(int i) {
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17109a(new C18325bv(this, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <U extends Collection<? super T>> AbstractC17748ai<U> m15185e(Callable<U> callable) {
        C17871a.m16931a(callable, "collectionSupplier is null");
        return C17793a.m17109a(new C18325bv(this, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: L */
    public final <K> AbstractC17748ai<Map<K, T>> m15506L(AbstractC17774h<? super T, ? extends K> hVar) {
        C17871a.m16931a(hVar, "keySelector is null");
        return (AbstractC17748ai<Map<K, T>>) m15274b(HashMapSupplier.asCallable(), Functions.m16986a((AbstractC17774h) hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <K, V> AbstractC17748ai<Map<K, V>> m15291b(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        return (AbstractC17748ai<Map<K, V>>) m15274b(HashMapSupplier.asCallable(), Functions.m16985a(hVar, hVar2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <K, V> AbstractC17748ai<Map<K, V>> m15290b(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<? extends Map<K, V>> callable) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16931a(callable, "mapSupplier is null");
        return (AbstractC17748ai<Map<K, V>>) m15274b(callable, Functions.m16985a(hVar, hVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: M */
    public final <K> AbstractC17748ai<Map<K, Collection<T>>> m15504M(AbstractC17774h<? super T, ? extends K> hVar) {
        return (AbstractC17748ai<Map<K, Collection<T>>>) m15390a((AbstractC17774h) hVar, (AbstractC17774h) Functions.m16992a(), (Callable) HashMapSupplier.asCallable(), (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m15245c(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        return m15390a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, (Callable) HashMapSupplier.asCallable(), (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m15390a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<? extends Map<K, Collection<V>>> callable, AbstractC17774h<? super K, ? extends Collection<? super V>> hVar3) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16931a(callable, "mapSupplier is null");
        C17871a.m16931a(hVar3, "collectionFactory is null");
        return (AbstractC17748ai<Map<K, Collection<V>>>) m15274b(callable, Functions.m16984a(hVar, hVar2, hVar3));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m15244c(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<Map<K, Collection<V>>> callable) {
        return m15390a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, (Callable) callable, (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final AbstractC18536j<T> m15463a(BackpressureStrategy backpressureStrategy) {
        C17996ah ahVar = new C17996ah(this);
        int i = C185911.f59212a[backpressureStrategy.ordinal()];
        if (i == 1) {
            return ahVar.m16023z();
        }
        if (i == 2) {
            return ahVar.m16518A();
        }
        if (i == 3) {
            return ahVar;
        }
        if (i != 4) {
            return ahVar.m16025y();
        }
        return C17793a.m17098a(new FlowableOnBackpressureError(ahVar));
    }

    /* renamed from: io.reactivex.z$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C185911 {

        /* renamed from: a */
        static final /* synthetic */ int[] f59212a = new int[BackpressureStrategy.values().length];

        static {
            try {
                f59212a[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59212a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59212a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59212a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: P */
    public final AbstractC17748ai<List<T>> m15501P() {
        return m15276b((Comparator) Functions.m16961f());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC17748ai<List<T>> m15276b(Comparator<? super T> comparator) {
        C17871a.m16931a(comparator, "comparator is null");
        return (AbstractC17748ai<List<T>>) m15502O().m17181h(Functions.m16974a((Comparator) comparator));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC17748ai<List<T>> m15355a(Comparator<? super T> comparator, int i) {
        C17871a.m16931a(comparator, "comparator is null");
        return (AbstractC17748ai<List<T>>) m15164g(i).m17181h(Functions.m16974a((Comparator) comparator));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: h */
    public final AbstractC17748ai<List<T>> m15150h(int i) {
        return m15355a(Functions.m16961f(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: f */
    public final AbstractC18590z<T> m15175f(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableUnsubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final AbstractC18590z<AbstractC18590z<T>> m15163g(long j) {
        return m15489a(j, j, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final AbstractC18590z<AbstractC18590z<T>> m15329b(long j, long j2) {
        return m15489a(j, j2, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15489a(long j, long j2, int i) {
        C17871a.m16934a(j, "count");
        C17871a.m16934a(j2, C3917u.f11561a);
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableWindow(this, j, j2, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: d */
    public final AbstractC18590z<AbstractC18590z<T>> m15229d(long j, long j2, TimeUnit timeUnit) {
        return m15484a(j, j2, timeUnit, C17800b.m17022a(), m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: d */
    public final AbstractC18590z<AbstractC18590z<T>> m15228d(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15484a(j, j2, timeUnit, ahVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15484a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        C17871a.m16934a(j, "timespan");
        C17871a.m16934a(j2, "timeskip");
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(timeUnit, "unit is null");
        return C17793a.m17093a(new C18332bx(this, j, j2, timeUnit, ahVar, Long.MAX_VALUE, i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: r */
    public final AbstractC18590z<AbstractC18590z<T>> m15085r(long j, TimeUnit timeUnit) {
        return m15469a(j, timeUnit, C17800b.m17022a(), Long.MAX_VALUE, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15477a(long j, TimeUnit timeUnit, long j2) {
        return m15469a(j, timeUnit, C17800b.m17022a(), j2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15476a(long j, TimeUnit timeUnit, long j2, boolean z) {
        return m15469a(j, timeUnit, C17800b.m17022a(), j2, z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: r */
    public final AbstractC18590z<AbstractC18590z<T>> m15084r(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m15469a(j, timeUnit, ahVar, Long.MAX_VALUE, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15470a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2) {
        return m15469a(j, timeUnit, ahVar, j2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15469a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2, boolean z) {
        return m15468a(j, timeUnit, ahVar, j2, z, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    /* renamed from: a */
    public final AbstractC18590z<AbstractC18590z<T>> m15468a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2, boolean z, int i) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16934a(j2, "count");
        return C17793a.m17093a(new C18332bx(this, j, j, timeUnit, ahVar, j2, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: v */
    public final <B> AbstractC18590z<AbstractC18590z<T>> m15071v(AbstractC17740ae<B> aeVar) {
        return m15159g(aeVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: g */
    public final <B> AbstractC18590z<AbstractC18590z<T>> m15159g(AbstractC17740ae<B> aeVar, int i) {
        C17871a.m16931a(aeVar, "boundary is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableWindowBoundary(this, aeVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: e */
    public final <U, V> AbstractC18590z<AbstractC18590z<T>> m15196e(AbstractC17740ae<U> aeVar, AbstractC17774h<? super U, ? extends AbstractC17740ae<V>> hVar) {
        return m15432a(aeVar, hVar, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, V> AbstractC18590z<AbstractC18590z<T>> m15432a(AbstractC17740ae<U> aeVar, AbstractC17774h<? super U, ? extends AbstractC17740ae<V>> hVar, int i) {
        C17871a.m16931a(aeVar, "openingIndicator is null");
        C17871a.m16931a(hVar, "closingIndicator is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new C18327bw(this, aeVar, hVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: f */
    public final <B> AbstractC18590z<AbstractC18590z<T>> m15167f(Callable<? extends AbstractC17740ae<B>> callable) {
        return m15353a(callable, m15232d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <B> AbstractC18590z<AbstractC18590z<T>> m15353a(Callable<? extends AbstractC17740ae<B>> callable, int i) {
        C17871a.m16931a(callable, "boundary is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17093a(new ObservableWindowBoundarySupplier(this, callable, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15436a(AbstractC17740ae<? extends U> aeVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "other is null");
        C17871a.m16931a(cVar, "combiner is null");
        return C17793a.m17093a(new ObservableWithLatestFrom(this, cVar, aeVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <T1, T2, R> AbstractC18590z<R> m15437a(AbstractC17740ae<T1> aeVar, AbstractC17740ae<T2> aeVar2, AbstractC17775i<? super T, ? super T1, ? super T2, R> iVar) {
        C17871a.m16931a(aeVar, "o1 is null");
        C17871a.m16931a(aeVar2, "o2 is null");
        C17871a.m16931a(iVar, "combiner is null");
        return m15233c(new AbstractC17740ae[]{aeVar, aeVar2}, Functions.m16983a((AbstractC17775i) iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <T1, T2, T3, R> AbstractC18590z<R> m15443a(AbstractC17740ae<T1> aeVar, AbstractC17740ae<T2> aeVar2, AbstractC17740ae<T3> aeVar3, AbstractC17776j<? super T, ? super T1, ? super T2, ? super T3, R> jVar) {
        C17871a.m16931a(aeVar, "o1 is null");
        C17871a.m16931a(aeVar2, "o2 is null");
        C17871a.m16931a(aeVar3, "o3 is null");
        C17871a.m16931a(jVar, "combiner is null");
        return m15233c(new AbstractC17740ae[]{aeVar, aeVar2, aeVar3}, Functions.m16982a((AbstractC17776j) jVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <T1, T2, T3, T4, R> AbstractC18590z<R> m15445a(AbstractC17740ae<T1> aeVar, AbstractC17740ae<T2> aeVar2, AbstractC17740ae<T3> aeVar3, AbstractC17740ae<T4> aeVar4, AbstractC17777k<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> kVar) {
        C17871a.m16931a(aeVar, "o1 is null");
        C17871a.m16931a(aeVar2, "o2 is null");
        C17871a.m16931a(aeVar3, "o3 is null");
        C17871a.m16931a(aeVar4, "o4 is null");
        C17871a.m16931a(kVar, "combiner is null");
        return m15233c(new AbstractC17740ae[]{aeVar, aeVar2, aeVar3, aeVar4}, Functions.m16981a((AbstractC17777k) kVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: c */
    public final <R> AbstractC18590z<R> m15233c(AbstractC17740ae<?>[] aeVarArr, AbstractC17774h<? super Object[], R> hVar) {
        C17871a.m16931a(aeVarArr, "others is null");
        C17871a.m16931a(hVar, "combiner is null");
        return C17793a.m17093a(new ObservableWithLatestFromMany(this, aeVarArr, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: d */
    public final <R> AbstractC18590z<R> m15209d(Iterable<? extends AbstractC17740ae<?>> iterable, AbstractC17774h<? super Object[], R> hVar) {
        C17871a.m16931a(iterable, "others is null");
        C17871a.m16931a(hVar, "combiner is null");
        return C17793a.m17093a(new ObservableWithLatestFromMany(this, iterable, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15373a(Iterable<U> iterable, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(iterable, "other is null");
        C17871a.m16931a(cVar, "zipper is null");
        return C17793a.m17093a(new C18339by(this, iterable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: b */
    public final <U, R> AbstractC18590z<R> m15308b(AbstractC17740ae<? extends U> aeVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(aeVar, "other is null");
        return m15309b(this, aeVar, cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15435a(AbstractC17740ae<? extends U> aeVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return m15441a(this, aeVar, cVar, z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final <U, R> AbstractC18590z<R> m15434a(AbstractC17740ae<? extends U> aeVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return m15440a(this, aeVar, cVar, z, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: Q */
    public final TestObserver<T> m15500Q() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    /* renamed from: a */
    public final TestObserver<T> m15338a(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }
}
