package p392d.p393a.p413t;

import java.util.concurrent.Callable;
import p392d.p393a.AbstractC6905b;
import p392d.p393a.AbstractC6907d;
import p392d.p393a.AbstractC6908e;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.AbstractC6918l;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6938c;
import p392d.p393a.p398p.C6940e;
import p392d.p393a.p399q.AbstractC6942b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p411h.C7051c;
import p392d.p393a.p412s.AbstractC7060a;

/* renamed from: d.a.t.a */
/* loaded from: classes2.dex */
public final class C7061a {

    /* renamed from: a */
    static volatile AbstractC6944d<? super Throwable> f29016a;

    /* renamed from: b */
    static volatile AbstractC6945e<? super Runnable, ? extends Runnable> f29017b;

    /* renamed from: c */
    static volatile AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> f29018c;

    /* renamed from: d */
    static volatile AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> f29019d;

    /* renamed from: e */
    static volatile AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> f29020e;

    /* renamed from: f */
    static volatile AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> f29021f;

    /* renamed from: g */
    static volatile AbstractC6945e<? super AbstractC6915k, ? extends AbstractC6915k> f29022g;

    /* renamed from: h */
    static volatile AbstractC6945e<? super AbstractC6907d, ? extends AbstractC6907d> f29023h;

    /* renamed from: i */
    static volatile AbstractC6945e<? super AbstractC6910g, ? extends AbstractC6910g> f29024i;

    /* renamed from: j */
    static volatile AbstractC6945e<? super AbstractC7060a, ? extends AbstractC7060a> f29025j;

    /* renamed from: k */
    static volatile AbstractC6945e<? super AbstractC6908e, ? extends AbstractC6908e> f29026k;

    /* renamed from: l */
    static volatile AbstractC6945e<? super AbstractC6918l, ? extends AbstractC6918l> f29027l;

    /* renamed from: m */
    static volatile AbstractC6945e<? super AbstractC6905b, ? extends AbstractC6905b> f29028m;

    /* renamed from: n */
    static volatile AbstractC6942b<? super AbstractC6910g, ? super AbstractC6914j, ? extends AbstractC6914j> f29029n;

    /* renamed from: a */
    static <T, U, R> R m2289a(AbstractC6942b<T, U, R> abstractC6942b, T t, U u) {
        try {
            return abstractC6942b.mo2413a(t, u);
        } catch (Throwable th) {
            throw C7051c.m2303c(th);
        }
    }

    /* renamed from: b */
    static <T, R> R m2288b(AbstractC6945e<T, R> abstractC6945e, T t) {
        try {
            return abstractC6945e.apply(t);
        } catch (Throwable th) {
            throw C7051c.m2303c(th);
        }
    }

    /* renamed from: c */
    static AbstractC6915k m2287c(AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> abstractC6945e, Callable<AbstractC6915k> callable) {
        return (AbstractC6915k) C6968b.m2399d(m2288b(abstractC6945e, callable), "Scheduler Callable result can't be null");
    }

    /* renamed from: d */
    static AbstractC6915k m2286d(Callable<AbstractC6915k> callable) {
        try {
            return (AbstractC6915k) C6968b.m2399d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw C7051c.m2303c(th);
        }
    }

    /* renamed from: e */
    public static AbstractC6915k m2285e(Callable<AbstractC6915k> callable) {
        C6968b.m2399d(callable, "Scheduler Callable can't be null");
        AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> abstractC6945e = f29018c;
        return abstractC6945e == null ? m2286d(callable) : m2287c(abstractC6945e, callable);
    }

    /* renamed from: f */
    public static AbstractC6915k m2284f(Callable<AbstractC6915k> callable) {
        C6968b.m2399d(callable, "Scheduler Callable can't be null");
        AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> abstractC6945e = f29020e;
        return abstractC6945e == null ? m2286d(callable) : m2287c(abstractC6945e, callable);
    }

    /* renamed from: g */
    public static AbstractC6915k m2283g(Callable<AbstractC6915k> callable) {
        C6968b.m2399d(callable, "Scheduler Callable can't be null");
        AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> abstractC6945e = f29021f;
        return abstractC6945e == null ? m2286d(callable) : m2287c(abstractC6945e, callable);
    }

