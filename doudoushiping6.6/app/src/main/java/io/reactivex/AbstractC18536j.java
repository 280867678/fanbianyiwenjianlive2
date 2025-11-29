package io.reactivex;

import com.p117c.p118a.p119a.C3917u;
import io.reactivex.annotations.AbstractC17754a;
import io.reactivex.annotations.AbstractC17755b;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.BlockingFlowableIterable;
import io.reactivex.internal.operators.flowable.C17986aa;
import io.reactivex.internal.operators.flowable.C17988ab;
import io.reactivex.internal.operators.flowable.C17989ac;
import io.reactivex.internal.operators.flowable.C17990ad;
import io.reactivex.internal.operators.flowable.C17995ag;
import io.reactivex.internal.operators.flowable.C17998ai;
import io.reactivex.internal.operators.flowable.C17999aj;
import io.reactivex.internal.operators.flowable.C18001ak;
import io.reactivex.internal.operators.flowable.C18003al;
import io.reactivex.internal.operators.flowable.C18005am;
import io.reactivex.internal.operators.flowable.C18006an;
import io.reactivex.internal.operators.flowable.C18008ao;
import io.reactivex.internal.operators.flowable.C18010ap;
import io.reactivex.internal.operators.flowable.C18011aq;
import io.reactivex.internal.operators.flowable.C18015as;
import io.reactivex.internal.operators.flowable.C18016at;
import io.reactivex.internal.operators.flowable.C18018au;
import io.reactivex.internal.operators.flowable.C18020av;
import io.reactivex.internal.operators.flowable.C18022aw;
import io.reactivex.internal.operators.flowable.C18023ax;
import io.reactivex.internal.operators.flowable.C18025ay;
import io.reactivex.internal.operators.flowable.C18027az;
import io.reactivex.internal.operators.flowable.C18028b;
import io.reactivex.internal.operators.flowable.C18030ba;
import io.reactivex.internal.operators.flowable.C18032bb;
import io.reactivex.internal.operators.flowable.C18034bc;
import io.reactivex.internal.operators.flowable.C18036bd;
import io.reactivex.internal.operators.flowable.C18038be;
import io.reactivex.internal.operators.flowable.C18041bg;
import io.reactivex.internal.operators.flowable.C18043bh;
import io.reactivex.internal.operators.flowable.C18045bi;
import io.reactivex.internal.operators.flowable.C18047bj;
import io.reactivex.internal.operators.flowable.C18049bk;
import io.reactivex.internal.operators.flowable.C18054bl;
import io.reactivex.internal.operators.flowable.C18061bm;
import io.reactivex.internal.operators.flowable.C18063c;
import io.reactivex.internal.operators.flowable.C18066d;
import io.reactivex.internal.operators.flowable.C18069e;
import io.reactivex.internal.operators.flowable.C18071f;
import io.reactivex.internal.operators.flowable.C18074h;
import io.reactivex.internal.operators.flowable.C18075i;
import io.reactivex.internal.operators.flowable.C18078j;
import io.reactivex.internal.operators.flowable.C18081k;
import io.reactivex.internal.operators.flowable.C18086l;
import io.reactivex.internal.operators.flowable.C18088m;
import io.reactivex.internal.operators.flowable.C18090o;
import io.reactivex.internal.operators.flowable.C18092p;
import io.reactivex.internal.operators.flowable.C18093q;
import io.reactivex.internal.operators.flowable.C18098r;
import io.reactivex.internal.operators.flowable.C18102s;
import io.reactivex.internal.operators.flowable.C18104t;
import io.reactivex.internal.operators.flowable.C18106u;
import io.reactivex.internal.operators.flowable.C18108v;
import io.reactivex.internal.operators.flowable.C18111w;
import io.reactivex.internal.operators.flowable.C18114x;
import io.reactivex.internal.operators.flowable.C18117y;
import io.reactivex.internal.operators.flowable.C18119z;
import io.reactivex.internal.operators.flowable.CallableC17994af;
import io.reactivex.internal.operators.flowable.FlowableAmb;
import io.reactivex.internal.operators.flowable.FlowableBuffer;
import io.reactivex.internal.operators.flowable.FlowableBufferBoundary;
import io.reactivex.internal.operators.flowable.FlowableCache;
import io.reactivex.internal.operators.flowable.FlowableCombineLatest;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.operators.flowable.FlowableConcatWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableConcatWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableConcatWithSingle;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableDebounce;
import io.reactivex.internal.operators.flowable.FlowableDebounceTimed;
import io.reactivex.internal.operators.flowable.FlowableDoFinally;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableFlatMapSingle;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.operators.flowable.FlowableFromArray;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableGenerate;
import io.reactivex.internal.operators.flowable.FlowableGroupBy;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableJoin;
import io.reactivex.internal.operators.flowable.FlowableLimit;
import io.reactivex.internal.operators.flowable.FlowableMapNotification;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableMergeWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableMergeWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableMergeWithSingle;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorReturn;
import io.reactivex.internal.operators.flowable.FlowablePublish;
import io.reactivex.internal.operators.flowable.FlowablePublishMulticast;
import io.reactivex.internal.operators.flowable.FlowableRange;
import io.reactivex.internal.operators.flowable.FlowableRangeLong;
import io.reactivex.internal.operators.flowable.FlowableRepeat;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import io.reactivex.internal.operators.flowable.FlowableSampleTimed;
import io.reactivex.internal.operators.flowable.FlowableScanSeed;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqualSingle;
import io.reactivex.internal.operators.flowable.FlowableSkipLast;
import io.reactivex.internal.operators.flowable.FlowableSkipLastTimed;
import io.reactivex.internal.operators.flowable.FlowableSkipUntil;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableSwitchMap;
import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.internal.operators.flowable.FlowableTakeLast;
import io.reactivex.internal.operators.flowable.FlowableTakeLastOne;
import io.reactivex.internal.operators.flowable.FlowableTakeLastTimed;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.operators.flowable.FlowableThrottleFirstTimed;
import io.reactivex.internal.operators.flowable.FlowableThrottleLatest;
import io.reactivex.internal.operators.flowable.FlowableTimeout;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUsing;
import io.reactivex.internal.operators.flowable.FlowableWindow;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundary;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFrom;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.operators.mixed.FlowableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableConcatMapSingle;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapSingle;
import io.reactivex.internal.operators.observable.C18260an;
import io.reactivex.internal.p472a.AbstractCallableC17829m;
import io.reactivex.internal.schedulers.C18484c;
import io.reactivex.internal.subscribers.C18509d;
import io.reactivex.internal.subscribers.C18510e;
import io.reactivex.internal.subscribers.ForEachWhileSubscriber;
import io.reactivex.internal.subscribers.FutureC18511f;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p467b.AbstractC17765b;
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
import io.reactivex.p468c.AbstractC17783q;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import io.reactivex.p471f.C17813d;
import io.reactivex.parallel.AbstractC18562a;
import io.reactivex.subscribers.C18582d;
import io.reactivex.subscribers.TestSubscriber;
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
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.j */
/* loaded from: classes3.dex */
public abstract class AbstractC18536j<T> implements AbstractC20359b<T> {

