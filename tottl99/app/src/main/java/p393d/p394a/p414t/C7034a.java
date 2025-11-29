package p393d.p394a.p414t;

import java.util.concurrent.Callable;
import p393d.p394a.AbstractC6878b;
import p393d.p394a.AbstractC6880d;
import p393d.p394a.AbstractC6881e;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.AbstractC6891l;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6911c;
import p393d.p394a.p399p.C6913e;
import p393d.p394a.p400q.AbstractC6915b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p412h.C7024c;
import p393d.p394a.p413s.AbstractC7033a;

/* renamed from: d.a.t.a */
/* loaded from: classes2.dex */
public final class C7034a {

    /* renamed from: a */
    static volatile AbstractC6917d<? super Throwable> f26167a;

    /* renamed from: b */
    static volatile AbstractC6918e<? super Runnable, ? extends Runnable> f26168b;

    /* renamed from: c */
    static volatile AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> f26169c;

    /* renamed from: d */
    static volatile AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> f26170d;

    /* renamed from: e */
    static volatile AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> f26171e;

    /* renamed from: f */
    static volatile AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> f26172f;

    /* renamed from: g */
    static volatile AbstractC6918e<? super AbstractC6888k, ? extends AbstractC6888k> f26173g;

    /* renamed from: h */
    static volatile AbstractC6918e<? super AbstractC6880d, ? extends AbstractC6880d> f26174h;

    /* renamed from: i */
    static volatile AbstractC6918e<? super AbstractC6883g, ? extends AbstractC6883g> f26175i;

    /* renamed from: j */
    static volatile AbstractC6918e<? super AbstractC7033a, ? extends AbstractC7033a> f26176j;

    /* renamed from: k */
    static volatile AbstractC6918e<? super AbstractC6881e, ? extends AbstractC6881e> f26177k;

    /* renamed from: l */
    static volatile AbstractC6918e<? super AbstractC6891l, ? extends AbstractC6891l> f26178l;

    /* renamed from: m */
    static volatile AbstractC6918e<? super AbstractC6878b, ? extends AbstractC6878b> f26179m;

    /* renamed from: n */
    static volatile AbstractC6915b<? super AbstractC6883g, ? super AbstractC6887j, ? extends AbstractC6887j> f26180n;

    /* renamed from: a */
    static <T, U, R> R m30164a(AbstractC6915b<T, U, R> abstractC6915b, T t, U u) {
        try {
            return abstractC6915b.mo10725a(t, u);
        } catch (Throwable th) {
            throw C7024c.m30150c(th);
        }
    }

    /* renamed from: b */
    static <T, R> R m30165b(AbstractC6918e<T, R> abstractC6918e, T t) {
        try {
            return abstractC6918e.apply(t);
        } catch (Throwable th) {
            throw C7024c.m30150c(th);
        }
    }

    /* renamed from: c */
    static AbstractC6888k m30166c(AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> abstractC6918e, Callable<AbstractC6888k> callable) {
        return (AbstractC6888k) C6941b.m29982d(m30165b(abstractC6918e, callable), "Scheduler Callable result can't be null");
    }

    /* renamed from: d */
    static AbstractC6888k m30167d(Callable<AbstractC6888k> callable) {
        try {
            return (AbstractC6888k) C6941b.m29982d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw C7024c.m30150c(th);
        }
    }

    /* renamed from: e */
    public static AbstractC6888k m30168e(Callable<AbstractC6888k> callable) {
        C6941b.m29982d(callable, "Scheduler Callable can't be null");
        AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> abstractC6918e = f26169c;
        return abstractC6918e == null ? m30167d(callable) : m30166c(abstractC6918e, callable);
    }

    /* renamed from: f */
    public static AbstractC6888k m30169f(Callable<AbstractC6888k> callable) {
        C6941b.m29982d(callable, "Scheduler Callable can't be null");
        AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> abstractC6918e = f26171e;
        return abstractC6918e == null ? m30167d(callable) : m30166c(abstractC6918e, callable);
    }

    /* renamed from: g */
    public static AbstractC6888k m30170g(Callable<AbstractC6888k> callable) {
        C6941b.m29982d(callable, "Scheduler Callable can't be null");
        AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> abstractC6918e = f26172f;
        return abstractC6918e == null ? m30167d(callable) : m30166c(abstractC6918e, callable);
    }

