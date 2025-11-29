package p397d.p398a.p418t;

import java.util.concurrent.Callable;
import p397d.p398a.AbstractC7247b;
import p397d.p398a.AbstractC7249d;
import p397d.p398a.AbstractC7250e;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.AbstractC7260l;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7280c;
import p397d.p398a.p403p.C7282e;
import p397d.p398a.p404q.AbstractC7284b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p416h.C7393c;
import p397d.p398a.p417s.AbstractC7402a;

/* renamed from: d.a.t.a */
/* loaded from: classes2.dex */
public final class C7403a {

    /* renamed from: a */
    static volatile AbstractC7286d<? super Throwable> f29774a;

    /* renamed from: b */
    static volatile AbstractC7287e<? super Runnable, ? extends Runnable> f29775b;

    /* renamed from: c */
    static volatile AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> f29776c;

    /* renamed from: d */
    static volatile AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> f29777d;

    /* renamed from: e */
    static volatile AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> f29778e;

    /* renamed from: f */
    static volatile AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> f29779f;

    /* renamed from: g */
    static volatile AbstractC7287e<? super AbstractC7257k, ? extends AbstractC7257k> f29780g;

    /* renamed from: h */
    static volatile AbstractC7287e<? super AbstractC7249d, ? extends AbstractC7249d> f29781h;

    /* renamed from: i */
    static volatile AbstractC7287e<? super AbstractC7252g, ? extends AbstractC7252g> f29782i;

    /* renamed from: j */
    static volatile AbstractC7287e<? super AbstractC7402a, ? extends AbstractC7402a> f29783j;

    /* renamed from: k */
    static volatile AbstractC7287e<? super AbstractC7250e, ? extends AbstractC7250e> f29784k;

    /* renamed from: l */
    static volatile AbstractC7287e<? super AbstractC7260l, ? extends AbstractC7260l> f29785l;

    /* renamed from: m */
    static volatile AbstractC7287e<? super AbstractC7247b, ? extends AbstractC7247b> f29786m;

    /* renamed from: n */
    static volatile AbstractC7284b<? super AbstractC7252g, ? super AbstractC7256j, ? extends AbstractC7256j> f29787n;

    /* renamed from: a */
    static <T, U, R> R m2418a(AbstractC7284b<T, U, R> abstractC7284b, T t, U u) {
        try {
            return abstractC7284b.mo2542a(t, u);
        } catch (Throwable th) {
            throw C7393c.m2432c(th);
        }
    }

    /* renamed from: b */
    static <T, R> R m2417b(AbstractC7287e<T, R> abstractC7287e, T t) {
        try {
            return abstractC7287e.apply(t);
        } catch (Throwable th) {
            throw C7393c.m2432c(th);
        }
    }

    /* renamed from: c */
    static AbstractC7257k m2416c(AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> abstractC7287e, Callable<AbstractC7257k> callable) {
        return (AbstractC7257k) C7310b.m2528d(m2417b(abstractC7287e, callable), "Scheduler Callable result can't be null");
    }

    /* renamed from: d */
    static AbstractC7257k m2415d(Callable<AbstractC7257k> callable) {
        try {
            return (AbstractC7257k) C7310b.m2528d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw C7393c.m2432c(th);
        }
    }

    /* renamed from: e */
    public static AbstractC7257k m2414e(Callable<AbstractC7257k> callable) {
        C7310b.m2528d(callable, "Scheduler Callable can't be null");
        AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> abstractC7287e = f29776c;
        return abstractC7287e == null ? m2415d(callable) : m2416c(abstractC7287e, callable);
    }

    /* renamed from: f */
    public static AbstractC7257k m2413f(Callable<AbstractC7257k> callable) {
        C7310b.m2528d(callable, "Scheduler Callable can't be null");
        AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> abstractC7287e = f29778e;
        return abstractC7287e == null ? m2415d(callable) : m2416c(abstractC7287e, callable);
    }

    /* renamed from: g */
    public static AbstractC7257k m2412g(Callable<AbstractC7257k> callable) {
        C7310b.m2528d(callable, "Scheduler Callable can't be null");
        AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> abstractC7287e = f29779f;
        return abstractC7287e == null ? m2415d(callable) : m2416c(abstractC7287e, callable);
    }