    /* renamed from: h */
    public static AbstractC6915k m2282h(Callable<AbstractC6915k> callable) {
        C6968b.m2399d(callable, "Scheduler Callable can't be null");
        AbstractC6945e<? super Callable<AbstractC6915k>, ? extends AbstractC6915k> abstractC6945e = f29019d;
        return abstractC6945e == null ? m2286d(callable) : m2287c(abstractC6945e, callable);
    }

    /* renamed from: i */
    static boolean m2281i(Throwable th) {
        return (th instanceof C6938c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof C6932a);
    }

    /* renamed from: j */
    public static AbstractC6905b m2280j(AbstractC6905b abstractC6905b) {
        AbstractC6945e<? super AbstractC6905b, ? extends AbstractC6905b> abstractC6945e = f29028m;
        return abstractC6945e != null ? (AbstractC6905b) m2288b(abstractC6945e, abstractC6905b) : abstractC6905b;
    }

    /* renamed from: k */
    public static <T> AbstractC6907d<T> m2279k(AbstractC6907d<T> abstractC6907d) {
        AbstractC6945e<? super AbstractC6907d, ? extends AbstractC6907d> abstractC6945e = f29023h;
        return abstractC6945e != null ? (AbstractC6907d) m2288b(abstractC6945e, abstractC6907d) : abstractC6907d;
    }

    /* renamed from: l */
    public static <T> AbstractC6908e<T> m2278l(AbstractC6908e<T> abstractC6908e) {
        AbstractC6945e<? super AbstractC6908e, ? extends AbstractC6908e> abstractC6945e = f29026k;
        return abstractC6945e != null ? (AbstractC6908e) m2288b(abstractC6945e, abstractC6908e) : abstractC6908e;
    }

    /* renamed from: m */
    public static <T> AbstractC6910g<T> m2277m(AbstractC6910g<T> abstractC6910g) {
        AbstractC6945e<? super AbstractC6910g, ? extends AbstractC6910g> abstractC6945e = f29024i;
        return abstractC6945e != null ? (AbstractC6910g) m2288b(abstractC6945e, abstractC6910g) : abstractC6910g;
    }

    /* renamed from: n */
    public static <T> AbstractC6918l<T> m2276n(AbstractC6918l<T> abstractC6918l) {
        AbstractC6945e<? super AbstractC6918l, ? extends AbstractC6918l> abstractC6945e = f29027l;
        return abstractC6945e != null ? (AbstractC6918l) m2288b(abstractC6945e, abstractC6918l) : abstractC6918l;
    }

    /* renamed from: o */
    public static <T> AbstractC7060a<T> m2275o(AbstractC7060a<T> abstractC7060a) {
        AbstractC6945e<? super AbstractC7060a, ? extends AbstractC7060a> abstractC6945e = f29025j;
        return abstractC6945e != null ? (AbstractC7060a) m2288b(abstractC6945e, abstractC7060a) : abstractC7060a;
    }

    /* renamed from: p */
    public static void m2274p(Throwable th) {
        AbstractC6944d<? super Throwable> abstractC6944d = f29016a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m2281i(th)) {
            th = new C6940e(th);
        }
        if (abstractC6944d != null) {
            try {
                abstractC6944d.mo2364a(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m2270t(th2);
            }
        }
        th.printStackTrace();
        m2270t(th);
    }

    /* renamed from: q */
    public static AbstractC6915k m2273q(AbstractC6915k abstractC6915k) {
        AbstractC6945e<? super AbstractC6915k, ? extends AbstractC6915k> abstractC6945e = f29022g;
        return abstractC6945e == null ? abstractC6915k : (AbstractC6915k) m2288b(abstractC6945e, abstractC6915k);
    }

    /* renamed from: r */
    public static Runnable m2272r(Runnable runnable) {
        C6968b.m2399d(runnable, "run is null");
        AbstractC6945e<? super Runnable, ? extends Runnable> abstractC6945e = f29017b;
        return abstractC6945e == null ? runnable : (Runnable) m2288b(abstractC6945e, runnable);
    }

    /* renamed from: s */
    public static <T> AbstractC6914j<? super T> m2271s(AbstractC6910g<T> abstractC6910g, AbstractC6914j<? super T> abstractC6914j) {
        AbstractC6942b<? super AbstractC6910g, ? super AbstractC6914j, ? extends AbstractC6914j> abstractC6942b = f29029n;
        return abstractC6942b != null ? (AbstractC6914j) m2289a(abstractC6942b, abstractC6910g, abstractC6914j) : abstractC6914j;
    }

    /* renamed from: t */
    static void m2270t(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
