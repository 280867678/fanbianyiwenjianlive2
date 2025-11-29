package p063c.p242k.p243a.p244e;

import com.basics.frame.base.ApplicationC3325b;
import com.basics.frame.bean.Auth;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.umeng.analytics.pro.C6475am;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p093l.C1466l;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2790g;
import p063c.p118i.p187c.EnumC2775d;
import p446h.AbstractC7557x;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p469k.C7750u;
import p469k.p470a0.p471a.C7650a;
import p469k.p473z.p474a.C7771h;

/* renamed from: c.k.a.e.c */
/* loaded from: classes.dex */
public class C3158c {

    /* renamed from: a */
    public static String f13175a = "1.0.0";

    /* renamed from: b */
    private static final C7292a0.C7293a f13176b;

    /* renamed from: c */
    private static AbstractC3160e f13177c;

    static {
        C7292a0.C7293a m1729b = new C7292a0.C7293a().m1730a(C3156a.f13173a).m1724g(OkHttpListener.get()).m1732N(true).m1729b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f13176b = m1729b.m1725f(15L, timeUnit).m1733M(15L, timeUnit).m1734L(Proxy.NO_PROXY).m1731O(30L, timeUnit);
    }

    /* renamed from: a */
    private static C2783f m14949a() {
        return new C2790g().m16015c().m16014d(EnumC2775d.IDENTITY).m16016b();
    }

    /* renamed from: b */
    public static C7292a0 m14948b() {
        return f13176b.m1728c();
    }

    /* renamed from: c */
    public static AbstractC3160e m14947c() {
        if (f13177c == null) {
            f13177c = (AbstractC3160e) new C7750u.C7752b().m252c(m14946d()).m253b(C7650a.m372f(m14949a())).m254a(C7771h.m209d()).m248g(m14948b()).m250e().m263b(AbstractC3160e.class);
        }
        return f13177c;
    }

    /* renamed from: d */
    private static String m14946d() {
        return C1478w.m20617c(C1443a.f6842g, C3157b.f13174a).toString();
    }

    /* renamed from: e */
    public static /* synthetic */ C7320e0 m14945e(AbstractC7557x.AbstractC7558a abstractC7558a) {
        Auth m14607b = ApplicationC3325b.f13554a.m14607b();
        String str = "";
        String user_id = m14607b == null ? str : m14607b.getUser_id();
        if (m14607b != null) {
            str = m14607b.getToken();
        }
        C7308c0 mo714S = abstractC7558a.mo714S();
        return abstractC7558a.mo713a(mo714S.m1665i().m1660c("userid", user_id).m1660c("token", str).m1660c(C6475am.f26167ai, "A").m1660c("app_version", f13175a).m1660c("deviceid", C1466l.m20651a()).m1660c("channelid", ApplicationC3325b.f13554a.f13559f).m1658e(mo714S.m1666h(), mo714S.m1673a()).m1662a());
    }
}