    /* renamed from: h */
    public static AbstractC7257k m2411h(Callable<AbstractC7257k> callable) {
        C7310b.m2528d(callable, "Scheduler Callable can't be null");
        AbstractC7287e<? super Callable<AbstractC7257k>, ? extends AbstractC7257k> abstractC7287e = f29777d;
        return abstractC7287e == null ? m2415d(callable) : m2416c(abstractC7287e, callable);
    }

    /* renamed from: i */
    static boolean m2410i(Throwable th) {
        return (th instanceof C7280c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof C7274a);
    }

    /* renamed from: j */
    public static AbstractC7247b m2409j(AbstractC7247b abstractC7247b) {
        AbstractC7287e<? super AbstractC7247b, ? extends AbstractC7247b> abstractC7287e = f29786m;
        return abstractC7287e != null ? (AbstractC7247b) m2417b(abstractC7287e, abstractC7247b) : abstractC7247b;
    }

    /* renamed from: k */
    public static <T> AbstractC7249d<T> m2408k(AbstractC7249d<T> abstractC7249d) {
        AbstractC7287e<? super AbstractC7249d, ? extends AbstractC7249d> abstractC7287e = f29781h;
        return abstractC7287e != null ? (AbstractC7249d) m2417b(abstractC7287e, abstractC7249d) : abstractC7249d;
    }

    /* renamed from: l */
    public static <T> AbstractC7250e<T> m2407l(AbstractC7250e<T> abstractC7250e) {
        AbstractC7287e<? super AbstractC7250e, ? extends AbstractC7250e> abstractC7287e = f29784k;
        return abstractC7287e != null ? (AbstractC7250e) m2417b(abstractC7287e, abstractC7250e) : abstractC7250e;
    }

    /* renamed from: m */
    public static <T> AbstractC7252g<T> m2406m(AbstractC7252g<T> abstractC7252g) {
        AbstractC7287e<? super AbstractC7252g, ? extends AbstractC7252g> abstractC7287e = f29782i;
        return abstractC7287e != null ? (AbstractC7252g) m2417b(abstractC7287e, abstractC7252g) : abstractC7252g;
    }

    /* renamed from: n */
    public static <T> AbstractC7260l<T> m2405n(AbstractC7260l<T> abstractC7260l) {
        AbstractC7287e<? super AbstractC7260l, ? extends AbstractC7260l> abstractC7287e = f29785l;
        return abstractC7287e != null ? (AbstractC7260l) m2417b(abstractC7287e, abstractC7260l) : abstractC7260l;
    }

    /* renamed from: o */
    public static <T> AbstractC7402a<T> m2404o(AbstractC7402a<T> abstractC7402a) {
        AbstractC7287e<? super AbstractC7402a, ? extends AbstractC7402a> abstractC7287e = f29783j;
        return abstractC7287e != null ? (AbstractC7402a) m2417b(abstractC7287e, abstractC7402a) : abstractC7402a;
    }

    /* renamed from: p */
    public static void m2403p(Throwable th) {
        AbstractC7286d<? super Throwable> abstractC7286d = f29774a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m2410i(th)) {
            th = new C7282e(th);
        }
        if (abstractC7286d != null) {
            try {
                abstractC7286d.mo2493a(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m2399t(th2);
            }
        }
        th.printStackTrace();
        m2399t(th);
    }

    /* renamed from: q */
    public static AbstractC7257k m2402q(AbstractC7257k abstractC7257k) {
        AbstractC7287e<? super AbstractC7257k, ? extends AbstractC7257k> abstractC7287e = f29780g;
        return abstractC7287e == null ? abstractC7257k : (AbstractC7257k) m2417b(abstractC7287e, abstractC7257k);
    }

    /* renamed from: r */
    public static Runnable m2401r(Runnable runnable) {
        C7310b.m2528d(runnable, "run is null");
        AbstractC7287e<? super Runnable, ? extends Runnable> abstractC7287e = f29775b;
        return abstractC7287e == null ? runnable : (Runnable) m2417b(abstractC7287e, runnable);
    }

    /* renamed from: s */
    public static <T> AbstractC7256j<? super T> m2400s(AbstractC7252g<T> abstractC7252g, AbstractC7256j<? super T> abstractC7256j) {
        AbstractC7284b<? super AbstractC7252g, ? super AbstractC7256j, ? extends AbstractC7256j> abstractC7284b = f29787n;
        return abstractC7284b != null ? (AbstractC7256j) m2418a(abstractC7284b, abstractC7252g, abstractC7256j) : abstractC7256j;
    }

    /* renamed from: t */
    static void m2399t(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
