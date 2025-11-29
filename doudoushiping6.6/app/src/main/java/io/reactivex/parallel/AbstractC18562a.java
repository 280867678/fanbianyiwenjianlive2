package io.reactivex.parallel;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17754a;
import io.reactivex.annotations.AbstractC17755b;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.parallel.C18401a;
import io.reactivex.internal.operators.parallel.C18402b;
import io.reactivex.internal.operators.parallel.C18406c;
import io.reactivex.internal.operators.parallel.C18410d;
import io.reactivex.internal.operators.parallel.C18415e;
import io.reactivex.internal.operators.parallel.C18416f;
import io.reactivex.internal.operators.parallel.C18417g;
import io.reactivex.internal.operators.parallel.C18420h;
import io.reactivex.internal.operators.parallel.C18424i;
import io.reactivex.internal.operators.parallel.ParallelCollect;
import io.reactivex.internal.operators.parallel.ParallelFromPublisher;
import io.reactivex.internal.operators.parallel.ParallelJoin;
import io.reactivex.internal.operators.parallel.ParallelReduce;
import io.reactivex.internal.operators.parallel.ParallelReduceFull;
import io.reactivex.internal.operators.parallel.ParallelRunOn;
import io.reactivex.internal.operators.parallel.ParallelSortedJoin;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.C18528i;
import io.reactivex.internal.util.C18534o;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.ListAddBiConsumer;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17783q;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17755b
/* renamed from: io.reactivex.parallel.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18562a<T> {
    /* renamed from: a */
    public abstract int mo15940a();

    /* renamed from: a */
    public abstract void mo15909a(@AbstractC17758e AbstractC20360c<? super T>[] cVarArr);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m15900b(@AbstractC17758e AbstractC20360c<?>[] cVarArr) {
        int a = mo15940a();
        if (cVarArr.length == a) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + a + ", subscribers = " + cVarArr.length);
        for (AbstractC20360c<?> cVar : cVarArr) {
            EmptySubscription.error(illegalArgumentException, cVar);
        }
        return false;
    }

    @AbstractC17756c
    /* renamed from: a */
    public static <T> AbstractC18562a<T> m15913a(@AbstractC17758e AbstractC20359b<? extends T> bVar) {
        return m15911a(bVar, Runtime.getRuntime().availableProcessors(), AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    /* renamed from: a */
    public static <T> AbstractC18562a<T> m15912a(@AbstractC17758e AbstractC20359b<? extends T> bVar, int i) {
        return m15911a(bVar, i, AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18562a<T> m15911a(@AbstractC17758e AbstractC20359b<? extends T> bVar, int i, int i2) {
        C17871a.m16931a(bVar, "source");
        C17871a.m16936a(i, "parallelism");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17096a(new ParallelFromPublisher(bVar, i, i2));
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public final <R> R m15919a(@AbstractC17758e AbstractC18563b<T, R> bVar) {
        return (R) ((AbstractC18563b) C17871a.m16931a(bVar, "converter is null")).m15893a(this);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15931a(@AbstractC17758e AbstractC17774h<? super T, ? extends R> hVar) {
        C17871a.m16931a(hVar, "mapper");
        return C17793a.m17096a(new C18417g(this, hVar));
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15927a(@AbstractC17758e AbstractC17774h<? super T, ? extends R> hVar, @AbstractC17758e ParallelFailureHandling parallelFailureHandling) {
        C17871a.m16931a(hVar, "mapper");
        C17871a.m16931a(parallelFailureHandling, "errorHandler is null");
        return C17793a.m17096a(new C18420h(this, hVar, parallelFailureHandling));
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15928a(@AbstractC17758e AbstractC17774h<? super T, ? extends R> hVar, @AbstractC17758e AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        C17871a.m16931a(hVar, "mapper");
        C17871a.m16931a(cVar, "errorHandler is null");
        return C17793a.m17096a(new C18420h(this, hVar, cVar));
    }

    @AbstractC17756c
    /* renamed from: a */
    public final AbstractC18562a<T> m15922a(@AbstractC17758e AbstractC17784r<? super T> rVar) {
        C17871a.m16931a(rVar, "predicate");
        return C17793a.m17096a(new C18406c(this, rVar));
    }

    @AbstractC17756c
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC18562a<T> m15920a(@AbstractC17758e AbstractC17784r<? super T> rVar, @AbstractC17758e ParallelFailureHandling parallelFailureHandling) {
        C17871a.m16931a(rVar, "predicate");
        C17871a.m16931a(parallelFailureHandling, "errorHandler is null");
        return C17793a.m17096a(new C18410d(this, rVar, parallelFailureHandling));
    }

    @AbstractC17756c
    @AbstractC17757d
    /* renamed from: a */
    public final AbstractC18562a<T> m15921a(@AbstractC17758e AbstractC17784r<? super T> rVar, @AbstractC17758e AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        C17871a.m16931a(rVar, "predicate");
        C17871a.m16931a(cVar, "errorHandler is null");
        return C17793a.m17096a(new C18410d(this, rVar, cVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15938a(@AbstractC17758e AbstractC17743ah ahVar) {
        return m15937a(ahVar, AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15937a(@AbstractC17758e AbstractC17743ah ahVar, int i) {
        C17871a.m16931a(ahVar, "scheduler");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17096a(new ParallelRunOn(this, ahVar, i));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18536j<T> m15935a(@AbstractC17758e AbstractC17769c<T, T, T> cVar) {
        C17871a.m16931a(cVar, "reducer");
        return C17793a.m17098a(new ParallelReduceFull(this, cVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15914a(@AbstractC17758e Callable<R> callable, @AbstractC17758e AbstractC17769c<R, ? super T, R> cVar) {
        C17871a.m16931a(callable, "initialSupplier");
        C17871a.m16931a(cVar, "reducer");
        return C17793a.m17096a(new ParallelReduce(this, callable, cVar));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m15908b() {
        return m15939a(AbstractC18536j.m16486a());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17758e
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: a */
    public final AbstractC18536j<T> m15939a(int i) {
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new ParallelJoin(this, i, false));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17758e
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: c */
    public final AbstractC18536j<T> m15899c() {
        return m15907b(AbstractC18536j.m16486a());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17758e
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.FULL)
    /* renamed from: b */
    public final AbstractC18536j<T> m15907b(int i) {
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17098a(new ParallelJoin(this, i, true));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18536j<T> m15917a(@AbstractC17758e Comparator<? super T> comparator) {
        return m15916a(comparator, 16);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18536j<T> m15916a(@AbstractC17758e Comparator<? super T> comparator, int i) {
        C17871a.m16931a(comparator, "comparator is null");
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17098a(new ParallelSortedJoin(m15914a(Functions.m16991a((i / mo15940a()) + 1), ListAddBiConsumer.instance()).m15931a(new C18534o(comparator)), comparator));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m15902b(@AbstractC17758e Comparator<? super T> comparator) {
        return m15901b(comparator, 16);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final AbstractC18536j<List<T>> m15901b(@AbstractC17758e Comparator<? super T> comparator, int i) {
        C17871a.m16931a(comparator, "comparator is null");
        C17871a.m16936a(i, "capacityHint");
        return C17793a.m17098a(m15914a(Functions.m16991a((i / mo15940a()) + 1), ListAddBiConsumer.instance()).m15931a(new C18534o(comparator)).m15935a(new C18528i(comparator)));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15934a(@AbstractC17758e AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onNext is null");
        return C17793a.m17096a(new C18424i(this, gVar, Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.m16971b(), Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15932a(@AbstractC17758e AbstractC17773g<? super T> gVar, @AbstractC17758e ParallelFailureHandling parallelFailureHandling) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(parallelFailureHandling, "errorHandler is null");
        return C17793a.m17096a(new C18402b(this, gVar, parallelFailureHandling));
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15933a(@AbstractC17758e AbstractC17773g<? super T> gVar, @AbstractC17758e AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(cVar, "errorHandler is null");
        return C17793a.m17096a(new C18402b(this, gVar, cVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final AbstractC18562a<T> m15905b(@AbstractC17758e AbstractC17773g<? super T> gVar) {
        C17871a.m16931a(gVar, "onAfterNext is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), gVar, Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.m16971b(), Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: c */
    public final AbstractC18562a<T> m15897c(@AbstractC17758e AbstractC17773g<Throwable> gVar) {
        C17871a.m16931a(gVar, "onError is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), gVar, Functions.f56466c, Functions.f56466c, Functions.m16971b(), Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15936a(@AbstractC17758e AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onComplete is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), aVar, Functions.f56466c, Functions.m16971b(), Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final AbstractC18562a<T> m15906b(@AbstractC17758e AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onAfterTerminate is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, aVar, Functions.m16971b(), Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: d */
    public final AbstractC18562a<T> m15895d(@AbstractC17758e AbstractC17773g<? super AbstractC20361d> gVar) {
        C17871a.m16931a(gVar, "onSubscribe is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, gVar, Functions.f56470g, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final AbstractC18562a<T> m15923a(@AbstractC17758e AbstractC17783q qVar) {
        C17871a.m16931a(qVar, "onRequest is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.m16971b(), qVar, Functions.f56466c));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: c */
    public final AbstractC18562a<T> m15898c(@AbstractC17758e AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "onCancel is null");
        return C17793a.m17096a(new C18424i(this, Functions.m16971b(), Functions.m16971b(), Functions.m16971b(), Functions.f56466c, Functions.f56466c, Functions.m16971b(), Functions.f56470g, aVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <C> AbstractC18562a<C> m15915a(@AbstractC17758e Callable<? extends C> callable, @AbstractC17758e AbstractC17768b<? super C, ? super T> bVar) {
        C17871a.m16931a(callable, "collectionSupplier is null");
        C17871a.m16931a(bVar, "collector is null");
        return C17793a.m17096a(new ParallelCollect(this, callable, bVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18562a<T> m15910a(@AbstractC17758e AbstractC20359b<T>... bVarArr) {
        if (bVarArr.length != 0) {
            return C17793a.m17096a(new C18416f(bVarArr));
        }
        throw new IllegalArgumentException("Zero publishers not supported");
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final <U> U m15904b(@AbstractC17758e AbstractC17774h<? super AbstractC18562a<T>, U> hVar) {
        try {
            return (U) ((AbstractC17774h) C17871a.m16931a(hVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <U> AbstractC18562a<U> m15918a(@AbstractC17758e AbstractC18564c<T, U> cVar) {
        return C17793a.m17096a(((AbstractC18564c) C17871a.m16931a(cVar, "composer is null")).m15892a(this));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: c */
    public final <R> AbstractC18562a<R> m15896c(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m15924a(hVar, false, Integer.MAX_VALUE, AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15926a(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z) {
        return m15924a(hVar, z, Integer.MAX_VALUE, AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15925a(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z, int i) {
        return m15924a(hVar, z, i, AbstractC18536j.m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15924a(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z, int i, int i2) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "maxConcurrency");
        C17871a.m16936a(i2, "prefetch");
        return C17793a.m17096a(new C18415e(this, hVar, z, i, i2));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: d */
    public final <R> AbstractC18562a<R> m15894d(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        return m15930a(hVar, 2);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15930a(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17096a(new C18401a(this, hVar, i, ErrorMode.IMMEDIATE));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public final <R> AbstractC18562a<R> m15903b(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z) {
        return m15929a(hVar, 2, z);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public final <R> AbstractC18562a<R> m15929a(@AbstractC17758e AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, boolean z) {
        C17871a.m16931a(hVar, "mapper is null");
        C17871a.m16936a(i, "prefetch");
        return C17793a.m17096a(new C18401a(this, hVar, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }
}
