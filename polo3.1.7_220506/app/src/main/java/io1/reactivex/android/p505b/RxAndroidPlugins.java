package io1.reactivex.android.p505b;

import java.util.concurrent.Callable;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.functions.Function;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.x.b.a */
/* loaded from: classes2.dex */
public final class RxAndroidPlugins {

    /* renamed from: a */
    public static volatile Function<Callable<AbstractC6211s>, AbstractC6211s> f20849a;

    /* renamed from: b */
    public static volatile Function<AbstractC6211s, AbstractC6211s> f20850b;

    /* renamed from: a */
    public static AbstractC6211s m456a(AbstractC6211s sVar) {
        if (sVar != null) {
            Function<AbstractC6211s, AbstractC6211s> hVar = f20850b;
            return hVar == null ? sVar : (AbstractC6211s) m458a(hVar, sVar);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: b */
    public static AbstractC6211s m454b(Callable<AbstractC6211s> callable) {
        if (callable != null) {
            Function<Callable<AbstractC6211s>, AbstractC6211s> hVar = f20849a;
            if (hVar == null) {
                return m455a(callable);
            }
            return m457a(hVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: a */
    public static AbstractC6211s m455a(Callable<AbstractC6211s> callable) {
        try {
            AbstractC6211s call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            Exceptions.m441a(th);
            throw null;
        }
    }

    /* renamed from: a */
    public static AbstractC6211s m457a(Function<Callable<AbstractC6211s>, AbstractC6211s> hVar, Callable<AbstractC6211s> callable) {
        AbstractC6211s sVar = (AbstractC6211s) m458a((Function<Callable<AbstractC6211s>, Object>) hVar, callable);
        if (sVar != null) {
            return sVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* renamed from: a */
    public static <T, R> R m458a(Function<T, R> hVar, T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            Exceptions.m441a(th);
            throw null;
        }
    }
}
