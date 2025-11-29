package io1.reactivex.plugins;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Completable;
import io1.reactivex.Flowable;
import io1.reactivex.Maybe;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.Single;
import io1.reactivex.SingleObserver;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p498c0.ConnectableObservable;
import org1.p534b.Subscriber;

/* renamed from: f.a.e0.a */
/* loaded from: classes2.dex */
public final class RxJavaPlugins {

    /* renamed from: a */
    public static volatile Consumer<? super Throwable> f20777a;

    /* renamed from: b */
    public static volatile Function<? super Runnable, ? extends Runnable> f20778b;

    /* renamed from: c */
    public static volatile Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> f20779c;

    /* renamed from: d */
    public static volatile Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> f20780d;

    /* renamed from: e */
    public static volatile Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> f20781e;

    /* renamed from: f */
    public static volatile Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> f20782f;

    /* renamed from: g */
    public static volatile Function<? super AbstractC6211s, ? extends AbstractC6211s> f20783g;

    /* renamed from: h */
    public static volatile Function<? super AbstractC6211s, ? extends AbstractC6211s> f20784h;

    /* renamed from: i */
    public static volatile Function<? super AbstractC6211s, ? extends AbstractC6211s> f20785i;

    /* renamed from: j */
    public static volatile Function<? super Flowable, ? extends Flowable> f20786j;

    /* renamed from: k */
    public static volatile Function<? super Observable, ? extends Observable> f20787k;

    /* renamed from: l */
    public static volatile Function<? super ConnectableObservable, ? extends ConnectableObservable> f20788l;

    /* renamed from: m */
    public static volatile Function<? super Maybe, ? extends Maybe> f20789m;

    /* renamed from: n */
    public static volatile Function<? super Single, ? extends Single> f20790n;

    /* renamed from: o */
    public static volatile Function<? super Completable, ? extends Completable> f20791o;

    /* renamed from: p */
    public static volatile BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> f20792p;

    /* renamed from: q */
    public static volatile BiFunction<? super Observable, ? super Observer, ? extends Observer> f20793q;

    /* renamed from: r */
    public static volatile BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> f20794r;

    /* renamed from: s */
    public static volatile boolean f20795s;

    /* renamed from: a */
    public static AbstractC6211s m593a(AbstractC6211s sVar) {
        Function<? super AbstractC6211s, ? extends AbstractC6211s> hVar = f20783g;
        return hVar == null ? sVar : (AbstractC6211s) m602a((Function<AbstractC6211s, Object>) hVar, sVar);
    }

    /* renamed from: b */
    public static AbstractC6211s m585b(Callable<AbstractC6211s> callable) {
        ObjectHelper.m694a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> hVar = f20779c;
        if (hVar == null) {
            return m588a(callable);
        }
        return m601a(hVar, callable);
    }

    /* renamed from: c */
    public static AbstractC6211s m582c(Callable<AbstractC6211s> callable) {
        ObjectHelper.m694a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> hVar = f20781e;
        if (hVar == null) {
            return m588a(callable);
        }
        return m601a(hVar, callable);
    }

    /* renamed from: d */
    public static AbstractC6211s m581d(Callable<AbstractC6211s> callable) {
        ObjectHelper.m694a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> hVar = f20782f;
        if (hVar == null) {
            return m588a(callable);
        }
        return m601a(hVar, callable);
    }

    /* renamed from: e */
    public static AbstractC6211s m580e(Callable<AbstractC6211s> callable) {
        ObjectHelper.m694a(callable, "Scheduler Callable can't be null");
        Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> hVar = f20780d;
        if (hVar == null) {
            return m588a(callable);
        }
        return m601a(hVar, callable);
    }

    /* renamed from: a */
    public static boolean m589a(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* renamed from: b */
    public static void m586b(Throwable th) {
        Consumer<? super Throwable> eVar = f20777a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m589a(th)) {
            th = new UndeliverableException(th);
        }
        if (eVar != null) {
            try {
                eVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m583c(th2);
            }
        }
        th.printStackTrace();
        m583c(th);
    }

