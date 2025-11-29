package p063c.p244l.p245a.p246e;

import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.Auth;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.umeng.analytics.pro.C6817am;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p093l.C1482m;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2814g;
import p063c.p120j.p189c.EnumC2799d;
import p451h.AbstractC7921x;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p475k.C8116u;
import p475k.p476a0.p477a.C8016a;
import p475k.p479z.p480a.C8137h;

/* renamed from: c.l.a.e.c */
/* loaded from: classes.dex */
public class C3182c {

    /* renamed from: a */
    public static String f13224a = "1.0.1";

    /* renamed from: b */
    private static final C7635a0.C7636a f13225b;

    /* renamed from: c */
    private static AbstractC3184e f13226c;

    static {
        C7635a0.C7636a m1843b = new C7635a0.C7636a().m1844a(C3180a.f13221a).m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f13225b = m1843b.m1839f(30L, timeUnit).m1847O(30L, timeUnit).m1848N(Proxy.NO_PROXY).m1845Q(60L, timeUnit);
    }

    /* renamed from: a */
    private static C2807f m15950a() {
        return new C2814g().m17022c().m17021d(EnumC2799d.IDENTITY).m17023b();
    }

    /* renamed from: b */
    public static C7635a0 m15949b() {
        return f13225b.m1842c();
    }

    /* renamed from: c */
    public static AbstractC3184e m15948c() {
        C8116u.C8118b m286a = new C8116u.C8118b().m284c(m15946e()).m285b(C8016a.m404f(m15950a())).m286a(C8137h.m241d());
        C7635a0.C7636a c7636a = new C7635a0.C7636a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return (AbstractC3184e) m286a.m280g(c7636a.m1839f(60L, timeUnit).m1847O(60L, timeUnit).m1845Q(60L, timeUnit).m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor()).m1842c()).m282e().m295b(AbstractC3184e.class);
    }

    /* renamed from: d */
    public static AbstractC3184e m15947d() {
        if (f13226c == null) {
            f13226c = (AbstractC3184e) new C8116u.C8118b().m284c(m15945f()).m285b(C8016a.m404f(m15950a())).m286a(C8137h.m241d()).m280g(m15949b()).m282e().m295b(AbstractC3184e.class);
        }
        return f13226c;
    }

    /* renamed from: e */
    public static String m15946e() {
        return C1495y.m21629c(C1452a.f6836h, C3181b.f13223b).toString();
    }

    /* renamed from: f */
    private static String m15945f() {
        return C1495y.m21629c(C1452a.f6835g, C3181b.f13222a).toString();
    }

    /* renamed from: g */
    public static /* synthetic */ C7663e0 m15944g(AbstractC7921x.AbstractC7922a abstractC7922a) {
        Auth m15544b = ApplicationC3387b.f13696a.m15544b();
        String str = "";
        String user_id = m15544b == null ? str : m15544b.getUser_id();
        if (m15544b != null) {
            str = m15544b.getToken();
        }
        C7651c0 mo762S = abstractC7922a.mo762S();
        return abstractC7922a.mo761a(mo762S.m1779i().m1774c("userid", user_id).m1774c("token", str).m1774c(C6817am.f26925ai, "A").m1774c("app_version", f13224a).m1774c("deviceid", C1482m.m21668a()).m1774c("channelid", ApplicationC3387b.f13696a.f13701f).m1772e(mo762S.m1780h(), mo762S.m1787a()).m1776a());
    }
}
