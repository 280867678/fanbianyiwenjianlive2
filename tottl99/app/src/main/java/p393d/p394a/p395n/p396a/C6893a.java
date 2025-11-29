package p393d.p394a.p395n.p396a;

import java.util.Objects;
import java.util.concurrent.Callable;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6918e;

/* renamed from: d.a.n.a.a */
/* loaded from: classes2.dex */
public final class C6893a {

    /* renamed from: a */
    private static volatile AbstractC6918e<Callable<AbstractC6888k>, AbstractC6888k> f25914a;

    /* renamed from: b */
    private static volatile AbstractC6918e<AbstractC6888k, AbstractC6888k> f25915b;

    /* renamed from: a */
    static <T, R> R m29925a(AbstractC6918e<T, R> abstractC6918e, T t) {
        try {
            return abstractC6918e.apply(t);
        } catch (Throwable th) {
            throw C6910b.m29954a(th);
        }
    }

    /* renamed from: b */
    static AbstractC6888k m29926b(AbstractC6918e<Callable<AbstractC6888k>, AbstractC6888k> abstractC6918e, Callable<AbstractC6888k> callable) {
        AbstractC6888k abstractC6888k = (AbstractC6888k) m29925a(abstractC6918e, callable);
        Objects.requireNonNull(abstractC6888k, "Scheduler Callable returned null");
        return abstractC6888k;
    }

    /* renamed from: c */
    static AbstractC6888k m29927c(Callable<AbstractC6888k> callable) {
        try {
            AbstractC6888k call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw C6910b.m29954a(th);
        }
    }

    /* renamed from: d */
    public static AbstractC6888k m29928d(Callable<AbstractC6888k> callable) {
        Objects.requireNonNull(callable, "scheduler == null");
        AbstractC6918e<Callable<AbstractC6888k>, AbstractC6888k> abstractC6918e = f25914a;
        return abstractC6918e == null ? m29927c(callable) : m29926b(abstractC6918e, callable);
    }

    /* renamed from: e */
    public static AbstractC6888k m29929e(AbstractC6888k abstractC6888k) {
        Objects.requireNonNull(abstractC6888k, "scheduler == null");
        AbstractC6918e<AbstractC6888k, AbstractC6888k> abstractC6918e = f25915b;
        return abstractC6918e == null ? abstractC6888k : (AbstractC6888k) m29925a(abstractC6918e, abstractC6888k);
    }
}
