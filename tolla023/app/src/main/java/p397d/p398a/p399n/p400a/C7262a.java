package p397d.p398a.p399n.p400a;

import java.util.Objects;
import java.util.concurrent.Callable;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7287e;

/* renamed from: d.a.n.a.a */
/* loaded from: classes2.dex */
public final class C7262a {

    /* renamed from: a */
    private static volatile AbstractC7287e<Callable<AbstractC7257k>, AbstractC7257k> f29521a;

    /* renamed from: b */
    private static volatile AbstractC7287e<AbstractC7257k, AbstractC7257k> f29522b;

    /* renamed from: a */
    static <T, R> R m2564a(AbstractC7287e<T, R> abstractC7287e, T t) {
        try {
            return abstractC7287e.apply(t);
        } catch (Throwable th) {
            throw C7279b.m2544a(th);
        }
    }

    /* renamed from: b */
    static AbstractC7257k m2563b(AbstractC7287e<Callable<AbstractC7257k>, AbstractC7257k> abstractC7287e, Callable<AbstractC7257k> callable) {
        AbstractC7257k abstractC7257k = (AbstractC7257k) m2564a(abstractC7287e, callable);
        Objects.requireNonNull(abstractC7257k, "Scheduler Callable returned null");
        return abstractC7257k;
    }

    /* renamed from: c */
    static AbstractC7257k m2562c(Callable<AbstractC7257k> callable) {
        try {
            AbstractC7257k call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw C7279b.m2544a(th);
        }
    }

    /* renamed from: d */
    public static AbstractC7257k m2561d(Callable<AbstractC7257k> callable) {
        Objects.requireNonNull(callable, "scheduler == null");
        AbstractC7287e<Callable<AbstractC7257k>, AbstractC7257k> abstractC7287e = f29521a;
        return abstractC7287e == null ? m2562c(callable) : m2563b(abstractC7287e, callable);
    }

    /* renamed from: e */
    public static AbstractC7257k m2560e(AbstractC7257k abstractC7257k) {
        Objects.requireNonNull(abstractC7257k, "scheduler == null");
        AbstractC7287e<AbstractC7257k, AbstractC7257k> abstractC7287e = f29522b;
        return abstractC7287e == null ? abstractC7257k : (AbstractC7257k) m2564a(abstractC7287e, abstractC7257k);
    }
}
