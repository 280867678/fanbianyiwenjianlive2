package io.reactivex.p470e;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17755b;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.schedulers.C18479a;
import io.reactivex.internal.schedulers.C18487e;
import io.reactivex.internal.schedulers.C18491f;
import io.reactivex.internal.schedulers.C18499k;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17771e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p469d.AbstractC17786a;
import io.reactivex.parallel.AbstractC18562a;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.e.a */
/* loaded from: classes3.dex */
public final class C17793a {
    @AbstractC17759f

    /* renamed from: a */
    static volatile AbstractC17773g<? super Throwable> f56404a;
    @AbstractC17759f

    /* renamed from: b */
    static volatile AbstractC17774h<? super Runnable, ? extends Runnable> f56405b;
    @AbstractC17759f

    /* renamed from: c */
    static volatile AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> f56406c;
    @AbstractC17759f

    /* renamed from: d */
    static volatile AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> f56407d;
    @AbstractC17759f

    /* renamed from: e */
    static volatile AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> f56408e;
    @AbstractC17759f

    /* renamed from: f */
    static volatile AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> f56409f;
    @AbstractC17759f

    /* renamed from: g */
    static volatile AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> f56410g;
    @AbstractC17759f

    /* renamed from: h */
    static volatile AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> f56411h;
    @AbstractC17759f

    /* renamed from: i */
    static volatile AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> f56412i;
    @AbstractC17759f

    /* renamed from: j */
    static volatile AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> f56413j;
    @AbstractC17759f

    /* renamed from: k */
    static volatile AbstractC17774h<? super AbstractC18536j, ? extends AbstractC18536j> f56414k;
    @AbstractC17759f

    /* renamed from: l */
    static volatile AbstractC17774h<? super AbstractC17764a, ? extends AbstractC17764a> f56415l;
    @AbstractC17759f

    /* renamed from: m */
    static volatile AbstractC17774h<? super AbstractC18590z, ? extends AbstractC18590z> f56416m;
    @AbstractC17759f

    /* renamed from: n */
    static volatile AbstractC17774h<? super AbstractC17786a, ? extends AbstractC17786a> f56417n;
    @AbstractC17759f

    /* renamed from: o */
    static volatile AbstractC17774h<? super AbstractC18571q, ? extends AbstractC18571q> f56418o;
    @AbstractC17759f

    /* renamed from: p */
    static volatile AbstractC17774h<? super AbstractC17748ai, ? extends AbstractC17748ai> f56419p;
    @AbstractC17759f

    /* renamed from: q */
    static volatile AbstractC17774h<? super AbstractC17725a, ? extends AbstractC17725a> f56420q;
    @AbstractC17759f

    /* renamed from: r */
    static volatile AbstractC17774h<? super AbstractC18562a, ? extends AbstractC18562a> f56421r;
    @AbstractC17759f

    /* renamed from: s */
    static volatile AbstractC17769c<? super AbstractC18536j, ? super AbstractC20360c, ? extends AbstractC20360c> f56422s;
    @AbstractC17759f

    /* renamed from: t */
    static volatile AbstractC17769c<? super AbstractC18571q, ? super AbstractC18584t, ? extends AbstractC18584t> f56423t;
    @AbstractC17759f

    /* renamed from: u */
    static volatile AbstractC17769c<? super AbstractC18590z, ? super AbstractC17742ag, ? extends AbstractC17742ag> f56424u;
    @AbstractC17759f

    /* renamed from: v */
    static volatile AbstractC17769c<? super AbstractC17748ai, ? super AbstractC17751al, ? extends AbstractC17751al> f56425v;
    @AbstractC17759f

    /* renamed from: w */
    static volatile AbstractC17769c<? super AbstractC17725a, ? super AbstractC17785d, ? extends AbstractC17785d> f56426w;
    @AbstractC17759f

    /* renamed from: x */
    static volatile AbstractC17771e f56427x;

    /* renamed from: y */
    static volatile boolean f56428y;

    /* renamed from: z */
    static volatile boolean f56429z;

    /* renamed from: a */
    public static void m17113a() {
        f56428y = true;
    }

    /* renamed from: b */
    public static boolean m17086b() {
        return f56428y;
    }

