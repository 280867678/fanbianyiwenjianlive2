package f.a.x.b;

import f.a.a0.h;
import f.a.s;
import java.util.concurrent.Callable;

/* compiled from: RxAndroidPlugins.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile h<Callable<s>, s> f14569a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile h<s, s> f14570b;

    public static s a(s sVar) {
        if (sVar != null) {
            h<s, s> hVar = f14570b;
            return hVar == null ? sVar : (s) a(hVar, sVar);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static s b(Callable<s> callable) {
        if (callable != null) {
            h<Callable<s>, s> hVar = f14569a;
            if (hVar == null) {
                return a(callable);
            }
            return a(hVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static s a(Callable<s> callable) {
        try {
            s call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            f.a.z.a.a(th);
            throw null;
        }
    }

    public static s a(h<Callable<s>, s> hVar, Callable<s> callable) {
        s sVar = (s) a((h<Callable<s>, Object>) hVar, callable);
        if (sVar != null) {
            return sVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static <T, R> R a(h<T, R> hVar, T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            f.a.z.a.a(th);
            throw null;
        }
    }
}