    /* renamed from: a */
    static final int f59012a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* renamed from: d */
    protected abstract void mo15812d(AbstractC20360c<? super T> cVar);

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16381a(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17098a(new FlowableAmb(null, iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16309a(AbstractC20359b<? extends T>... bVarArr) {
        C17871a.m16931a(bVarArr, "sources is null");
        int length = bVarArr.length;
        if (length == 0) {
            return m16306b();
        }
        if (length == 1) {
            return m16177d((AbstractC20359b) bVarArr[0]);
        }
        return C17793a.m17098a(new FlowableAmb(bVarArr, null));
    }

    /* renamed from: a */
    public static int m16486a() {
        return f59012a;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16308a(AbstractC20359b<? extends T>[] bVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m16307a(bVarArr, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16396a(AbstractC17774h<? super Object[], ? extends R> hVar, AbstractC20359b<? extends T>... bVarArr) {
        return m16307a(bVarArr, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16307a(AbstractC20359b<? extends T>[] bVarArr, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(bVarArr, "sources is null");
        if (bVarArr.length == 0) {
            return m16306b();
        }
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableCombineLatest((AbstractC20359b[]) bVarArr, (AbstractC17774h) hVar, i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16377a(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m16376a(iterable, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16376a(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableCombineLatest((Iterable) iterable, (AbstractC17774h) hVar, i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T, R> AbstractC18536j<R> m16236b(AbstractC20359b<? extends T>[] bVarArr, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m16235b(bVarArr, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T, R> AbstractC18536j<R> m16274b(AbstractC17774h<? super Object[], ? extends R> hVar, AbstractC20359b<? extends T>... bVarArr) {
        return m16235b(bVarArr, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16418a(AbstractC17774h<? super Object[], ? extends R> hVar, int i, AbstractC20359b<? extends T>... bVarArr) {
        return m16235b(bVarArr, hVar, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T, R> AbstractC18536j<R> m16235b(AbstractC20359b<? extends T>[] bVarArr, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(bVarArr, "sources is null");
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        if (bVarArr.length == 0) {
            return m16306b();
        }
        return C17793a.m17098a(new FlowableCombineLatest((AbstractC20359b[]) bVarArr, (AbstractC17774h) hVar, i, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T, R> AbstractC18536j<R> m16266b(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        return m16265b(iterable, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T, R> AbstractC18536j<R> m16265b(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, int i) {
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16931a(hVar, "combiner is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableCombineLatest((Iterable) iterable, (AbstractC17774h) hVar, i, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18536j<R> m16330a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16396a(Functions.m16989a((AbstractC17769c) cVar), bVar, bVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, R> AbstractC18536j<R> m16323a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16396a(Functions.m16983a((AbstractC17775i) iVar), bVar, bVar2, bVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, R> AbstractC18536j<R> m16320a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16396a(Functions.m16982a((AbstractC17776j) jVar), bVar, bVar2, bVar3, bVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> AbstractC18536j<R> m16318a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        return m16396a(Functions.m16981a((AbstractC17777k) kVar), bVar, bVar2, bVar3, bVar4, bVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC18536j<R> m16317a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        return m16396a(Functions.m16980a((AbstractC17778l) lVar), bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC18536j<R> m16316a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        return m16396a(Functions.m16979a((AbstractC17779m) mVar), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC18536j<R> m16315a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC20359b<? extends T8> bVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        C17871a.m16931a(bVar8, "source8 is null");
        return m16396a(Functions.m16978a((AbstractC17780n) nVar), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC18536j<R> m16314a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC20359b<? extends T8> bVar8, AbstractC20359b<? extends T9> bVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        C17871a.m16931a(bVar8, "source8 is null");
        C17871a.m16931a(bVar9, "source9 is null");
        return m16396a(Functions.m16977a((AbstractC17781o) oVar), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16269b(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return m16157e((Iterable) iterable).m16419a(Functions.m16992a(), 2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16344a(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16343a(bVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16343a(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i) {
        return m16177d((AbstractC20359b) bVar).m16425a(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16332a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16237b(bVar, bVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16324a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16237b(bVar, bVar2, bVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16321a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3, AbstractC20359b<? extends T> bVar4) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16237b(bVar, bVar2, bVar3, bVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16237b(AbstractC20359b<? extends T>... bVarArr) {
        if (bVarArr.length == 0) {
            return m16306b();
        }
        if (bVarArr.length == 1) {
            return m16177d((AbstractC20359b) bVarArr[0]);
        }
        return C17793a.m17098a(new FlowableConcatArray(bVarArr, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16200c(AbstractC20359b<? extends T>... bVarArr) {
        if (bVarArr.length == 0) {
            return m16306b();
        }
        if (bVarArr.length == 1) {
            return m16177d((AbstractC20359b) bVarArr[0]);
        }
        return C17793a.m17098a(new FlowableConcatArray(bVarArr, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m16173d(AbstractC20359b<? extends T>... bVarArr) {
        return m16482a(m16486a(), m16486a(), bVarArr);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16482a(int i, int i2, AbstractC20359b<? extends T>... bVarArr) {
        C17871a.m16931a(bVarArr, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapEager(new FlowableFromArray(bVarArr), Functions.m16992a(), i, i2, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16213c(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        C17871a.m16931a(iterable, "sources is null");
        return m16157e((Iterable) iterable).m16186d(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16256b(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16341a((AbstractC20359b) bVar, m16486a(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16341a(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i, boolean z) {
        return m16177d((AbstractC20359b) bVar).m16419a(Functions.m16992a(), i, z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16207c(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16342a(bVar, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16342a(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i, int i2) {
        C17871a.m16931a(bVar, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17098a(new C18088m(bVar, Functions.m16992a(), i, i2, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m16181d(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        return m16379a(iterable, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16379a(Iterable<? extends AbstractC20359b<? extends T>> iterable, int i, int i2) {
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapEager(new FlowableFromIterable(iterable), Functions.m16992a(), i, i2, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16387a(AbstractC18539m<T> mVar, BackpressureStrategy backpressureStrategy) {
        C17871a.m16931a(mVar, "source is null");
        C17871a.m16931a(backpressureStrategy, "mode is null");
        return C17793a.m17098a(new FlowableCreate(mVar, backpressureStrategy));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16359a(Callable<? extends AbstractC20359b<? extends T>> callable) {
        C17871a.m16931a(callable, "supplier is null");
        return C17793a.m17098a(new C18092p(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16306b() {
        return C17793a.m17098a(C17988ab.f57098b);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16261b(Callable<? extends Throwable> callable) {
        C17871a.m16931a(callable, "errorSupplier is null");
        return C17793a.m17098a(new C17989ac(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16362a(Throwable th) {
        C17871a.m16931a(th, "throwable is null");
        return m16261b((Callable<? extends Throwable>) Functions.m16975a(th));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16310a(T... tArr) {
        C17871a.m16931a(tArr, "items is null");
        if (tArr.length == 0) {
            return m16306b();
        }
        if (tArr.length == 1) {
            return m16374a(tArr[0]);
        }
        return C17793a.m17098a(new FlowableFromArray(tArr));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16209c(Callable<? extends T> callable) {
        C17871a.m16931a(callable, "supplier is null");
        return C17793a.m17098a((AbstractC18536j) new CallableC17994af(callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16350a(Future<? extends T> future) {
        C17871a.m16931a(future, "future is null");
        return C17793a.m17098a(new C17995ag(future, 0L, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16349a(Future<? extends T> future, long j, TimeUnit timeUnit) {
        C17871a.m16931a(future, "future is null");
        C17871a.m16931a(timeUnit, "unit is null");
        return C17793a.m17098a(new C17995ag(future, j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16348a(Future<? extends T> future, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return m16349a(future, j, timeUnit).m16223c(ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16347a(Future<? extends T> future, AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return m16350a((Future) future).m16223c(ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m16157e(Iterable<? extends T> iterable) {
        C17871a.m16931a(iterable, "source is null");
        return C17793a.m17098a(new FlowableFromIterable(iterable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m16177d(AbstractC20359b<? extends T> bVar) {
        if (bVar instanceof AbstractC18536j) {
            return C17793a.m17098a((AbstractC18536j) bVar);
        }
        C17871a.m16931a(bVar, "publisher is null");
        return C17793a.m17098a(new C17998ai(bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16435a(AbstractC17773g<AbstractC17816i<T>> gVar) {
        C17871a.m16931a(gVar, "generator is null");
        return m16354a(Functions.m16962e(), FlowableInternalHelper.m16889a(gVar), Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, S> AbstractC18536j<T> m16357a(Callable<S> callable, AbstractC17768b<S, AbstractC17816i<T>> bVar) {
        C17871a.m16931a(bVar, "generator is null");
        return m16354a((Callable) callable, FlowableInternalHelper.m16890a(bVar), Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, S> AbstractC18536j<T> m16356a(Callable<S> callable, AbstractC17768b<S, AbstractC17816i<T>> bVar, AbstractC17773g<? super S> gVar) {
        C17871a.m16931a(bVar, "generator is null");
        return m16354a((Callable) callable, FlowableInternalHelper.m16890a(bVar), (AbstractC17773g) gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, S> AbstractC18536j<T> m16355a(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar) {
        return m16354a((Callable) callable, (AbstractC17769c) cVar, Functions.m16971b());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, S> AbstractC18536j<T> m16354a(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar, AbstractC17773g<? super S> gVar) {
        C17871a.m16931a(callable, "initialState is null");
        C17871a.m16931a(cVar, "generator is null");
        C17871a.m16931a(gVar, "disposeState is null");
        return C17793a.m17098a(new FlowableGenerate(callable, cVar, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16468a(long j, long j2, TimeUnit timeUnit) {
        return m16467a(j, j2, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16467a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16460a(long j, TimeUnit timeUnit) {
        return m16467a(j, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16456a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16467a(j, j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16470a(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return m16469a(j, j2, j3, j4, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16469a(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return m16306b().m16168e(j3, timeUnit, ahVar);
        } else {
            long j5 = j + (j2 - 1);
            if (j <= 0 || j5 >= 0) {
                C17871a.m16931a(timeUnit, "unit is null");
                C17871a.m16931a(ahVar, "scheduler is null");
                return C17793a.m17098a(new FlowableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, ahVar));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16374a(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return C17793a.m17098a((AbstractC18536j) new C18005am(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16371a(T t, T t2) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        return m16310a(t, t2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16370a(T t, T t2, T t3) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        return m16310a(t, t2, t3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16369a(T t, T t2, T t3, T t4) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        return m16310a(t, t2, t3, t4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16368a(T t, T t2, T t3, T t4, T t5) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        return m16310a(t, t2, t3, t4, t5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16367a(T t, T t2, T t3, T t4, T t5, T t6) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        return m16310a(t, t2, t3, t4, t5, t6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16366a(T t, T t2, T t3, T t4, T t5, T t6, T t7) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        return m16310a(t, t2, t3, t4, t5, t6, t7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16365a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        C17871a.m16931a((Object) t8, "The eighth item is null");
        return m16310a(t, t2, t3, t4, t5, t6, t7, t8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16364a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        C17871a.m16931a((Object) t, "The first item is null");
        C17871a.m16931a((Object) t2, "The second item is null");
        C17871a.m16931a((Object) t3, "The third item is null");
        C17871a.m16931a((Object) t4, "The fourth item is null");
        C17871a.m16931a((Object) t5, "The fifth item is null");
        C17871a.m16931a((Object) t6, "The sixth item is null");
        C17871a.m16931a((Object) t7, "The seventh item is null");
        C17871a.m16931a((Object) t8, "The eighth item is null");
        C17871a.m16931a((Object) t9, "The ninth is null");
        return m16310a(t, t2, t3, t4, t5, t6, t7, t8, t9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16363a(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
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
        return m16310a(t, t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16267b(Iterable<? extends AbstractC20359b<? extends T>> iterable, int i, int i2) {
        return m16157e((Iterable) iterable).m16398a(Functions.m16992a(), false, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16303b(int i, int i2, AbstractC20359b<? extends T>... bVarArr) {
        return m16310a((Object[]) bVarArr).m16398a(Functions.m16992a(), false, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public static <T> AbstractC18536j<T> m16138f(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        return m16157e((Iterable) iterable).m16058o(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m16380a(Iterable<? extends AbstractC20359b<? extends T>> iterable, int i) {
        return m16157e((Iterable) iterable).m16142f(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m16154e(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16255b(bVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16255b(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i) {
        return m16177d((AbstractC20359b) bVar).m16142f(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m16151e(AbstractC20359b<? extends T>... bVarArr) {
        return m16310a((Object[]) bVarArr).m16142f(Functions.m16992a(), bVarArr.length);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16250b(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2}).m16183d(Functions.m16992a(), false, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16248b(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2, bVar3}).m16183d(Functions.m16992a(), false, 3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16246b(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3, AbstractC20359b<? extends T> bVar4) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2, bVar3, bVar4}).m16183d(Functions.m16992a(), false, 4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public static <T> AbstractC18536j<T> m16122g(Iterable<? extends AbstractC20359b<? extends T>> iterable) {
        return m16157e((Iterable) iterable).m16160e(Functions.m16992a(), true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16212c(Iterable<? extends AbstractC20359b<? extends T>> iterable, int i, int i2) {
        return m16157e((Iterable) iterable).m16398a(Functions.m16992a(), true, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16231c(int i, int i2, AbstractC20359b<? extends T>... bVarArr) {
        return m16310a((Object[]) bVarArr).m16398a(Functions.m16992a(), true, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T> AbstractC18536j<T> m16268b(Iterable<? extends AbstractC20359b<? extends T>> iterable, int i) {
        return m16157e((Iterable) iterable).m16183d(Functions.m16992a(), true, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public static <T> AbstractC18536j<T> m16135f(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16206c(bVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16206c(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i) {
        return m16177d((AbstractC20359b) bVar).m16183d(Functions.m16992a(), true, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public static <T> AbstractC18536j<T> m16133f(AbstractC20359b<? extends T>... bVarArr) {
        return m16310a((Object[]) bVarArr).m16183d(Functions.m16992a(), true, bVarArr.length);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16204c(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2}).m16183d(Functions.m16992a(), true, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16203c(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2, bVar3}).m16183d(Functions.m16992a(), true, 3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16202c(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC20359b<? extends T> bVar3, AbstractC20359b<? extends T> bVar4) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16310a((Object[]) new AbstractC20359b[]{bVar, bVar2, bVar3, bVar4}).m16183d(Functions.m16992a(), true, 4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public static <T> AbstractC18536j<T> m16234c() {
        return C17793a.m17098a(C18015as.f57140b);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static AbstractC18536j<Integer> m16484a(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        } else if (i2 == 0) {
            return m16306b();
        } else {
            if (i2 == 1) {
                return m16374a(Integer.valueOf(i));
            }
            if (i + (i2 - 1) <= 2147483647L) {
                return C17793a.m17098a(new FlowableRange(i, i2));
            }
            throw new IllegalArgumentException("Integer overflow");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static AbstractC18536j<Long> m16472a(long j, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        } else if (j2 == 0) {
            return m16306b();
        } else {
            if (j2 == 1) {
                return m16374a(Long.valueOf(j));
            }
            long j3 = (j2 - 1) + j;
            if (j <= 0 || j3 >= 0) {
                return C17793a.m17098a(new FlowableRangeLong(j, j2));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC17748ai<Boolean> m16174d(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
        return m16326a(bVar, bVar2, C17871a.m16938a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m16327a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC17770d<? super T, ? super T> dVar) {
        return m16326a(bVar, bVar2, dVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m16326a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(dVar, "isEqual is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17109a(new FlowableSequenceEqualSingle(bVar, bVar2, dVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T> AbstractC17748ai<Boolean> m16331a(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, int i) {
        return m16326a(bVar, bVar2, C17871a.m16938a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public static <T> AbstractC18536j<T> m16176d(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i) {
        return m16177d((AbstractC20359b) bVar).m16090j(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public static <T> AbstractC18536j<T> m16120g(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16177d((AbstractC20359b) bVar).m16515B(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public static <T> AbstractC18536j<T> m16107h(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar) {
        return m16153e(bVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public static <T> AbstractC18536j<T> m16153e(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, int i) {
        return m16177d((AbstractC20359b) bVar).m16081k(Functions.m16992a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public static AbstractC18536j<Long> m16298b(long j, TimeUnit timeUnit) {
        return m16297b(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public static AbstractC18536j<Long> m16297b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableTimer(Math.max(0L, j), timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: i */
    public static <T> AbstractC18536j<T> m16097i(AbstractC20359b<T> bVar) {
        C17871a.m16931a(bVar, "onSubscribe is null");
        if (!(bVar instanceof AbstractC18536j)) {
            return C17793a.m17098a(new C17998ai(bVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T, D> AbstractC18536j<T> m16353a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC20359b<? extends T>> hVar, AbstractC17773g<? super D> gVar) {
        return m16352a((Callable) callable, (AbstractC17774h) hVar, (AbstractC17773g) gVar, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public static <T, D> AbstractC18536j<T> m16352a(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC20359b<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        C17871a.m16931a(callable, "resourceSupplier is null");
        C17871a.m16931a(hVar, "sourceSupplier is null");
        C17871a.m16931a(gVar, "disposer is null");
        return C17793a.m17098a(new FlowableUsing(callable, hVar, gVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public static <T, R> AbstractC18536j<R> m16211c(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        return C17793a.m17098a(new FlowableZip(null, iterable, hVar, m16486a(), false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16337a(AbstractC20359b<? extends AbstractC20359b<? extends T>> bVar, AbstractC17774h<? super Object[], ? extends R> hVar) {
        C17871a.m16931a(hVar, "zipper is null");
        return m16177d((AbstractC20359b) bVar).m16490P().m17212c(FlowableInternalHelper.m16878c(hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, R> AbstractC18536j<R> m16249b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16397a(Functions.m16989a((AbstractC17769c) cVar), false, m16486a(), bVar, bVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18536j<R> m16329a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar, boolean z) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16397a(Functions.m16989a((AbstractC17769c) cVar), z, m16486a(), bVar, bVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T1, T2, R> AbstractC18536j<R> m16328a(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC17769c<? super T1, ? super T2, ? extends R> cVar, boolean z, int i) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16397a(Functions.m16989a((AbstractC17769c) cVar), z, i, bVar, bVar2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, R> AbstractC18536j<R> m16247b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC17775i<? super T1, ? super T2, ? super T3, ? extends R> iVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16397a(Functions.m16983a((AbstractC17775i) iVar), false, m16486a(), bVar, bVar2, bVar3);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, R> AbstractC18536j<R> m16245b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC17776j<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> jVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16397a(Functions.m16982a((AbstractC17776j) jVar), false, m16486a(), bVar, bVar2, bVar3, bVar4);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, R> AbstractC18536j<R> m16244b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC17777k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> kVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        return m16397a(Functions.m16981a((AbstractC17777k) kVar), false, m16486a(), bVar, bVar2, bVar3, bVar4, bVar5);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC18536j<R> m16243b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC17778l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> lVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        return m16397a(Functions.m16980a((AbstractC17778l) lVar), false, m16486a(), bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC18536j<R> m16242b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC17779m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> mVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        return m16397a(Functions.m16979a((AbstractC17779m) mVar), false, m16486a(), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC18536j<R> m16241b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC20359b<? extends T8> bVar8, AbstractC17780n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> nVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        C17871a.m16931a(bVar8, "source8 is null");
        return m16397a(Functions.m16978a((AbstractC17780n) nVar), false, m16486a(), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC18536j<R> m16240b(AbstractC20359b<? extends T1> bVar, AbstractC20359b<? extends T2> bVar2, AbstractC20359b<? extends T3> bVar3, AbstractC20359b<? extends T4> bVar4, AbstractC20359b<? extends T5> bVar5, AbstractC20359b<? extends T6> bVar6, AbstractC20359b<? extends T7> bVar7, AbstractC20359b<? extends T8> bVar8, AbstractC20359b<? extends T9> bVar9, AbstractC17781o<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> oVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        C17871a.m16931a(bVar5, "source5 is null");
        C17871a.m16931a(bVar6, "source6 is null");
        C17871a.m16931a(bVar7, "source7 is null");
        C17871a.m16931a(bVar8, "source8 is null");
        C17871a.m16931a(bVar9, "source9 is null");
        return m16397a(Functions.m16977a((AbstractC17781o) oVar), false, m16486a(), bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16397a(AbstractC17774h<? super Object[], ? extends R> hVar, boolean z, int i, AbstractC20359b<? extends T>... bVarArr) {
        if (bVarArr.length == 0) {
            return m16306b();
        }
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableZip(bVarArr, null, hVar, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public static <T, R> AbstractC18536j<R> m16375a(Iterable<? extends AbstractC20359b<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "zipper is null");
        C17871a.m16931a(iterable, "sources is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableZip(null, iterable, hVar, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC17748ai<Boolean> m16394a(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17109a(new C18069e(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: j */
    public final AbstractC18536j<T> m16088j(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16309a(this, bVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final AbstractC17748ai<Boolean> m16273b(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17109a(new C18071f(this, rVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final <R> R m16388a(@AbstractC17758e AbstractC18537k<T, ? extends R> kVar) {
        return (R) ((AbstractC18537k) C17871a.m16931a(kVar, "converter is null")).m16021a(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: d */
    public final T m16198d() {
        C18509d dVar = new C18509d();
        m16385a((AbstractC18541o) dVar);
        T a = dVar.m16594a();
        if (a != null) {
            return a;
        }
        throw new NoSuchElementException();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final T m16264b(T t) {
        C18509d dVar = new C18509d();
        m16385a((AbstractC18541o) dVar);
        T a = dVar.m16594a();
        return a != null ? a : t;
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final void m16286b(AbstractC17773g<? super T> gVar) {
        Iterator<T> it2 = m16172e().iterator();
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
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final Iterable<T> m16172e() {
        return m16485a(m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final Iterable<T> m16485a(int i) {
        C17871a.m16936a(i, "bufferSize");
        return new BlockingFlowableIterable(this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: f */
    public final T m16150f() {
        C18510e eVar = new C18510e();
        m16385a((AbstractC18541o) eVar);
        T a = eVar.m16594a();
        if (a != null) {
            return a;
        }
        throw new NoSuchElementException();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final T m16210c(T t) {
        C18510e eVar = new C18510e();
        m16385a((AbstractC18541o) eVar);
        T a = eVar.m16594a();
        return a != null ? a : t;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: g */
    public final Iterable<T> m16132g() {
        return new C18028b(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: d */
    public final Iterable<T> m16179d(T t) {
        return new C18063c(this, t);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: h */
    public final Iterable<T> m16118h() {
        return new C18066d(this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: i */
    public final T m16106i() {
        return m16498K().m17206d();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: e */
    public final T m16156e(T t) {
        return m16080k((AbstractC18536j<T>) t).m17206d();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: j */
    public final Future<T> m16096j() {
        return (Future) m16152e((AbstractC18536j<T>) new FutureC18511f());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: k */
    public final void m16087k() {
        C18074h.m16820a(this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final void m16221c(AbstractC17773g<? super T> gVar) {
        C18074h.m16819a(this, gVar, Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final void m16434a(AbstractC17773g<? super T> gVar, int i) {
        C18074h.m16818a(this, gVar, Functions.f56469f, Functions.f56466c, i);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final void m16433a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        C18074h.m16819a(this, gVar, gVar2, Functions.f56466c);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final void m16432a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, int i) {
        C18074h.m16818a(this, gVar, gVar2, Functions.f56466c, i);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final void m16431a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        C18074h.m16819a(this, gVar, gVar2, aVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final void m16430a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, int i) {
        C18074h.m16818a(this, gVar, gVar2, aVar, i);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final void m16312a(AbstractC20360c<? super T> cVar) {
        C18074h.m16817a(this, cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m16305b(int i) {
        return m16304b(i, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m16304b(int i, int i2) {
        return (AbstractC18536j<List<T>>) m16483a(i, i2, ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18536j<U> m16483a(int i, int i2, Callable<U> callable) {
        C17871a.m16936a(i, "count");
        C17871a.m16936a(i2, C3917u.f11561a);
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17098a(new FlowableBuffer(this, i, i2, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18536j<U> m16477a(int i, Callable<U> callable) {
        return m16483a(i, i, callable);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m16300b(long j, long j2, TimeUnit timeUnit) {
        return (AbstractC18536j<List<T>>) m16465a(j, j2, timeUnit, C17800b.m17022a(), ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m16299b(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return (AbstractC18536j<List<T>>) m16465a(j, j2, timeUnit, ahVar, ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18536j<U> m16465a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, Callable<U> callable) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17098a(new C18081k(this, j, j2, timeUnit, ahVar, callable, Integer.MAX_VALUE, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: c */
    public final AbstractC18536j<List<T>> m16227c(long j, TimeUnit timeUnit) {
        return m16455a(j, timeUnit, C17800b.m17022a(), Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<List<T>> m16459a(long j, TimeUnit timeUnit, int i) {
        return m16455a(j, timeUnit, C17800b.m17022a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<List<T>> m16455a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return (AbstractC18536j<List<T>>) m16454a(j, timeUnit, ahVar, i, (Callable) ArrayListSupplier.asCallable(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <U extends Collection<? super T>> AbstractC18536j<U> m16454a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, Callable<U> callable, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        C17871a.m16936a(i, "count");
        return C17793a.m17098a(new C18081k(this, j, j, timeUnit, ahVar, callable, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: c */
    public final AbstractC18536j<List<T>> m16226c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return (AbstractC18536j<List<T>>) m16454a(j, timeUnit, ahVar, Integer.MAX_VALUE, (Callable) ArrayListSupplier.asCallable(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <TOpening, TClosing> AbstractC18536j<List<T>> m16390a(AbstractC18536j<? extends TOpening> jVar, AbstractC17774h<? super TOpening, ? extends AbstractC20359b<? extends TClosing>> hVar) {
        return (AbstractC18536j<List<T>>) m16389a((AbstractC18536j) jVar, (AbstractC17774h) hVar, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <TOpening, TClosing, U extends Collection<? super T>> AbstractC18536j<U> m16389a(AbstractC18536j<? extends TOpening> jVar, AbstractC17774h<? super TOpening, ? extends AbstractC20359b<? extends TClosing>> hVar, Callable<U> callable) {
        C17871a.m16931a(jVar, "openingIndicator is null");
        C17871a.m16931a(hVar, "closingIndicator is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17098a(new FlowableBufferBoundary(this, jVar, hVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: k */
    public final <B> AbstractC18536j<List<T>> m16079k(AbstractC20359b<B> bVar) {
        return (AbstractC18536j<List<T>>) m16333a((AbstractC20359b) bVar, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: f */
    public final <B> AbstractC18536j<List<T>> m16134f(AbstractC20359b<B> bVar, int i) {
        C17871a.m16936a(i, "initialCapacity");
        return (AbstractC18536j<List<T>>) m16333a((AbstractC20359b) bVar, (Callable) Functions.m16991a(i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <B, U extends Collection<? super T>> AbstractC18536j<U> m16333a(AbstractC20359b<B> bVar, Callable<U> callable) {
        C17871a.m16931a(bVar, "boundaryIndicator is null");
        C17871a.m16931a(callable, "bufferSupplier is null");
        return C17793a.m17098a(new C18078j(this, bVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final <B> AbstractC18536j<List<T>> m16178d(Callable<? extends AbstractC20359b<B>> callable) {
        return (AbstractC18536j<List<T>>) m16351a((Callable) callable, (Callable) ArrayListSupplier.asCallable());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <B, U extends Collection<? super T>> AbstractC18536j<U> m16351a(Callable<? extends AbstractC20359b<B>> callable, Callable<U> callable2) {
        C17871a.m16931a(callable, "boundaryIndicatorSupplier is null");
        C17871a.m16931a(callable2, "bufferSupplier is null");
        return C17793a.m17098a(new C18075i(this, callable, callable2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final AbstractC18536j<T> m16078l() {
        return m16233c(16);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC18536j<T> m16233c(int i) {
        C17871a.m16936a(i, "initialCapacity");
        return C17793a.m17098a(new FlowableCache(this, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <U> AbstractC18536j<U> m16382a(Class<U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return (AbstractC18536j<U>) m16034u(Functions.m16976a((Class) cls));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final <U> AbstractC17748ai<U> m16260b(Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        C17871a.m16931a(callable, "initialItemSupplier is null");
        C17871a.m16931a(bVar, "collector is null");
        return C17793a.m17109a(new C18086l(this, callable, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final <U> AbstractC17748ai<U> m16373a(U u, AbstractC17768b<? super U, ? super T> bVar) {
        C17871a.m16931a(u, "initialItem is null");
        return m16260b(Functions.m16975a(u), bVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16384a(AbstractC18561p<? super T, ? extends R> pVar) {
        return m16177d(((AbstractC18561p) C17871a.m16931a(pVar, "composer is null")).apply(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16426a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16425a(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16425a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17098a(new FlowableConcatMap(this, hVar, i, ErrorMode.IMMEDIATE));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m16306b();
        }
        return C18023ax.m16843a(call, hVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC17725a m16283b(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m16282b(hVar, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC17725a m16282b(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17112a(new FlowableConcatMapCompletable(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC17725a m16220c(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m16399a((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC17725a m16400a(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        return m16399a(hVar, z, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC17725a m16399a(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17112a(new FlowableConcatMapCompletable(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final <R> AbstractC18536j<R> m16186d(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16419a((AbstractC17774h) hVar, 2, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16419a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        if (this instanceof AbstractCallableC17829m) {
            Object call = ((AbstractCallableC17829m) this).call();
            if (call == null) {
                return m16306b();
            }
            return C18023ax.m16843a(call, hVar);
        }
        return C17793a.m17098a(new FlowableConcatMap(this, hVar, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final <R> AbstractC18536j<R> m16162e(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16424a(hVar, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16424a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapEager(this, hVar, i, i2, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <R> AbstractC18536j<R> m16276b(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z) {
        return m16423a(hVar, m16486a(), m16486a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16423a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, int i2, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapEager(this, hVar, i, i2, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <U> AbstractC18536j<U> m16143f(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        return m16219c(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <U> AbstractC18536j<U> m16219c(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowableFlattenIterable(this, hVar, i));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final <R> AbstractC18536j<R> m16126g(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m16185d(hVar, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final <R> AbstractC18536j<R> m16185d(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapMaybe(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public final <R> AbstractC18536j<R> m16112h(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m16275b((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <R> AbstractC18536j<R> m16216c(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z) {
        return m16275b(hVar, z, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <R> AbstractC18536j<R> m16275b(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapMaybe(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final <R> AbstractC18536j<R> m16100i(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m16161e(hVar, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final <R> AbstractC18536j<R> m16161e(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapSingle(this, hVar, ErrorMode.IMMEDIATE, i));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: j */
    public final <R> AbstractC18536j<R> m16091j(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m16215c((AbstractC17774h) hVar, true, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final <R> AbstractC18536j<R> m16184d(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z) {
        return m16215c(hVar, z, 2);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <R> AbstractC18536j<R> m16215c(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowableConcatMapSingle(this, hVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final AbstractC18536j<T> m16072l(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16332a((AbstractC20359b) this, (AbstractC20359b) bVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16440a(@AbstractC17758e AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17098a(new FlowableConcatWithSingle(this, aoVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16383a(@AbstractC17758e AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17098a(new FlowableConcatWithMaybe(this, wVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<T> m16391a(@AbstractC17758e AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17098a(new FlowableConcatWithCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: f */
    public final AbstractC17748ai<Boolean> m16137f(Object obj) {
        C17871a.m16931a(obj, "item is null");
        return m16273b((AbstractC17784r) Functions.m16964c(obj));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: m */
    public final AbstractC17748ai<Long> m16071m() {
        return C17793a.m17109a(new C18090o(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: k */
    public final <U> AbstractC18536j<T> m16082k(AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
        C17871a.m16931a(hVar, "debounceIndicator is null");
        return C17793a.m17098a(new FlowableDebounce(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final AbstractC18536j<T> m16193d(long j, TimeUnit timeUnit) {
        return m16192d(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final AbstractC18536j<T> m16192d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableDebounceTimed(this, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final AbstractC18536j<T> m16121g(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m16036t(m16374a(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final <U> AbstractC18536j<T> m16074l(AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
        C17871a.m16931a(hVar, "itemDelayIndicator is null");
        return (AbstractC18536j<T>) m16058o(FlowableInternalHelper.m16888a(hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m16169e(long j, TimeUnit timeUnit) {
        return m16449a(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16445a(long j, TimeUnit timeUnit, boolean z) {
        return m16449a(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m16168e(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16449a(j, timeUnit, ahVar, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16449a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new C18093q(this, Math.max(0L, j), timeUnit, ahVar, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <U, V> AbstractC18536j<T> m16253b(AbstractC20359b<U> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar) {
        return m16067m(bVar).m16074l((AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: m */
    public final <U> AbstractC18536j<T> m16067m(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "subscriptionIndicator is null");
        return C17793a.m17098a(new C18098r(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m16147f(long j, TimeUnit timeUnit) {
        return m16146f(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m16146f(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16067m(m16297b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: n */
    public final <T2> AbstractC18536j<T2> m16066n() {
        return C17793a.m17098a(new C18102s(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: o */
    public final AbstractC18536j<T> m16061o() {
        return m16401a((AbstractC17774h) Functions.m16992a(), (Callable) Functions.m16960g());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: m */
    public final <K> AbstractC18536j<T> m16068m(AbstractC17774h<? super T, K> hVar) {
        return m16401a((AbstractC17774h) hVar, (Callable) Functions.m16960g());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <K> AbstractC18536j<T> m16401a(AbstractC17774h<? super T, K> hVar, Callable<? extends Collection<? super K>> callable) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(callable, "collectionSupplier is null");
        return C17793a.m17098a(new C18106u(this, hVar, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: p */
    public final AbstractC18536j<T> m16056p() {
        return m16063n(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: n */
    public final <K> AbstractC18536j<T> m16063n(AbstractC17774h<? super T, K> hVar) {
        C17871a.m16931a(hVar, "keySelector is null");
        return C17793a.m17098a(new C18108v(this, hVar, C17871a.m16938a()));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16437a(AbstractC17770d<? super T, ? super T> dVar) {
        C17871a.m16931a(dVar, "comparer is null");
        return C17793a.m17098a(new C18108v(this, Functions.m16992a(), dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<T> m16439a(AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onFinally is null");
        return C17793a.m17098a(new FlowableDoFinally(this, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: d */
    public final AbstractC18536j<T> m16187d(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onAfterNext is null");
        return C17793a.m17098a(new C18111w(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m16290b(AbstractC17767a aVar) {
        return m16429a((AbstractC17773g) Functions.m16971b(), Functions.m16971b(), Functions.f56466c, aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final AbstractC18536j<T> m16222c(AbstractC17767a aVar) {
        return m16427a(Functions.m16971b(), Functions.f56470g, aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: d */
    public final AbstractC18536j<T> m16188d(AbstractC17767a aVar) {
        return m16429a((AbstractC17773g) Functions.m16971b(), Functions.m16971b(), aVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    private AbstractC18536j<T> m16429a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17767a aVar2) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16931a(aVar2, "onAfterTerminate is null");
        return C17793a.m17098a(new C18114x(this, gVar, gVar2, aVar, aVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: e */
    public final AbstractC18536j<T> m16163e(AbstractC17773g<? super C18589y<T>> gVar) {
        C17871a.m16931a(gVar, "consumer is null");
        return m16429a((AbstractC17773g) Functions.m16987a((AbstractC17773g) gVar), (AbstractC17773g<? super Throwable>) Functions.m16969b((AbstractC17773g) gVar), Functions.m16965c((AbstractC17773g) gVar), Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m16239b(AbstractC20360c<? super T> cVar) {
        C17871a.m16931a(cVar, "subscriber is null");
        return m16429a((AbstractC17773g) FlowableInternalHelper.m16881a(cVar), (AbstractC17773g<? super Throwable>) FlowableInternalHelper.m16879b(cVar), FlowableInternalHelper.m16877c(cVar), Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: f */
    public final AbstractC18536j<T> m16144f(AbstractC17773g<? super Throwable> gVar) {
        return m16429a((AbstractC17773g) Functions.m16971b(), gVar, Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<T> m16427a(AbstractC17773g<? super AbstractC20361d> gVar, AbstractC17783q qVar, AbstractC17767a aVar) {
        C17871a.m16931a(gVar, "onSubscribe is null");
        C17871a.m16931a(qVar, "onRequest is null");
        C17871a.m16931a(aVar, "onCancel is null");
        return C17793a.m17098a(new C18117y(this, gVar, qVar, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: g */
    public final AbstractC18536j<T> m16127g(AbstractC17773g<? super T> gVar) {
        return m16429a((AbstractC17773g) gVar, Functions.m16971b(), Functions.f56466c, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<T> m16395a(AbstractC17783q qVar) {
        return m16427a(Functions.m16971b(), qVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: h */
    public final AbstractC18536j<T> m16113h(AbstractC17773g<? super AbstractC20361d> gVar) {
        return m16427a(gVar, Functions.f56470g, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: e */
    public final AbstractC18536j<T> m16164e(AbstractC17767a aVar) {
        return m16429a((AbstractC17773g) Functions.m16971b(), Functions.m16990a(aVar), aVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC18571q<T> m16473a(long j) {
        if (j >= 0) {
            return C17793a.m17095a(new C18119z(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC17748ai<T> m16461a(long j, T t) {
        if (j >= 0) {
            C17871a.m16931a((Object) t, "defaultItem is null");
            return C17793a.m17109a(new C17986aa(this, j, t));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final AbstractC17748ai<T> m16302b(long j) {
        if (j >= 0) {
            return C17793a.m17109a(new C17986aa(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final AbstractC18536j<T> m16214c(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17098a(new C17990ad(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: q */
    public final AbstractC18571q<T> m16051q() {
        return m16473a(0L);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: h */
    public final AbstractC17748ai<T> m16108h(T t) {
        return m16461a(0L, (long) t);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: r */
    public final AbstractC17748ai<T> m16046r() {
        return m16302b(0L);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: o */
    public final <R> AbstractC18536j<R> m16058o(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16398a((AbstractC17774h) hVar, false, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final <R> AbstractC18536j<R> m16160e(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z) {
        return m16398a(hVar, z, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <R> AbstractC18536j<R> m16142f(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        return m16398a((AbstractC17774h) hVar, false, i, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final <R> AbstractC18536j<R> m16183d(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z, int i) {
        return m16398a(hVar, z, i, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16398a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "bufferSize");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17098a(new FlowableFlatMap(this, hVar, z, i, i2));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m16306b();
        }
        return C18023ax.m16843a(call, hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16408a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends R>> hVar2, Callable<? extends AbstractC20359b<? extends R>> callable) {
        C17871a.m16931a(hVar, "onNextMapper is null");
        C17871a.m16931a(hVar2, "onErrorMapper is null");
        C17871a.m16931a(callable, "onCompleteSupplier is null");
        return m16154e((AbstractC20359b) new FlowableMapNotification(this, hVar, hVar2, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16407a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, AbstractC17774h<Throwable, ? extends AbstractC20359b<? extends R>> hVar2, Callable<? extends AbstractC20359b<? extends R>> callable, int i) {
        C17871a.m16931a(hVar, "onNextMapper is null");
        C17871a.m16931a(hVar2, "onErrorMapper is null");
        C17871a.m16931a(callable, "onCompleteSupplier is null");
        return m16255b(new FlowableMapNotification(this, hVar, hVar2, callable), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16414a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        return m16410a((AbstractC17774h) hVar, (AbstractC17769c) cVar, false, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16412a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return m16410a(hVar, cVar, z, m16486a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16411a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return m16410a(hVar, cVar, z, i, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16410a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "combiner is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "bufferSize");
        return m16398a(FlowableInternalHelper.m16886a(hVar, cVar), z, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16413a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, int i) {
        return m16410a((AbstractC17774h) hVar, (AbstractC17769c) cVar, false, i, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: p */
    public final AbstractC17725a m16053p(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        return m16159e((AbstractC17774h) hVar, false, Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: e */
    public final AbstractC17725a m16159e(AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17112a(new FlowableFlatMapCompletableCompletable(this, hVar, z, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: q */
    public final <U> AbstractC18536j<U> m16048q(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        return m16125g(hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final <U> AbstractC18536j<U> m16125g(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableFlattenIterable(this, hVar, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <U, V> AbstractC18536j<V> m16280b(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends V> cVar) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return (AbstractC18536j<V>) m16410a((AbstractC17774h) FlowableInternalHelper.m16880b(hVar), (AbstractC17769c) cVar, false, m16486a(), m16486a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <U, V> AbstractC18536j<V> m16279b(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends V> cVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return (AbstractC18536j<V>) m16410a((AbstractC17774h) FlowableInternalHelper.m16880b(hVar), (AbstractC17769c) cVar, false, m16486a(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: r */
    public final <R> AbstractC18536j<R> m16043r(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        return m16140f((AbstractC17774h) hVar, false, Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: f */
    public final <R> AbstractC18536j<R> m16140f(AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17098a(new FlowableFlatMapMaybe(this, hVar, z, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: s */
    public final <R> AbstractC18536j<R> m16040s(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        return m16124g((AbstractC17774h) hVar, false, Integer.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: g */
    public final <R> AbstractC18536j<R> m16124g(AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        return C17793a.m17098a(new FlowableFlatMapSingle(this, hVar, z, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: i */
    public final AbstractC17789b m16101i(AbstractC17773g<? super T> gVar) {
        return m16083k((AbstractC17773g) gVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: d */
    public final AbstractC17789b m16182d(AbstractC17784r<? super T> rVar) {
        return m16392a((AbstractC17784r) rVar, (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: a */
    public final AbstractC17789b m16393a(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar) {
        return m16392a((AbstractC17784r) rVar, gVar, Functions.f56466c);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: a */
    public final AbstractC17789b m16392a(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar, AbstractC17767a aVar) {
        C17871a.m16931a(rVar, "onNext is null");
        C17871a.m16931a(gVar, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        ForEachWhileSubscriber forEachWhileSubscriber = new ForEachWhileSubscriber(rVar, gVar, aVar);
        m16385a((AbstractC18541o) forEachWhileSubscriber);
        return forEachWhileSubscriber;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: t */
    public final <K> AbstractC18536j<AbstractC17765b<K, T>> m16037t(AbstractC17774h<? super T, ? extends K> hVar) {
        return (AbstractC18536j<AbstractC17765b<K, T>>) m16404a((AbstractC17774h) hVar, (AbstractC17774h) Functions.m16992a(), false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final <K> AbstractC18536j<AbstractC17765b<K, T>> m16141f(AbstractC17774h<? super T, ? extends K> hVar, boolean z) {
        return (AbstractC18536j<AbstractC17765b<K, T>>) m16404a(hVar, Functions.m16992a(), z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <K, V> AbstractC18536j<AbstractC17765b<K, V>> m16409a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        return m16404a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <K, V> AbstractC18536j<AbstractC17765b<K, V>> m16405a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, boolean z) {
        return m16404a(hVar, hVar2, z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <K, V> AbstractC18536j<AbstractC17765b<K, V>> m16404a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, boolean z, int i) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableGroupBy(this, hVar, hVar2, i, z, null));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17755b
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <K, V> AbstractC18536j<AbstractC17765b<K, V>> m16403a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, boolean z, int i, AbstractC17774h<? super AbstractC17773g<Object>, ? extends Map<K, Object>> hVar3) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(hVar3, "evictingMapFactory is null");
        return C17793a.m17098a(new FlowableGroupBy(this, hVar, hVar2, i, z, hVar3));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC18536j<R> m16335a(AbstractC20359b<? extends TRight> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super T, ? super AbstractC18536j<TRight>, ? extends R> cVar) {
        C17871a.m16931a(bVar, "other is null");
        C17871a.m16931a(hVar, "leftEnd is null");
        C17871a.m16931a(hVar2, "rightEnd is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return C17793a.m17098a(new FlowableGroupJoin(this, bVar, hVar, hVar2, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: s */
    public final AbstractC18536j<T> m16041s() {
        return C17793a.m17098a(new C17999aj(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: t */
    public final AbstractC17725a m16038t() {
        return C17793a.m17112a(new C18003al(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: u */
    public final AbstractC17748ai<Boolean> m16035u() {
        return m16394a((AbstractC17784r) Functions.m16963d());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC18536j<R> m16252b(AbstractC20359b<? extends TRight> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super T, ? super TRight, ? extends R> cVar) {
        C17871a.m16931a(bVar, "other is null");
        C17871a.m16931a(hVar, "leftEnd is null");
        C17871a.m16931a(hVar2, "rightEnd is null");
        C17871a.m16931a(cVar, "resultSelector is null");
        return C17793a.m17098a(new FlowableJoin(this, bVar, hVar, hVar2, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: v */
    public final AbstractC18571q<T> m16032v() {
        return C17793a.m17095a(new C18006an(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: i */
    public final AbstractC17748ai<T> m16098i(T t) {
        C17871a.m16931a((Object) t, "defaultItem");
        return C17793a.m17109a(new C18008ao(this, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: w */
    public final AbstractC17748ai<T> m16029w() {
        return C17793a.m17109a(new C18008ao(this, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16386a(AbstractC18540n<? extends R, ? super T> nVar) {
        C17871a.m16931a(nVar, "lifter is null");
        return C17793a.m17098a(new C18010ap(this, nVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: c */
    public final AbstractC18536j<T> m16230c(long j) {
        if (j >= 0) {
            return C17793a.m17098a(new FlowableLimit(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: u */
    public final <R> AbstractC18536j<R> m16034u(AbstractC17774h<? super T, ? extends R> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new C18011aq(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: x */
    public final AbstractC18536j<C18589y<T>> m16027x() {
        return C17793a.m17098a(new FlowableMaterialize(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: n */
    public final AbstractC18536j<T> m16062n(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16250b(this, bVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16291b(@AbstractC17758e AbstractC17761ao<? extends T> aoVar) {
        C17871a.m16931a(aoVar, "other is null");
        return C17793a.m17098a(new FlowableMergeWithSingle(this, aoVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16271b(@AbstractC17758e AbstractC18587w<? extends T> wVar) {
        C17871a.m16931a(wVar, "other is null");
        return C17793a.m17098a(new FlowableMergeWithMaybe(this, wVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m16272b(@AbstractC17758e AbstractC17814g gVar) {
        C17871a.m16931a(gVar, "other is null");
        return C17793a.m17098a(new FlowableMergeWithCompletable(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16443a(AbstractC17743ah ahVar) {
        return m16441a(ahVar, false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16442a(AbstractC17743ah ahVar, boolean z) {
        return m16441a(ahVar, z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16441a(AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableObserveOn(this, ahVar, z, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final <U> AbstractC18536j<U> m16270b(Class<U> cls) {
        C17871a.m16931a(cls, "clazz is null");
        return m16214c((AbstractC17784r) Functions.m16968b((Class) cls)).m16382a((Class) cls);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: y */
    public final AbstractC18536j<T> m16025y() {
        return m16475a(m16486a(), false, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC18536j<T> m16311a(boolean z) {
        return m16475a(m16486a(), z, true);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final AbstractC18536j<T> m16197d(int i) {
        return m16475a(i, false, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<T> m16476a(int i, boolean z) {
        return m16475a(i, z, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16475a(int i, boolean z, boolean z2) {
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableOnBackpressureBuffer(this, i, z2, z, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16474a(int i, boolean z, boolean z2, AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onOverflow is null");
        C17871a.m16936a(i, "capacity");
        return C17793a.m17098a(new FlowableOnBackpressureBuffer(this, i, z2, z, aVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<T> m16478a(int i, AbstractC17767a aVar) {
        return m16474a(i, false, false, aVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16463a(long j, AbstractC17767a aVar, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        C17871a.m16931a(backpressureOverflowStrategy, "strategy is null");
        C17871a.m16934a(j, "capacity");
        return C17793a.m17098a(new FlowableOnBackpressureBufferStrategy(this, j, aVar, backpressureOverflowStrategy));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: z */
    public final AbstractC18536j<T> m16023z() {
        return C17793a.m17098a((AbstractC18536j) new FlowableOnBackpressureDrop(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: j */
    public final AbstractC18536j<T> m16092j(AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onDrop is null");
        return C17793a.m17098a((AbstractC18536j) new FlowableOnBackpressureDrop(this, gVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: A */
    public final AbstractC18536j<T> m16518A() {
        return C17793a.m17098a(new FlowableOnBackpressureLatest(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: v */
    public final AbstractC18536j<T> m16031v(AbstractC17774h<? super Throwable, ? extends AbstractC20359b<? extends T>> hVar) {
        C17871a.m16931a(hVar, "resumeFunction is null");
        return C17793a.m17098a(new C18016at(this, hVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: o */
    public final AbstractC18536j<T> m16057o(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "next is null");
        return m16031v(Functions.m16967b(bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: w */
    public final AbstractC18536j<T> m16028w(AbstractC17774h<? super Throwable, ? extends T> hVar) {
        C17871a.m16931a(hVar, "valueSupplier is null");
        return C17793a.m17098a(new FlowableOnErrorReturn(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: j */
    public final AbstractC18536j<T> m16089j(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m16028w(Functions.m16967b(t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: p */
    public final AbstractC18536j<T> m16052p(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "next is null");
        return C17793a.m17098a(new C18016at(this, Functions.m16967b(bVar), true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: B */
    public final AbstractC18536j<T> m16516B() {
        return C17793a.m17098a(new C18104t(this));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17755b
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: C */
    public final AbstractC18562a<T> m16514C() {
        return AbstractC18562a.m15913a(this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17755b
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18562a<T> m16171e(int i) {
        C17871a.m16936a(i, "parallelism");
        return AbstractC18562a.m15912a(this, i);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17755b
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC18562a<T> m16232c(int i, int i2) {
        C17871a.m16936a(i, "parallelism");
        C17871a.m16936a(i2, "prefetch");
        return AbstractC18562a.m15911a(this, i, i2);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: D */
    public final AbstractC17764a<T> m16512D() {
        return m16149f(m16486a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: x */
    public final <R> AbstractC18536j<R> m16026x(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar) {
        return m16111h(hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public final <R> AbstractC18536j<R> m16111h(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new FlowablePublishMulticast(this, hVar, i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC17764a<T> m16149f(int i) {
        C17871a.m16936a(i, "bufferSize");
        return FlowablePublish.m16864a((AbstractC18536j) this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final AbstractC18536j<T> m16131g(int i) {
        return m16441a(C18484c.f58839b, true, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC18571q<T> m16438a(AbstractC17769c<T, T, T> cVar) {
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17095a(new C18018au(this, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final <R> AbstractC17748ai<R> m16372a(R r, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(r, "seed is null");
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17109a(new C18020av(this, r, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final <R> AbstractC17748ai<R> m16259b(Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(callable, "seedSupplier is null");
        C17871a.m16931a(cVar, "reducer is null");
        return C17793a.m17109a(new C18022aw(this, callable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: E */
    public final AbstractC18536j<T> m16510E() {
        return m16196d(Long.MAX_VALUE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final AbstractC18536j<T> m16196d(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("times >= 0 required but it was " + j);
        } else if (j == 0) {
            return m16306b();
        } else {
            return C17793a.m17098a(new FlowableRepeat(this, j));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16436a(AbstractC17771e eVar) {
        C17871a.m16931a(eVar, "stop is null");
        return C17793a.m17098a(new FlowableRepeatUntil(this, eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: y */
    public final AbstractC18536j<T> m16024y(AbstractC17774h<? super AbstractC18536j<Object>, ? extends AbstractC20359b<?>> hVar) {
        C17871a.m16931a(hVar, "handler is null");
        return C17793a.m17098a(new FlowableRepeatWhen(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: F */
    public final AbstractC17764a<T> m16508F() {
        return FlowableReplay.m16854a((AbstractC18536j) this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: z */
    public final <R> AbstractC18536j<R> m16022z(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar) {
        C17871a.m16931a(hVar, "selector is null");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16885a(this), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final <R> AbstractC18536j<R> m16099i(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, int i) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16936a(i, "bufferSize");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16884a(this, i), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16422a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, int i, long j, TimeUnit timeUnit) {
        return m16421a(hVar, i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16421a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16883a(this, i, j, timeUnit, ahVar), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16420a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, int i, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16884a(this, i), FlowableInternalHelper.m16887a(hVar, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16417a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, long j, TimeUnit timeUnit) {
        return m16416a(hVar, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16416a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16882a(this, j, timeUnit, ahVar), (AbstractC17774h) hVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <R> AbstractC18536j<R> m16415a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, AbstractC17743ah ahVar) {
        C17871a.m16931a(hVar, "selector is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16849a(FlowableInternalHelper.m16885a(this), FlowableInternalHelper.m16887a(hVar, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public final AbstractC17764a<T> m16117h(int i) {
        C17871a.m16936a(i, "bufferSize");
        return FlowableReplay.m16853a((AbstractC18536j) this, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC17764a<T> m16481a(int i, long j, TimeUnit timeUnit) {
        return m16480a(i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC17764a<T> m16480a(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return FlowableReplay.m16851a(this, j, timeUnit, ahVar, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC17764a<T> m16479a(int i, AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16855a((AbstractC17764a) m16117h(i), ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final AbstractC17764a<T> m16129g(long j, TimeUnit timeUnit) {
        return m16128g(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: g */
    public final AbstractC17764a<T> m16128g(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16852a(this, j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC17764a<T> m16293b(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return FlowableReplay.m16855a((AbstractC17764a) m16508F(), ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: G */
    public final AbstractC18536j<T> m16506G() {
        return m16462a(Long.MAX_VALUE, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16288b(AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        C17871a.m16931a(dVar, "predicate is null");
        return C17793a.m17098a(new FlowableRetryBiPredicate(this, dVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m16170e(long j) {
        return m16462a(j, Functions.m16966c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16462a(long j, AbstractC17784r<? super Throwable> rVar) {
        if (j >= 0) {
            C17871a.m16931a(rVar, "predicate is null");
            return C17793a.m17098a(new FlowableRetryPredicate(this, j, rVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: e */
    public final AbstractC18536j<T> m16158e(AbstractC17784r<? super Throwable> rVar) {
        return m16462a(Long.MAX_VALUE, rVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16287b(AbstractC17771e eVar) {
        C17871a.m16931a(eVar, "stop is null");
        return m16462a(Long.MAX_VALUE, Functions.m16988a(eVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: A */
    public final AbstractC18536j<T> m16517A(AbstractC17774h<? super AbstractC18536j<Throwable>, ? extends AbstractC20359b<?>> hVar) {
        C17871a.m16931a(hVar, "handler is null");
        return C17793a.m17098a(new FlowableRetryWhen(this, hVar));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final void m16201c(AbstractC20360c<? super T> cVar) {
        C17871a.m16931a(cVar, "s is null");
        if (cVar instanceof C18582d) {
            m16385a((AbstractC18541o) ((C18582d) cVar));
        } else {
            m16385a((AbstractC18541o) new C18582d(cVar));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: h */
    public final AbstractC18536j<T> m16115h(long j, TimeUnit timeUnit) {
        return m16114h(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public final AbstractC18536j<T> m16294b(long j, TimeUnit timeUnit, boolean z) {
        return m16296b(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: h */
    public final AbstractC18536j<T> m16114h(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableSampleTimed(this, j, timeUnit, ahVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: b */
    public final AbstractC18536j<T> m16296b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableSampleTimed(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: q */
    public final <U> AbstractC18536j<T> m16047q(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "sampler is null");
        return C17793a.m17098a(new FlowableSamplePublisher(this, bVar, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <U> AbstractC18536j<T> m16313a(AbstractC20359b<U> bVar, boolean z) {
        C17871a.m16931a(bVar, "sampler is null");
        return C17793a.m17098a(new FlowableSamplePublisher(this, bVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16289b(AbstractC17769c<T, T, T> cVar) {
        C17871a.m16931a(cVar, "accumulator is null");
        return C17793a.m17098a(new C18025ay(this, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <R> AbstractC18536j<R> m16263b(R r, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(r, "seed is null");
        return m16208c(Functions.m16975a(r), cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final <R> AbstractC18536j<R> m16208c(Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(callable, "seedSupplier is null");
        C17871a.m16931a(cVar, "accumulator is null");
        return C17793a.m17098a(new FlowableScanSeed(this, callable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: H */
    public final AbstractC18536j<T> m16504H() {
        return C17793a.m17098a(new C18027az(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: I */
    public final AbstractC18536j<T> m16502I() {
        return m16512D().m17160U();
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: J */
    public final AbstractC18571q<T> m16500J() {
        return C17793a.m17095a(new C18030ba(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: k */
    public final AbstractC17748ai<T> m16080k(T t) {
        C17871a.m16931a((Object) t, "defaultItem is null");
        return C17793a.m17109a(new C18032bb(this, t));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: K */
    public final AbstractC17748ai<T> m16498K() {
        return C17793a.m17109a(new C18032bb(this, null));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m16148f(long j) {
        if (j <= 0) {
            return C17793a.m17098a(this);
        }
        return C17793a.m17098a(new C18034bc(this, j));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final AbstractC18536j<T> m16103i(long j, TimeUnit timeUnit) {
        return m16042r(m16298b(j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final AbstractC18536j<T> m16102i(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16042r(m16297b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final AbstractC18536j<T> m16105i(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
        } else if (i == 0) {
            return C17793a.m17098a(this);
        } else {
            return C17793a.m17098a(new FlowableSkipLast(this, i));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: j */
    public final AbstractC18536j<T> m16094j(long j, TimeUnit timeUnit) {
        return m16448a(j, timeUnit, C17800b.m17022a(), false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final AbstractC18536j<T> m16224c(long j, TimeUnit timeUnit, boolean z) {
        return m16448a(j, timeUnit, C17800b.m17022a(), z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: j */
    public final AbstractC18536j<T> m16093j(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16448a(j, timeUnit, ahVar, false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final AbstractC18536j<T> m16225c(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        return m16448a(j, timeUnit, ahVar, z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC18536j<T> m16448a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableSkipLastTimed(this, j, timeUnit, ahVar, i << 1, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: r */
    public final <U> AbstractC18536j<T> m16042r(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17098a(new FlowableSkipUntil(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: f */
    public final AbstractC18536j<T> m16139f(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17098a(new C18036bd(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: L */
    public final AbstractC18536j<T> m16496L() {
        return m16490P().m17176k().m16034u(Functions.m16974a(Functions.m16959h())).m16048q(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16361a(Comparator<? super T> comparator) {
        C17871a.m16931a(comparator, "sortFunction");
        return m16490P().m17176k().m16034u(Functions.m16974a((Comparator) comparator)).m16048q(Functions.m16992a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public final AbstractC18536j<T> m16109h(Iterable<? extends T> iterable) {
        return m16237b(m16157e((Iterable) iterable), this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: s */
    public final AbstractC18536j<T> m16039s(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16237b(bVar, this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final AbstractC18536j<T> m16073l(T t) {
        C17871a.m16931a((Object) t, "item is null");
        return m16237b(m16374a(t), this);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16238b(T... tArr) {
        AbstractC18536j a = m16310a((Object[]) tArr);
        return a == m16306b() ? C17793a.m17098a(this) : m16237b(a, this);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: M */
    public final AbstractC17789b m16494M() {
        return m16428a((AbstractC17773g) Functions.m16971b(), (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c, (AbstractC17773g<? super AbstractC20361d>) FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: k */
    public final AbstractC17789b m16083k(AbstractC17773g<? super T> gVar) {
        return m16428a((AbstractC17773g) gVar, (AbstractC17773g<? super Throwable>) Functions.f56469f, Functions.f56466c, (AbstractC17773g<? super AbstractC20361d>) FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final AbstractC17789b m16285b(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2) {
        return m16428a((AbstractC17773g) gVar, gVar2, Functions.f56466c, (AbstractC17773g<? super AbstractC20361d>) FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final AbstractC17789b m16284b(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        return m16428a((AbstractC17773g) gVar, gVar2, aVar, (AbstractC17773g<? super AbstractC20361d>) FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final AbstractC17789b m16428a(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17773g<? super AbstractC20361d> gVar3) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16931a(gVar3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(gVar, gVar2, aVar, gVar3);
        m16385a((AbstractC18541o) lambdaSubscriber);
        return lambdaSubscriber;
    }

    @Override // org.p551b.AbstractC20359b
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    public final void subscribe(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC18541o) {
            m16385a((AbstractC18541o) ((AbstractC18541o) cVar));
            return;
        }
        C17871a.m16931a(cVar, "s is null");
        m16385a((AbstractC18541o) new StrictSubscriber(cVar));
    }

    @AbstractC17755b
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: a */
    public final void m16385a(AbstractC18541o<? super T> oVar) {
        C17871a.m16931a(oVar, "s is null");
        try {
            AbstractC20360c<? super T> a = C17793a.m17097a(this, oVar);
            C17871a.m16931a(a, "Plugin returned null Subscriber");
            mo15812d((AbstractC20360c) a);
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
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: e */
    public final <E extends AbstractC20360c<? super T>> E m16152e(E e) {
        subscribe(e);
        return e;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final AbstractC18536j<T> m16223c(@AbstractC17758e AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return m16292b(ahVar, !(this instanceof FlowableCreate));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m16292b(@AbstractC17758e AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableSubscribeOn(this, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: t */
    public final AbstractC18536j<T> m16036t(AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17098a(new C18038be(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: B */
    public final <R> AbstractC18536j<R> m16515B(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16090j(hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: j */
    public final <R> AbstractC18536j<R> m16090j(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        return m16281b((AbstractC17774h) hVar, i, false);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: C */
    public final AbstractC17725a m16513C(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new FlowableSwitchMapCompletable(this, hVar, false));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: D */
    public final AbstractC17725a m16511D(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17112a(new FlowableSwitchMapCompletable(this, hVar, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: E */
    public final <R> AbstractC18536j<R> m16509E(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m16081k(hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: k */
    public final <R> AbstractC18536j<R> m16081k(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        return m16281b((AbstractC17774h) hVar, i, true);
    }

    /* renamed from: b */
    <R> AbstractC18536j<R> m16281b(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "bufferSize");
        if (!(this instanceof AbstractCallableC17829m)) {
            return C17793a.m17098a(new FlowableSwitchMap(this, hVar, i, z));
        }
        Object call = ((AbstractCallableC17829m) this).call();
        if (call == null) {
            return m16306b();
        }
        return C18023ax.m16843a(call, hVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: F */
    public final <R> AbstractC18536j<R> m16507F(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new FlowableSwitchMapMaybe(this, hVar, false));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: G */
    public final <R> AbstractC18536j<R> m16505G(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new FlowableSwitchMapMaybe(this, hVar, true));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: H */
    public final <R> AbstractC18536j<R> m16503H(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new FlowableSwitchMapSingle(this, hVar, false));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: I */
    public final <R> AbstractC18536j<R> m16501I(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        C17871a.m16931a(hVar, "mapper is null");
        return C17793a.m17098a(new FlowableSwitchMapSingle(this, hVar, true));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: g */
    public final AbstractC18536j<T> m16130g(long j) {
        if (j >= 0) {
            return C17793a.m17098a(new FlowableTake(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: k */
    public final AbstractC18536j<T> m16085k(long j, TimeUnit timeUnit) {
        return m16033u(m16298b(j, timeUnit));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: k */
    public final AbstractC18536j<T> m16084k(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16033u(m16297b(j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: j */
    public final AbstractC18536j<T> m16095j(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
        } else if (i == 0) {
            return C17793a.m17098a(new C18001ak(this));
        } else {
            if (i == 1) {
                return C17793a.m17098a(new FlowableTakeLastOne(this));
            }
            return C17793a.m17098a(new FlowableTakeLast(this, i));
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC18536j<T> m16229c(long j, long j2, TimeUnit timeUnit) {
        return m16464a(j, j2, timeUnit, C17800b.m17022a(), false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC18536j<T> m16228c(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16464a(j, j2, timeUnit, ahVar, false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16464a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16936a(i, "bufferSize");
        if (j >= 0) {
            return C17793a.m17098a(new FlowableTakeLastTimed(this, j, j2, timeUnit, ahVar, i, z));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final AbstractC18536j<T> m16076l(long j, TimeUnit timeUnit) {
        return m16295b(j, timeUnit, C17800b.m17022a(), false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final AbstractC18536j<T> m16190d(long j, TimeUnit timeUnit, boolean z) {
        return m16295b(j, timeUnit, C17800b.m17022a(), z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: l */
    public final AbstractC18536j<T> m16075l(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16295b(j, timeUnit, ahVar, false, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: d */
    public final AbstractC18536j<T> m16191d(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        return m16295b(j, timeUnit, ahVar, z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m16295b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z, int i) {
        return m16464a(Long.MAX_VALUE, j, timeUnit, ahVar, z, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: g */
    public final AbstractC18536j<T> m16123g(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "stopPredicate is null");
        return C17793a.m17098a(new C18041bg(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: u */
    public final <U> AbstractC18536j<T> m16033u(AbstractC20359b<U> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return C17793a.m17098a(new FlowableTakeUntil(this, bVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: h */
    public final AbstractC18536j<T> m16110h(AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate is null");
        return C17793a.m17098a(new C18043bh(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: m */
    public final AbstractC18536j<T> m16070m(long j, TimeUnit timeUnit) {
        return m16069m(j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: m */
    public final AbstractC18536j<T> m16069m(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableThrottleFirstTimed(this, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: n */
    public final AbstractC18536j<T> m16065n(long j, TimeUnit timeUnit) {
        return m16115h(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: n */
    public final AbstractC18536j<T> m16064n(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16114h(j, timeUnit, ahVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: o */
    public final AbstractC18536j<T> m16060o(long j, TimeUnit timeUnit) {
        return m16167e(j, timeUnit, C17800b.m17022a(), false);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: e */
    public final AbstractC18536j<T> m16166e(long j, TimeUnit timeUnit, boolean z) {
        return m16167e(j, timeUnit, C17800b.m17022a(), z);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: o */
    public final AbstractC18536j<T> m16059o(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16167e(j, timeUnit, ahVar, false);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: e */
    public final AbstractC18536j<T> m16167e(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableThrottleLatest(this, j, timeUnit, ahVar, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: p */
    public final AbstractC18536j<T> m16055p(long j, TimeUnit timeUnit) {
        return m16193d(j, timeUnit);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: p */
    public final AbstractC18536j<T> m16054p(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16192d(j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: N */
    public final AbstractC18536j<C17813d<T>> m16492N() {
        return m16345a(TimeUnit.MILLISECONDS, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: d */
    public final AbstractC18536j<C17813d<T>> m16189d(AbstractC17743ah ahVar) {
        return m16345a(TimeUnit.MILLISECONDS, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<C17813d<T>> m16346a(TimeUnit timeUnit) {
        return m16345a(timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final AbstractC18536j<C17813d<T>> m16345a(TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new C18045bi(this, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: J */
    public final <V> AbstractC18536j<T> m16499J(AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar) {
        return m16251b((AbstractC20359b) null, hVar, (AbstractC20359b) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <V> AbstractC18536j<T> m16402a(AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar, AbstractC18536j<? extends T> jVar) {
        C17871a.m16931a(jVar, "other is null");
        return m16251b((AbstractC20359b) null, hVar, jVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: q */
    public final AbstractC18536j<T> m16050q(long j, TimeUnit timeUnit) {
        return m16446a(j, timeUnit, (AbstractC20359b) null, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16447a(long j, TimeUnit timeUnit, AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16446a(j, timeUnit, bVar, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m16450a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC20359b<? extends T> bVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16446a(j, timeUnit, bVar, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: q */
    public final AbstractC18536j<T> m16049q(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16446a(j, timeUnit, (AbstractC20359b) null, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final <U, V> AbstractC18536j<T> m16205c(AbstractC20359b<U> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar) {
        C17871a.m16931a(bVar, "firstTimeoutIndicator is null");
        return m16251b(bVar, hVar, (AbstractC20359b) null);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, V> AbstractC18536j<T> m16334a(AbstractC20359b<U> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar, AbstractC20359b<? extends T> bVar2) {
        C17871a.m16931a(bVar, "firstTimeoutSelector is null");
        C17871a.m16931a(bVar2, "other is null");
        return m16251b(bVar, hVar, bVar2);
    }

    /* renamed from: a */
    private AbstractC18536j<T> m16446a(long j, TimeUnit timeUnit, AbstractC20359b<? extends T> bVar, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "timeUnit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableTimeoutTimed(this, j, timeUnit, ahVar, bVar));
    }

    /* renamed from: b */
    private <U, V> AbstractC18536j<T> m16251b(AbstractC20359b<U> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<V>> hVar, AbstractC20359b<? extends T> bVar2) {
        C17871a.m16931a(hVar, "itemTimeoutIndicator is null");
        return C17793a.m17098a(new FlowableTimeout(this, bVar, hVar, bVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: O */
    public final AbstractC18536j<C17813d<T>> m16491O() {
        return m16257b(TimeUnit.MILLISECONDS, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: e */
    public final AbstractC18536j<C17813d<T>> m16165e(AbstractC17743ah ahVar) {
        return m16257b(TimeUnit.MILLISECONDS, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<C17813d<T>> m16258b(TimeUnit timeUnit) {
        return m16257b(timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<C17813d<T>> m16257b(TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return (AbstractC18536j<C17813d<T>>) m16034u(Functions.m16972a(timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.SPECIAL)
    /* renamed from: K */
    public final <R> R m16497K(AbstractC17774h<? super AbstractC18536j<T>, R> hVar) {
        try {
            return (R) ((AbstractC17774h) C17871a.m16931a(hVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: P */
    public final AbstractC17748ai<List<T>> m16490P() {
        return C17793a.m17109a(new C18047bj(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: k */
    public final AbstractC17748ai<List<T>> m16086k(int i) {
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17109a(new C18047bj(this, Functions.m16991a(i)));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: e */
    public final <U extends Collection<? super T>> AbstractC17748ai<U> m16155e(Callable<U> callable) {
        C17871a.m16931a(callable, "collectionSupplier is null");
        return C17793a.m17109a(new C18047bj(this, callable));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: L */
    public final <K> AbstractC17748ai<Map<K, T>> m16495L(AbstractC17774h<? super T, ? extends K> hVar) {
        C17871a.m16931a(hVar, "keySelector is null");
        return (AbstractC17748ai<Map<K, T>>) m16260b(HashMapSupplier.asCallable(), Functions.m16986a((AbstractC17774h) hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final <K, V> AbstractC17748ai<Map<K, V>> m16278b(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        return (AbstractC17748ai<Map<K, V>>) m16260b(HashMapSupplier.asCallable(), Functions.m16985a(hVar, hVar2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final <K, V> AbstractC17748ai<Map<K, V>> m16277b(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<? extends Map<K, V>> callable) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        return (AbstractC17748ai<Map<K, V>>) m16260b(callable, Functions.m16985a(hVar, hVar2));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: M */
    public final <K> AbstractC17748ai<Map<K, Collection<T>>> m16493M(AbstractC17774h<? super T, ? extends K> hVar) {
        return (AbstractC17748ai<Map<K, Collection<T>>>) m16406a((AbstractC17774h) hVar, (AbstractC17774h) Functions.m16992a(), (Callable) HashMapSupplier.asCallable(), (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m16218c(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        return m16406a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, (Callable) HashMapSupplier.asCallable(), (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m16406a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<? extends Map<K, Collection<V>>> callable, AbstractC17774h<? super K, ? extends Collection<? super V>> hVar3) {
        C17871a.m16931a(hVar, "keySelector is null");
        C17871a.m16931a(hVar2, "valueSelector is null");
        C17871a.m16931a(callable, "mapSupplier is null");
        C17871a.m16931a(hVar3, "collectionFactory is null");
        return (AbstractC17748ai<Map<K, Collection<V>>>) m16260b(callable, Functions.m16984a(hVar, hVar2, hVar3));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: c */
    public final <K, V> AbstractC17748ai<Map<K, Collection<V>>> m16217c(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, Callable<Map<K, Collection<V>>> callable) {
        return m16406a((AbstractC17774h) hVar, (AbstractC17774h) hVar2, (Callable) callable, (AbstractC17774h) ArrayListSupplier.asFunction());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.NONE)
    /* renamed from: Q */
    public final AbstractC18590z<T> m16489Q() {
        return C17793a.m17093a(new C18260an(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: R */
    public final AbstractC17748ai<List<T>> m16488R() {
        return m16262b((Comparator) Functions.m16959h());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: b */
    public final AbstractC17748ai<List<T>> m16262b(Comparator<? super T> comparator) {
        C17871a.m16931a(comparator, "comparator is null");
        return (AbstractC17748ai<List<T>>) m16490P().m17181h(Functions.m16974a((Comparator) comparator));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: a */
    public final AbstractC17748ai<List<T>> m16360a(Comparator<? super T> comparator, int i) {
        C17871a.m16931a(comparator, "comparator is null");
        return (AbstractC17748ai<List<T>>) m16086k(i).m17181h(Functions.m16974a((Comparator) comparator));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: l */
    public final AbstractC17748ai<List<T>> m16077l(int i) {
        return m16360a(Functions.m16959h(), i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: f */
    public final AbstractC18536j<T> m16145f(AbstractC17743ah ahVar) {
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableUnsubscribeOn(this, ahVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: h */
    public final AbstractC18536j<AbstractC18536j<T>> m16116h(long j) {
        return m16471a(j, j, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<AbstractC18536j<T>> m16301b(long j, long j2) {
        return m16471a(j, j2, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16471a(long j, long j2, int i) {
        C17871a.m16934a(j2, C3917u.f11561a);
        C17871a.m16934a(j, "count");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableWindow(this, j, j2, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final AbstractC18536j<AbstractC18536j<T>> m16195d(long j, long j2, TimeUnit timeUnit) {
        return m16466a(j, j2, timeUnit, C17800b.m17022a(), m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final AbstractC18536j<AbstractC18536j<T>> m16194d(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16466a(j, j2, timeUnit, ahVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16466a(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16934a(j, "timespan");
        C17871a.m16934a(j2, "timeskip");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(timeUnit, "unit is null");
        return C17793a.m17098a(new C18054bl(this, j, j2, timeUnit, ahVar, Long.MAX_VALUE, i, false));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: r */
    public final AbstractC18536j<AbstractC18536j<T>> m16045r(long j, TimeUnit timeUnit) {
        return m16452a(j, timeUnit, C17800b.m17022a(), Long.MAX_VALUE, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16458a(long j, TimeUnit timeUnit, long j2) {
        return m16452a(j, timeUnit, C17800b.m17022a(), j2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16457a(long j, TimeUnit timeUnit, long j2, boolean z) {
        return m16452a(j, timeUnit, C17800b.m17022a(), j2, z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: r */
    public final AbstractC18536j<AbstractC18536j<T>> m16044r(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16452a(j, timeUnit, ahVar, Long.MAX_VALUE, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16453a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2) {
        return m16452a(j, timeUnit, ahVar, j2, false);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16452a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2, boolean z) {
        return m16451a(j, timeUnit, ahVar, j2, z, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final AbstractC18536j<AbstractC18536j<T>> m16451a(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, long j2, boolean z, int i) {
        C17871a.m16936a(i, "bufferSize");
        C17871a.m16931a(ahVar, "scheduler is null");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16934a(j2, "count");
        return C17793a.m17098a(new C18054bl(this, j, j, timeUnit, ahVar, j2, i, z));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: v */
    public final <B> AbstractC18536j<AbstractC18536j<T>> m16030v(AbstractC20359b<B> bVar) {
        return m16119g(bVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: g */
    public final <B> AbstractC18536j<AbstractC18536j<T>> m16119g(AbstractC20359b<B> bVar, int i) {
        C17871a.m16931a(bVar, "boundaryIndicator is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableWindowBoundary(this, bVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: d */
    public final <U, V> AbstractC18536j<AbstractC18536j<T>> m16175d(AbstractC20359b<U> bVar, AbstractC17774h<? super U, ? extends AbstractC20359b<V>> hVar) {
        return m16336a(bVar, hVar, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <U, V> AbstractC18536j<AbstractC18536j<T>> m16336a(AbstractC20359b<U> bVar, AbstractC17774h<? super U, ? extends AbstractC20359b<V>> hVar, int i) {
        C17871a.m16931a(bVar, "openingIndicator is null");
        C17871a.m16931a(hVar, "closingIndicator is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new C18049bk(this, bVar, hVar, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: f */
    public final <B> AbstractC18536j<AbstractC18536j<T>> m16136f(Callable<? extends AbstractC20359b<B>> callable) {
        return m16358a(callable, m16486a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.ERROR)
    /* renamed from: a */
    public final <B> AbstractC18536j<AbstractC18536j<T>> m16358a(Callable<? extends AbstractC20359b<B>> callable, int i) {
        C17871a.m16931a(callable, "boundaryIndicatorSupplier is null");
        C17871a.m16936a(i, "bufferSize");
        return C17793a.m17098a(new FlowableWindowBoundarySupplier(this, callable, i));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16340a(AbstractC20359b<? extends U> bVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(bVar, "other is null");
        C17871a.m16931a(cVar, "combiner is null");
        return C17793a.m17098a(new FlowableWithLatestFrom(this, cVar, bVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <T1, T2, R> AbstractC18536j<R> m16325a(AbstractC20359b<T1> bVar, AbstractC20359b<T2> bVar2, AbstractC17775i<? super T, ? super T1, ? super T2, R> iVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        return m16199c(new AbstractC20359b[]{bVar, bVar2}, Functions.m16983a((AbstractC17775i) iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <T1, T2, T3, R> AbstractC18536j<R> m16322a(AbstractC20359b<T1> bVar, AbstractC20359b<T2> bVar2, AbstractC20359b<T3> bVar3, AbstractC17776j<? super T, ? super T1, ? super T2, ? super T3, R> jVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        return m16199c(new AbstractC20359b[]{bVar, bVar2, bVar3}, Functions.m16982a((AbstractC17776j) jVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: a */
    public final <T1, T2, T3, T4, R> AbstractC18536j<R> m16319a(AbstractC20359b<T1> bVar, AbstractC20359b<T2> bVar2, AbstractC20359b<T3> bVar3, AbstractC20359b<T4> bVar4, AbstractC17777k<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> kVar) {
        C17871a.m16931a(bVar, "source1 is null");
        C17871a.m16931a(bVar2, "source2 is null");
        C17871a.m16931a(bVar3, "source3 is null");
        C17871a.m16931a(bVar4, "source4 is null");
        return m16199c(new AbstractC20359b[]{bVar, bVar2, bVar3, bVar4}, Functions.m16981a((AbstractC17777k) kVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: c */
    public final <R> AbstractC18536j<R> m16199c(AbstractC20359b<?>[] bVarArr, AbstractC17774h<? super Object[], R> hVar) {
        C17871a.m16931a(bVarArr, "others is null");
        C17871a.m16931a(hVar, "combiner is null");
        return C17793a.m17098a(new FlowableWithLatestFromMany(this, bVarArr, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: d */
    public final <R> AbstractC18536j<R> m16180d(Iterable<? extends AbstractC20359b<?>> iterable, AbstractC17774h<? super Object[], R> hVar) {
        C17871a.m16931a(iterable, "others is null");
        C17871a.m16931a(hVar, "combiner is null");
        return C17793a.m17098a(new FlowableWithLatestFromMany(this, iterable, hVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16378a(Iterable<U> iterable, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(iterable, "other is null");
        C17871a.m16931a(cVar, "zipper is null");
        return C17793a.m17098a(new C18061bm(this, iterable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final <U, R> AbstractC18536j<R> m16254b(AbstractC20359b<? extends U> bVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        C17871a.m16931a(bVar, "other is null");
        return m16249b(this, bVar, cVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16339a(AbstractC20359b<? extends U> bVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return m16329a(this, bVar, cVar, z);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final <U, R> AbstractC18536j<R> m16338a(AbstractC20359b<? extends U> bVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return m16328a(this, bVar, cVar, z, i);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.UNBOUNDED_IN)
    /* renamed from: S */
    public final TestSubscriber<T> m16487S() {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>();
        m16385a((AbstractC18541o) testSubscriber);
        return testSubscriber;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: i */
    public final TestSubscriber<T> m16104i(long j) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j);
        m16385a((AbstractC18541o) testSubscriber);
        return testSubscriber;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final TestSubscriber<T> m16444a(long j, boolean z) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j);
        if (z) {
            testSubscriber.cancel();
        }
        m16385a((AbstractC18541o) testSubscriber);
        return testSubscriber;
    }
}