    /* renamed from: a */
    public static void m17087a(boolean z) {
        if (!f56428y) {
            f56429z = z;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: c */
    public static boolean m17079c() {
        return f56429z;
    }

    @AbstractC17759f
    /* renamed from: d */
    public static AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> m17072d() {
        return f56410g;
    }

    @AbstractC17759f
    /* renamed from: e */
    public static AbstractC17773g<? super Throwable> m17066e() {
        return f56404a;
    }

    @AbstractC17759f
    /* renamed from: f */
    public static AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> m17062f() {
        return f56406c;
    }

    @AbstractC17759f
    /* renamed from: g */
    public static AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> m17060g() {
        return f56408e;
    }

    @AbstractC17759f
    /* renamed from: h */
    public static AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> m17058h() {
        return f56409f;
    }

    @AbstractC17759f
    /* renamed from: i */
    public static AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> m17056i() {
        return f56407d;
    }

    @AbstractC17759f
    /* renamed from: j */
    public static AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> m17054j() {
        return f56412i;
    }

    @AbstractC17759f
    /* renamed from: k */
    public static AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> m17052k() {
        return f56413j;
    }

    @AbstractC17759f
    /* renamed from: l */
    public static AbstractC17774h<? super Runnable, ? extends Runnable> m17050l() {
        return f56405b;
    }

    @AbstractC17759f
    /* renamed from: m */
    public static AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> m17048m() {
        return f56411h;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17743ah m17089a(@AbstractC17758e Callable<AbstractC17743ah> callable) {
        C17871a.m16931a(callable, "Scheduler Callable can't be null");
        AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar = f56406c;
        if (hVar == null) {
            return m17063e(callable);
        }
        return m17100a(hVar, callable);
    }

    @AbstractC17758e
    /* renamed from: b */
    public static AbstractC17743ah m17081b(@AbstractC17758e Callable<AbstractC17743ah> callable) {
        C17871a.m16931a(callable, "Scheduler Callable can't be null");
        AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar = f56408e;
        if (hVar == null) {
            return m17063e(callable);
        }
        return m17100a(hVar, callable);
    }

    @AbstractC17758e
    /* renamed from: c */
    public static AbstractC17743ah m17074c(@AbstractC17758e Callable<AbstractC17743ah> callable) {
        C17871a.m16931a(callable, "Scheduler Callable can't be null");
        AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar = f56409f;
        if (hVar == null) {
            return m17063e(callable);
        }
        return m17100a(hVar, callable);
    }

    @AbstractC17758e
    /* renamed from: d */
    public static AbstractC17743ah m17068d(@AbstractC17758e Callable<AbstractC17743ah> callable) {
        C17871a.m16931a(callable, "Scheduler Callable can't be null");
        AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar = f56407d;
        if (hVar == null) {
            return m17063e(callable);
        }
        return m17100a(hVar, callable);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17743ah m17110a(@AbstractC17758e AbstractC17743ah ahVar) {
        AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar = f56410g;
        return hVar == null ? ahVar : (AbstractC17743ah) m17101a((AbstractC17774h<AbstractC17743ah, Object>) hVar, ahVar);
    }

    /* renamed from: a */
    public static void m17090a(@AbstractC17758e Throwable th) {
        AbstractC17773g<? super Throwable> gVar = f56404a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m17082b(th)) {
            th = new UndeliverableException(th);
        }
        if (gVar != null) {
            try {
                gVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m17075c(th2);
            }
        }
        th.printStackTrace();
        m17075c(th);
    }

    /* renamed from: b */
    static boolean m17082b(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* renamed from: c */
    static void m17075c(@AbstractC17758e Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    @AbstractC17758e
    /* renamed from: b */
    public static AbstractC17743ah m17085b(@AbstractC17758e AbstractC17743ah ahVar) {
        AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar = f56412i;
        return hVar == null ? ahVar : (AbstractC17743ah) m17101a((AbstractC17774h<AbstractC17743ah, Object>) hVar, ahVar);
    }

    @AbstractC17758e
    /* renamed from: c */
    public static AbstractC17743ah m17078c(@AbstractC17758e AbstractC17743ah ahVar) {
        AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar = f56413j;
        return hVar == null ? ahVar : (AbstractC17743ah) m17101a((AbstractC17774h<AbstractC17743ah, Object>) hVar, ahVar);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static Runnable m17091a(@AbstractC17758e Runnable runnable) {
        C17871a.m16931a(runnable, "run is null");
        AbstractC17774h<? super Runnable, ? extends Runnable> hVar = f56405b;
        return hVar == null ? runnable : (Runnable) m17101a((AbstractC17774h<Runnable, Object>) hVar, runnable);
    }

    @AbstractC17758e
    /* renamed from: d */
    public static AbstractC17743ah m17071d(@AbstractC17758e AbstractC17743ah ahVar) {
        AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar = f56411h;
        return hVar == null ? ahVar : (AbstractC17743ah) m17101a((AbstractC17774h<AbstractC17743ah, Object>) hVar, ahVar);
    }

    /* renamed from: n */
    public static void m17046n() {
        m17103a((AbstractC17773g<? super Throwable>) null);
        m17057h(null);
        m17102a((AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah>) null);
        m17083b((AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah>) null);
        m17061f(null);
        m17076c((AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah>) null);
        m17055i(null);
        m17064e((AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah>) null);
        m17059g(null);
        m17069d((AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah>) null);
        m17051k(null);
        m17084b((AbstractC17769c<? super AbstractC18536j, ? super AbstractC20360c, ? extends AbstractC20360c>) null);
        m17045n(null);
        m17070d((AbstractC17769c<? super AbstractC18590z, ? super AbstractC17742ag, ? extends AbstractC17742ag>) null);
        m17041p(null);
        m17065e((AbstractC17769c<? super AbstractC17748ai, ? super AbstractC17751al, ? extends AbstractC17751al>) null);
        m17053j(null);
        m17106a((AbstractC17769c<? super AbstractC17725a, ? super AbstractC17785d, ? extends AbstractC17785d>) null);
        m17047m(null);
        m17043o(null);
        m17049l(null);
        m17077c((AbstractC17769c<? super AbstractC18571q, AbstractC18584t, ? extends AbstractC18584t>) null);
        m17039q(null);
        m17087a(false);
        m17104a((AbstractC17771e) null);
    }

    /* renamed from: a */
    public static void m17102a(@AbstractC17759f AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56410g = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: a */
    public static void m17103a(@AbstractC17759f AbstractC17773g<? super Throwable> gVar) {
        if (!f56428y) {
            f56404a = gVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: b */
    public static void m17083b(@AbstractC17759f AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56406c = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: c */
    public static void m17076c(@AbstractC17759f AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56408e = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: d */
    public static void m17069d(@AbstractC17759f AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56409f = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: e */
    public static void m17064e(@AbstractC17759f AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56407d = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: f */
    public static void m17061f(@AbstractC17759f AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56412i = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: g */
    public static void m17059g(@AbstractC17759f AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56413j = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: h */
    public static void m17057h(@AbstractC17759f AbstractC17774h<? super Runnable, ? extends Runnable> hVar) {
        if (!f56428y) {
            f56405b = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: i */
    public static void m17055i(@AbstractC17759f AbstractC17774h<? super AbstractC17743ah, ? extends AbstractC17743ah> hVar) {
        if (!f56428y) {
            f56411h = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: o */
    static void m17044o() {
        f56428y = false;
    }

    @AbstractC17759f
    /* renamed from: p */
    public static AbstractC17774h<? super AbstractC17725a, ? extends AbstractC17725a> m17042p() {
        return f56420q;
    }

    @AbstractC17759f
    /* renamed from: q */
    public static AbstractC17769c<? super AbstractC17725a, ? super AbstractC17785d, ? extends AbstractC17785d> m17040q() {
        return f56426w;
    }

    @AbstractC17759f
    /* renamed from: r */
    public static AbstractC17774h<? super AbstractC18536j, ? extends AbstractC18536j> m17038r() {
        return f56414k;
    }

    @AbstractC17759f
    /* renamed from: s */
    public static AbstractC17774h<? super AbstractC17764a, ? extends AbstractC17764a> m17037s() {
        return f56415l;
    }

    @AbstractC17759f
    /* renamed from: t */
    public static AbstractC17769c<? super AbstractC18536j, ? super AbstractC20360c, ? extends AbstractC20360c> m17036t() {
        return f56422s;
    }

    @AbstractC17759f
    /* renamed from: u */
    public static AbstractC17769c<? super AbstractC18571q, ? super AbstractC18584t, ? extends AbstractC18584t> m17035u() {
        return f56423t;
    }

    @AbstractC17759f
    /* renamed from: v */
    public static AbstractC17774h<? super AbstractC18571q, ? extends AbstractC18571q> m17034v() {
        return f56418o;
    }

    @AbstractC17759f
    /* renamed from: w */
    public static AbstractC17774h<? super AbstractC17748ai, ? extends AbstractC17748ai> m17033w() {
        return f56419p;
    }

    @AbstractC17759f
    /* renamed from: x */
    public static AbstractC17769c<? super AbstractC17748ai, ? super AbstractC17751al, ? extends AbstractC17751al> m17032x() {
        return f56425v;
    }

    @AbstractC17759f
    /* renamed from: y */
    public static AbstractC17774h<? super AbstractC18590z, ? extends AbstractC18590z> m17031y() {
        return f56416m;
    }

    @AbstractC17759f
    /* renamed from: z */
    public static AbstractC17774h<? super AbstractC17786a, ? extends AbstractC17786a> m17030z() {
        return f56417n;
    }

    @AbstractC17759f
    /* renamed from: A */
    public static AbstractC17769c<? super AbstractC18590z, ? super AbstractC17742ag, ? extends AbstractC17742ag> m17117A() {
        return f56424u;
    }

    /* renamed from: j */
    public static void m17053j(@AbstractC17759f AbstractC17774h<? super AbstractC17725a, ? extends AbstractC17725a> hVar) {
        if (!f56428y) {
            f56420q = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: a */
    public static void m17106a(@AbstractC17759f AbstractC17769c<? super AbstractC17725a, ? super AbstractC17785d, ? extends AbstractC17785d> cVar) {
        if (!f56428y) {
            f56426w = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: k */
    public static void m17051k(@AbstractC17759f AbstractC17774h<? super AbstractC18536j, ? extends AbstractC18536j> hVar) {
        if (!f56428y) {
            f56414k = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: l */
    public static void m17049l(@AbstractC17759f AbstractC17774h<? super AbstractC18571q, ? extends AbstractC18571q> hVar) {
        if (!f56428y) {
            f56418o = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: m */
    public static void m17047m(@AbstractC17759f AbstractC17774h<? super AbstractC17764a, ? extends AbstractC17764a> hVar) {
        if (!f56428y) {
            f56415l = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: b */
    public static void m17084b(@AbstractC17759f AbstractC17769c<? super AbstractC18536j, ? super AbstractC20360c, ? extends AbstractC20360c> cVar) {
        if (!f56428y) {
            f56422s = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: c */
    public static void m17077c(@AbstractC17759f AbstractC17769c<? super AbstractC18571q, AbstractC18584t, ? extends AbstractC18584t> cVar) {
        if (!f56428y) {
            f56423t = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: n */
    public static void m17045n(@AbstractC17759f AbstractC17774h<? super AbstractC18590z, ? extends AbstractC18590z> hVar) {
        if (!f56428y) {
            f56416m = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: o */
    public static void m17043o(@AbstractC17759f AbstractC17774h<? super AbstractC17786a, ? extends AbstractC17786a> hVar) {
        if (!f56428y) {
            f56417n = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: d */
    public static void m17070d(@AbstractC17759f AbstractC17769c<? super AbstractC18590z, ? super AbstractC17742ag, ? extends AbstractC17742ag> cVar) {
        if (!f56428y) {
            f56424u = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: p */
    public static void m17041p(@AbstractC17759f AbstractC17774h<? super AbstractC17748ai, ? extends AbstractC17748ai> hVar) {
        if (!f56428y) {
            f56419p = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    /* renamed from: e */
    public static void m17065e(@AbstractC17759f AbstractC17769c<? super AbstractC17748ai, ? super AbstractC17751al, ? extends AbstractC17751al> cVar) {
        if (!f56428y) {
            f56425v = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC20360c<? super T> m17097a(@AbstractC17758e AbstractC18536j<T> jVar, @AbstractC17758e AbstractC20360c<? super T> cVar) {
        AbstractC17769c<? super AbstractC18536j, ? super AbstractC20360c, ? extends AbstractC20360c> cVar2 = f56422s;
        return cVar2 != null ? (AbstractC20360c) m17105a(cVar2, jVar, cVar) : cVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC17742ag<? super T> m17092a(@AbstractC17758e AbstractC18590z<T> zVar, @AbstractC17758e AbstractC17742ag<? super T> agVar) {
        AbstractC17769c<? super AbstractC18590z, ? super AbstractC17742ag, ? extends AbstractC17742ag> cVar = f56424u;
        return cVar != null ? (AbstractC17742ag) m17105a(cVar, zVar, agVar) : agVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC17751al<? super T> m17108a(@AbstractC17758e AbstractC17748ai<T> aiVar, @AbstractC17758e AbstractC17751al<? super T> alVar) {
        AbstractC17769c<? super AbstractC17748ai, ? super AbstractC17751al, ? extends AbstractC17751al> cVar = f56425v;
        return cVar != null ? (AbstractC17751al) m17105a(cVar, aiVar, alVar) : alVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17785d m17111a(@AbstractC17758e AbstractC17725a aVar, @AbstractC17758e AbstractC17785d dVar) {
        AbstractC17769c<? super AbstractC17725a, ? super AbstractC17785d, ? extends AbstractC17785d> cVar = f56426w;
        return cVar != null ? (AbstractC17785d) m17105a(cVar, aVar, dVar) : dVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18584t<? super T> m17094a(@AbstractC17758e AbstractC18571q<T> qVar, @AbstractC17758e AbstractC18584t<? super T> tVar) {
        AbstractC17769c<? super AbstractC18571q, ? super AbstractC18584t, ? extends AbstractC18584t> cVar = f56423t;
        return cVar != null ? (AbstractC18584t) m17105a(cVar, qVar, tVar) : tVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18571q<T> m17095a(@AbstractC17758e AbstractC18571q<T> qVar) {
        AbstractC17774h<? super AbstractC18571q, ? extends AbstractC18571q> hVar = f56418o;
        return hVar != null ? (AbstractC18571q) m17101a((AbstractC17774h<AbstractC18571q<T>, Object>) hVar, qVar) : qVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18536j<T> m17098a(@AbstractC17758e AbstractC18536j<T> jVar) {
        AbstractC17774h<? super AbstractC18536j, ? extends AbstractC18536j> hVar = f56414k;
        return hVar != null ? (AbstractC18536j) m17101a((AbstractC17774h<AbstractC18536j<T>, Object>) hVar, jVar) : jVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC17764a<T> m17107a(@AbstractC17758e AbstractC17764a<T> aVar) {
        AbstractC17774h<? super AbstractC17764a, ? extends AbstractC17764a> hVar = f56415l;
        return hVar != null ? (AbstractC17764a) m17101a((AbstractC17774h<AbstractC17764a<T>, Object>) hVar, aVar) : aVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18590z<T> m17093a(@AbstractC17758e AbstractC18590z<T> zVar) {
        AbstractC17774h<? super AbstractC18590z, ? extends AbstractC18590z> hVar = f56416m;
        return hVar != null ? (AbstractC18590z) m17101a((AbstractC17774h<AbstractC18590z<T>, Object>) hVar, zVar) : zVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC17786a<T> m17099a(@AbstractC17758e AbstractC17786a<T> aVar) {
        AbstractC17774h<? super AbstractC17786a, ? extends AbstractC17786a> hVar = f56417n;
        return hVar != null ? (AbstractC17786a) m17101a((AbstractC17774h<AbstractC17786a<T>, Object>) hVar, aVar) : aVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC17748ai<T> m17109a(@AbstractC17758e AbstractC17748ai<T> aiVar) {
        AbstractC17774h<? super AbstractC17748ai, ? extends AbstractC17748ai> hVar = f56419p;
        return hVar != null ? (AbstractC17748ai) m17101a((AbstractC17774h<AbstractC17748ai<T>, Object>) hVar, aiVar) : aiVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17725a m17112a(@AbstractC17758e AbstractC17725a aVar) {
        AbstractC17774h<? super AbstractC17725a, ? extends AbstractC17725a> hVar = f56420q;
        return hVar != null ? (AbstractC17725a) m17101a((AbstractC17774h<AbstractC17725a, Object>) hVar, aVar) : aVar;
    }

    @AbstractC17755b
    /* renamed from: q */
    public static void m17039q(@AbstractC17759f AbstractC17774h<? super AbstractC18562a, ? extends AbstractC18562a> hVar) {
        if (!f56428y) {
            f56421r = hVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @AbstractC17755b
    @AbstractC17759f
    /* renamed from: B */
    public static AbstractC17774h<? super AbstractC18562a, ? extends AbstractC18562a> m17116B() {
        return f56421r;
    }

    @AbstractC17755b
    @AbstractC17758e
    /* renamed from: a */
    public static <T> AbstractC18562a<T> m17096a(@AbstractC17758e AbstractC18562a<T> aVar) {
        AbstractC17774h<? super AbstractC18562a, ? extends AbstractC18562a> hVar = f56421r;
        return hVar != null ? (AbstractC18562a) m17101a((AbstractC17774h<AbstractC18562a<T>, Object>) hVar, aVar) : aVar;
    }

    /* renamed from: C */
    public static boolean m17115C() {
        AbstractC17771e eVar = f56427x;
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.getAsBoolean();
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* renamed from: a */
    public static void m17104a(@AbstractC17759f AbstractC17771e eVar) {
        if (!f56428y) {
            f56427x = eVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @AbstractC17759f
    /* renamed from: D */
    public static AbstractC17771e m17114D() {
        return f56427x;
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17743ah m17088a(@AbstractC17758e ThreadFactory threadFactory) {
        return new C18479a((ThreadFactory) C17871a.m16931a(threadFactory, "threadFactory is null"));
    }

    @AbstractC17758e
    /* renamed from: b */
    public static AbstractC17743ah m17080b(@AbstractC17758e ThreadFactory threadFactory) {
        return new C18487e((ThreadFactory) C17871a.m16931a(threadFactory, "threadFactory is null"));
    }

    @AbstractC17758e
    /* renamed from: c */
    public static AbstractC17743ah m17073c(@AbstractC17758e ThreadFactory threadFactory) {
        return new C18491f((ThreadFactory) C17871a.m16931a(threadFactory, "threadFactory is null"));
    }

    @AbstractC17758e
    /* renamed from: d */
    public static AbstractC17743ah m17067d(@AbstractC17758e ThreadFactory threadFactory) {
        return new C18499k((ThreadFactory) C17871a.m16931a(threadFactory, "threadFactory is null"));
    }

    @AbstractC17758e
    /* renamed from: a */
    static <T, R> R m17101a(@AbstractC17758e AbstractC17774h<T, R> hVar, @AbstractC17758e T t) {
        try {
            return hVar.apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17758e
    /* renamed from: a */
    static <T, U, R> R m17105a(@AbstractC17758e AbstractC17769c<T, U, R> cVar, @AbstractC17758e T t, @AbstractC17758e U u) {
        try {
            return cVar.apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17758e
    /* renamed from: e */
    static AbstractC17743ah m17063e(@AbstractC17758e Callable<AbstractC17743ah> callable) {
        try {
            return (AbstractC17743ah) C17871a.m16931a(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    @AbstractC17758e
    /* renamed from: a */
    static AbstractC17743ah m17100a(@AbstractC17758e AbstractC17774h<? super Callable<AbstractC17743ah>, ? extends AbstractC17743ah> hVar, Callable<AbstractC17743ah> callable) {
        return (AbstractC17743ah) C17871a.m16931a(m17101a((AbstractC17774h<Callable<AbstractC17743ah>, Object>) hVar, callable), "Scheduler Callable result can't be null");
    }

    private C17793a() {
        throw new IllegalStateException("No instances!");
    }
}