    /* renamed from: c */
    public static void m583c(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    /* renamed from: c */
    public static AbstractC6211s m584c(AbstractC6211s sVar) {
        Function<? super AbstractC6211s, ? extends AbstractC6211s> hVar = f20785i;
        return hVar == null ? sVar : (AbstractC6211s) m602a((Function<AbstractC6211s, Object>) hVar, sVar);
    }

    /* renamed from: a */
    public static Runnable m590a(Runnable runnable) {
        ObjectHelper.m694a(runnable, "run is null");
        Function<? super Runnable, ? extends Runnable> hVar = f20778b;
        return hVar == null ? runnable : (Runnable) m602a((Function<Runnable, Object>) hVar, runnable);
    }

    /* renamed from: a */
    public static void m603a(Consumer<? super Throwable> eVar) {
        if (!f20795s) {
            f20777a = eVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: b */
    public static AbstractC6211s m587b(AbstractC6211s sVar) {
        Function<? super AbstractC6211s, ? extends AbstractC6211s> hVar = f20784h;
        return hVar == null ? sVar : (AbstractC6211s) m602a((Function<AbstractC6211s, Object>) hVar, sVar);
    }

    /* renamed from: a */
    public static <T> Subscriber<? super T> m597a(Flowable<T> fVar, Subscriber<? super T> bVar) {
        BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> bVar2 = f20792p;
        return bVar2 != null ? (Subscriber) m604a(bVar2, fVar, bVar) : bVar;
    }

    /* renamed from: a */
    public static <T> Observer<? super T> m594a(Observable<T> mVar, Observer<? super T> rVar) {
        BiFunction<? super Observable, ? super Observer, ? extends Observer> bVar = f20793q;
        return bVar != null ? (Observer) m604a(bVar, mVar, rVar) : rVar;
    }

    /* renamed from: a */
    public static <T> SingleObserver<? super T> m591a(Single<T> tVar, SingleObserver<? super T> uVar) {
        BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> bVar = f20794r;
        return bVar != null ? (SingleObserver) m604a(bVar, tVar, uVar) : uVar;
    }

    /* renamed from: a */
    public static <T> Maybe<T> m596a(Maybe<T> iVar) {
        Function<? super Maybe, ? extends Maybe> hVar = f20789m;
        return hVar != null ? (Maybe) m602a((Function<Maybe<T>, Object>) hVar, iVar) : iVar;
    }

    /* renamed from: a */
    public static <T> Flowable<T> m598a(Flowable<T> fVar) {
        Function<? super Flowable, ? extends Flowable> hVar = f20786j;
        return hVar != null ? (Flowable) m602a((Function<Flowable<T>, Object>) hVar, fVar) : fVar;
    }

    /* renamed from: a */
    public static <T> Observable<T> m595a(Observable<T> mVar) {
        Function<? super Observable, ? extends Observable> hVar = f20787k;
        return hVar != null ? (Observable) m602a((Function<Observable<T>, Object>) hVar, mVar) : mVar;
    }

    /* renamed from: a */
    public static <T> ConnectableObservable<T> m599a(ConnectableObservable<T> aVar) {
        Function<? super ConnectableObservable, ? extends ConnectableObservable> hVar = f20788l;
        return hVar != null ? (ConnectableObservable) m602a((Function<ConnectableObservable<T>, Object>) hVar, aVar) : aVar;
    }

    /* renamed from: a */
    public static <T> Single<T> m592a(Single<T> tVar) {
        Function<? super Single, ? extends Single> hVar = f20790n;
        return hVar != null ? (Single) m602a((Function<Single<T>, Object>) hVar, tVar) : tVar;
    }

    /* renamed from: a */
    public static Completable m600a(Completable aVar) {
        Function<? super Completable, ? extends Completable> hVar = f20791o;
        return hVar != null ? (Completable) m602a((Function<Completable, Object>) hVar, aVar) : aVar;
    }

    /* renamed from: a */
    public static <T, R> R m602a(Function<T, R> hVar, T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.m102b(th);
        }
    }

    /* renamed from: a */
    public static <T, U, R> R m604a(BiFunction<T, U, R> bVar, T t, U u) {
        try {
            return bVar.apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.m102b(th);
        }
    }

    /* renamed from: a */
    public static AbstractC6211s m588a(Callable<AbstractC6211s> callable) {
        try {
            AbstractC6211s call = callable.call();
            ObjectHelper.m694a(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw ExceptionHelper.m102b(th);
        }
    }

    /* renamed from: a */
    public static AbstractC6211s m601a(Function<? super Callable<AbstractC6211s>, ? extends AbstractC6211s> hVar, Callable<AbstractC6211s> callable) {
        Object a = m602a((Function<Callable<AbstractC6211s>, Object>) hVar, callable);
        ObjectHelper.m694a(a, "Scheduler Callable result can't be null");
        return (AbstractC6211s) a;
    }
}