    /* renamed from: h */
    public static AbstractC6888k m30171h(Callable<AbstractC6888k> callable) {
        C6941b.m29982d(callable, "Scheduler Callable can't be null");
        AbstractC6918e<? super Callable<AbstractC6888k>, ? extends AbstractC6888k> abstractC6918e = f26170d;
        return abstractC6918e == null ? m30167d(callable) : m30166c(abstractC6918e, callable);
    }

    /* renamed from: i */
    static boolean m30172i(Throwable th) {
        return (th instanceof C6911c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof C6905a);
    }

    /* renamed from: j */
    public static AbstractC6878b m30173j(AbstractC6878b abstractC6878b) {
        AbstractC6918e<? super AbstractC6878b, ? extends AbstractC6878b> abstractC6918e = f26179m;
        return abstractC6918e != null ? (AbstractC6878b) m30165b(abstractC6918e, abstractC6878b) : abstractC6878b;
    }

    /* renamed from: k */
    public static <T> AbstractC6880d<T> m30174k(AbstractC6880d<T> abstractC6880d) {
        AbstractC6918e<? super AbstractC6880d, ? extends AbstractC6880d> abstractC6918e = f26174h;
        return abstractC6918e != null ? (AbstractC6880d) m30165b(abstractC6918e, abstractC6880d) : abstractC6880d;
    }

    /* renamed from: l */
    public static <T> AbstractC6881e<T> m30175l(AbstractC6881e<T> abstractC6881e) {
        AbstractC6918e<? super AbstractC6881e, ? extends AbstractC6881e> abstractC6918e = f26177k;
        return abstractC6918e != null ? (AbstractC6881e) m30165b(abstractC6918e, abstractC6881e) : abstractC6881e;
    }

    /* renamed from: m */
    public static <T> AbstractC6883g<T> m30176m(AbstractC6883g<T> abstractC6883g) {
        AbstractC6918e<? super AbstractC6883g, ? extends AbstractC6883g> abstractC6918e = f26175i;
        return abstractC6918e != null ? (AbstractC6883g) m30165b(abstractC6918e, abstractC6883g) : abstractC6883g;
    }

    /* renamed from: n */
    public static <T> AbstractC6891l<T> m30177n(AbstractC6891l<T> abstractC6891l) {
        AbstractC6918e<? super AbstractC6891l, ? extends AbstractC6891l> abstractC6918e = f26178l;
        return abstractC6918e != null ? (AbstractC6891l) m30165b(abstractC6918e, abstractC6891l) : abstractC6891l;
    }

    /* renamed from: o */
    public static <T> AbstractC7033a<T> m30178o(AbstractC7033a<T> abstractC7033a) {
        AbstractC6918e<? super AbstractC7033a, ? extends AbstractC7033a> abstractC6918e = f26176j;
        return abstractC6918e != null ? (AbstractC7033a) m30165b(abstractC6918e, abstractC7033a) : abstractC7033a;
    }

    /* renamed from: p */
    public static void m30179p(Throwable th) {
        AbstractC6917d<? super Throwable> abstractC6917d = f26167a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m30172i(th)) {
            th = new C6913e(th);
        }
        if (abstractC6917d != null) {
            try {
                abstractC6917d.mo6760a(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m30183t(th2);
            }
        }
        th.printStackTrace();
        m30183t(th);
    }

    /* renamed from: q */
    public static AbstractC6888k m30180q(AbstractC6888k abstractC6888k) {
        AbstractC6918e<? super AbstractC6888k, ? extends AbstractC6888k> abstractC6918e = f26173g;
        return abstractC6918e == null ? abstractC6888k : (AbstractC6888k) m30165b(abstractC6918e, abstractC6888k);
    }

    /* renamed from: r */
    public static Runnable m30181r(Runnable runnable) {
        C6941b.m29982d(runnable, "run is null");
        AbstractC6918e<? super Runnable, ? extends Runnable> abstractC6918e = f26168b;
        return abstractC6918e == null ? runnable : (Runnable) m30165b(abstractC6918e, runnable);
    }

    /* renamed from: s */
    public static <T> AbstractC6887j<? super T> m30182s(AbstractC6883g<T> abstractC6883g, AbstractC6887j<? super T> abstractC6887j) {
        AbstractC6915b<? super AbstractC6883g, ? super AbstractC6887j, ? extends AbstractC6887j> abstractC6915b = f26180n;
        return abstractC6915b != null ? (AbstractC6887j) m30164a(abstractC6915b, abstractC6883g, abstractC6887j) : abstractC6887j;
    }

    /* renamed from: t */
    static void m30183t(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
