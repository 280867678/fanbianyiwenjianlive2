package io.reactivex.p464a.p465a;

import io.reactivex.AbstractC17743ah;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.a.a.a */
/* loaded from: classes.dex */
public final class C17728a {

    /* renamed from: a */
    private static volatile AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah> f56367a;

    /* renamed from: b */
    private static volatile AbstractC17774h<AbstractC17743ah, AbstractC17743ah> f56368b;

    /* renamed from: a */
    public static void m17318a(AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah> hVar) {
        f56367a = hVar;
    }

    /* renamed from: a */
    public static AbstractC17743ah m17315a(Callable<AbstractC17743ah> callable) {
        if (callable != null) {
            AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah> hVar = f56367a;
            if (hVar == null) {
                return m17312b(callable);
            }
            return m17316a(hVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: b */
    public static void m17313b(AbstractC17774h<AbstractC17743ah, AbstractC17743ah> hVar) {
        f56368b = hVar;
    }

    /* renamed from: a */
    public static AbstractC17743ah m17319a(AbstractC17743ah ahVar) {
        if (ahVar != null) {
            AbstractC17774h<AbstractC17743ah, AbstractC17743ah> hVar = f56368b;
            return hVar == null ? ahVar : (AbstractC17743ah) m17317a(hVar, ahVar);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: a */
    public static AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah> m17320a() {
        return f56367a;
    }

    /* renamed from: b */
    public static AbstractC17774h<AbstractC17743ah, AbstractC17743ah> m17314b() {
        return f56368b;
    }

    /* renamed from: c */
    public static void m17311c() {
        m17318a((AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah>) null);
        m17313b((AbstractC17774h<AbstractC17743ah, AbstractC17743ah>) null);
    }

    /* renamed from: b */
    static AbstractC17743ah m17312b(Callable<AbstractC17743ah> callable) {
        try {
            AbstractC17743ah call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw C17797a.m17025a(th);
        }
    }

    /* renamed from: a */
    static AbstractC17743ah m17316a(AbstractC17774h<Callable<AbstractC17743ah>, AbstractC17743ah> hVar, Callable<AbstractC17743ah> callable) {
        AbstractC17743ah ahVar = (AbstractC17743ah) m17317a((AbstractC17774h<Callable<AbstractC17743ah>, Object>) hVar, callable);
        if (ahVar != null) {
            return ahVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* renamed from: a */
    static <T, R> R m17317a(AbstractC17774h<T, R> hVar, T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            throw C17797a.m17025a(th);
        }
    }

    private C17728a() {
        throw new AssertionError("No instances.");
    }
}
