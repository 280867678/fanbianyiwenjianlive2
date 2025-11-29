package f.a.e0;

import f.a.a0.b;
import f.a.a0.e;
import f.a.a0.h;
import f.a.f;
import f.a.i;
import f.a.m;
import f.a.r;
import f.a.s;
import f.a.t;
import f.a.u;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;

/* compiled from: RxJavaPlugins.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile e<? super Throwable> f14508a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile h<? super Runnable, ? extends Runnable> f14509b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile h<? super Callable<s>, ? extends s> f14510c;

    /* renamed from: d  reason: collision with root package name */
    public static volatile h<? super Callable<s>, ? extends s> f14511d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile h<? super Callable<s>, ? extends s> f14512e;

    /* renamed from: f  reason: collision with root package name */
    public static volatile h<? super Callable<s>, ? extends s> f14513f;

    /* renamed from: g  reason: collision with root package name */
    public static volatile h<? super s, ? extends s> f14514g;

    /* renamed from: h  reason: collision with root package name */
    public static volatile h<? super s, ? extends s> f14515h;

    /* renamed from: i  reason: collision with root package name */
    public static volatile h<? super s, ? extends s> f14516i;
    public static volatile h<? super f, ? extends f> j;
    public static volatile h<? super m, ? extends m> k;
    public static volatile h<? super f.a.c0.a, ? extends f.a.c0.a> l;
    public static volatile h<? super i, ? extends i> m;
    public static volatile h<? super t, ? extends t> n;
    public static volatile h<? super f.a.a, ? extends f.a.a> o;
    public static volatile b<? super f, ? super h.b.b, ? extends h.b.b> p;
    public static volatile b<? super m, ? super r, ? extends r> q;
    public static volatile b<? super t, ? super u, ? extends u> r;
    public static volatile boolean s;

    public static s a(s sVar) {
        h<? super s, ? extends s> hVar = f14514g;
        return hVar == null ? sVar : (s) a((h<s, Object>) hVar, sVar);
    }

    public static s b(Callable<s> callable) {
        f.a.b0.b.b.a(callable, "Scheduler Callable can't be null");
        h<? super Callable<s>, ? extends s> hVar = f14510c;
        if (hVar == null) {
            return a(callable);
        }
        return a(hVar, callable);
    }

    public static s c(Callable<s> callable) {
        f.a.b0.b.b.a(callable, "Scheduler Callable can't be null");
        h<? super Callable<s>, ? extends s> hVar = f14512e;
        if (hVar == null) {
            return a(callable);
        }
        return a(hVar, callable);
    }

    public static s d(Callable<s> callable) {
        f.a.b0.b.b.a(callable, "Scheduler Callable can't be null");
        h<? super Callable<s>, ? extends s> hVar = f14513f;
        if (hVar == null) {
            return a(callable);
        }
        return a(hVar, callable);
    }

    public static s e(Callable<s> callable) {
        f.a.b0.b.b.a(callable, "Scheduler Callable can't be null");
        h<? super Callable<s>, ? extends s> hVar = f14511d;
        if (hVar == null) {
            return a(callable);
        }
        return a(hVar, callable);
    }

    public static boolean a(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static void b(Throwable th) {
        e<? super Throwable> eVar = f14508a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!a(th)) {
            th = new UndeliverableException(th);
        }
        if (eVar != null) {
            try {
                eVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                c(th2);
            }
        }
        th.printStackTrace();
        c(th);
    }

    public static void c(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    public static s c(s sVar) {
        h<? super s, ? extends s> hVar = f14516i;
        return hVar == null ? sVar : (s) a((h<s, Object>) hVar, sVar);
    }

    public static Runnable a(Runnable runnable) {
        f.a.b0.b.b.a(runnable, "run is null");
        h<? super Runnable, ? extends Runnable> hVar = f14509b;
        return hVar == null ? runnable : (Runnable) a((h<Runnable, Object>) hVar, runnable);
    }

    public static void a(e<? super Throwable> eVar) {
        if (!s) {
            f14508a = eVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    public static s b(s sVar) {
        h<? super s, ? extends s> hVar = f14515h;
        return hVar == null ? sVar : (s) a((h<s, Object>) hVar, sVar);
    }

    public static <T> h.b.b<? super T> a(f<T> fVar, h.b.b<? super T> bVar) {
        b<? super f, ? super h.b.b, ? extends h.b.b> bVar2 = p;
        return bVar2 != null ? (h.b.b) a(bVar2, fVar, bVar) : bVar;
    }

    public static <T> r<? super T> a(m<T> mVar, r<? super T> rVar) {
        b<? super m, ? super r, ? extends r> bVar = q;
        return bVar != null ? (r) a(bVar, mVar, rVar) : rVar;
    }

    public static <T> u<? super T> a(t<T> tVar, u<? super T> uVar) {
        b<? super t, ? super u, ? extends u> bVar = r;
        return bVar != null ? (u) a(bVar, tVar, uVar) : uVar;
    }

    public static <T> i<T> a(i<T> iVar) {
        h<? super i, ? extends i> hVar = m;
        return hVar != null ? (i) a((h<i<T>, Object>) hVar, iVar) : iVar;
    }

    public static <T> f<T> a(f<T> fVar) {
        h<? super f, ? extends f> hVar = j;
        return hVar != null ? (f) a((h<f<T>, Object>) hVar, fVar) : fVar;
    }

    public static <T> m<T> a(m<T> mVar) {
        h<? super m, ? extends m> hVar = k;
        return hVar != null ? (m) a((h<m<T>, Object>) hVar, mVar) : mVar;
    }

    public static <T> f.a.c0.a<T> a(f.a.c0.a<T> aVar) {
        h<? super f.a.c0.a, ? extends f.a.c0.a> hVar = l;
        return hVar != null ? (f.a.c0.a) a((h<f.a.c0.a<T>, Object>) hVar, aVar) : aVar;
    }

    public static <T> t<T> a(t<T> tVar) {
        h<? super t, ? extends t> hVar = n;
        return hVar != null ? (t) a((h<t<T>, Object>) hVar, tVar) : tVar;
    }

    public static f.a.a a(f.a.a aVar) {
        h<? super f.a.a, ? extends f.a.a> hVar = o;
        return hVar != null ? (f.a.a) a((h<f.a.a, Object>) hVar, aVar) : aVar;
    }

    public static <T, R> R a(h<T, R> hVar, T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.b(th);
        }
    }

    public static <T, U, R> R a(b<T, U, R> bVar, T t, U u) {
        try {
            return bVar.apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.b(th);
        }
    }

    public static s a(Callable<s> callable) {
        try {
            s call = callable.call();
            f.a.b0.b.b.a(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw ExceptionHelper.b(th);
        }
    }

    public static s a(h<? super Callable<s>, ? extends s> hVar, Callable<s> callable) {
        Object a2 = a((h<Callable<s>, Object>) hVar, callable);
        f.a.b0.b.b.a(a2, "Scheduler Callable result can't be null");
        return (s) a2;
    }
}
