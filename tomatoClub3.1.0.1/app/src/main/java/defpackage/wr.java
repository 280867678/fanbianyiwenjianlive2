package defpackage;

import io.reactivex.exceptions.a;
import io.reactivex.v;
import java.util.concurrent.Callable;

/* compiled from: RxAndroidPlugins.java */
/* renamed from: wr  reason: default package */
/* loaded from: classes2.dex */
public final class wr {
    private static volatile ns<Callable<v>, v> a;
    private static volatile ns<v, v> b;

    public static v a(v vVar) {
        if (vVar != null) {
            ns<v, v> nsVar = b;
            return nsVar == null ? vVar : (v) a(nsVar, vVar);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static v b(Callable<v> callable) {
        if (callable != null) {
            ns<Callable<v>, v> nsVar = a;
            if (nsVar == null) {
                return a(callable);
            }
            return a(nsVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    static v a(Callable<v> callable) {
        try {
            v call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            a.a(th);
            throw null;
        }
    }

    static v a(ns<Callable<v>, v> nsVar, Callable<v> callable) {
        v vVar = (v) a((ns<Callable<v>, Object>) nsVar, callable);
        if (vVar != null) {
            return vVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    static <T, R> R a(ns<T, R> nsVar, T t) {
        try {
            return nsVar.apply(t);
        } catch (Throwable th) {
            a.a(th);
            throw null;
        }
    }
}
