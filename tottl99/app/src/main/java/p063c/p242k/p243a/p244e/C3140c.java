package p063c.p242k.p243a.p244e;

import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.bean.Auth;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.umeng.analytics.pro.C6448am;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p093l.C1448l;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2772g;
import p063c.p118i.p187c.EnumC2757d;
import p448h.AbstractC7530x;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p472k.C7723u;
import p472k.p473a0.p474a.C7623a;
import p472k.p476z.p477a.C7744h;

/* renamed from: c.k.a.e.c */
/* loaded from: classes.dex */
public class C3140c {

    /* renamed from: a */
    public static String f13169a = "1.0.0";

    /* renamed from: b */
    private static final C7265a0.C7266a f13170b;

    /* renamed from: c */
    private static AbstractC3142e f13171c;

    static {
        C7265a0.C7266a mo25126b = new C7265a0.C7266a().mo25125a(C3138a.f13167a).mo25131g(OkHttpListener.get()).mo25123N(false).mo25126b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f13170b = mo25126b.mo25130f(15L, timeUnit).mo25122M(15L, timeUnit).mo25121L(Proxy.NO_PROXY).mo25124O(30L, timeUnit);
    }

    /* renamed from: a */
    private static C2765f m14821a() {
        return new C2772g().mo9895c().mo9896d(EnumC2757d.IDENTITY).mo9894b();
    }

    /* renamed from: b */
    public static C7265a0 m14822b() {
        return f13170b.mo25127c();
    }

    /* renamed from: c */
    public static AbstractC3142e m14823c() {
        if (f13171c == null) {
            f13171c = (AbstractC3142e) new C7723u.C7725b().mo26363c(m14824d()).mo26362b(C7623a.m32406f(m14821a())).mo26361a(C7744h.m32648d()).mo26367g(m14822b()).mo26365e().mo26352b(AbstractC3142e.class);
        }
        return f13171c;
    }

    /* renamed from: d */
    private static String m14824d() {
        return C1460w.m7428c(C1425a.f6836g, C3139b.f13168a).toString();
    }

    /* renamed from: e */
    public static /* synthetic */ C7293e0 m14825e(AbstractC7530x.AbstractC7531a abstractC7531a) {
        Auth mo12199b = ApplicationC3307b.f13548a.mo12199b();
        String str = "";
        String user_id = mo12199b == null ? str : mo12199b.getUser_id();
        if (mo12199b != null) {
            str = mo12199b.getToken();
        }
        C7281c0 mo25528S = abstractC7531a.mo25528S();
        return abstractC7531a.mo25529a(mo25528S.mo25191i().mo25197c("userid", user_id).mo25197c("token", str).mo25197c(C6448am.f24006ai, "A").mo25197c("app_version", f13169a).mo25197c("deviceid", C1448l.m7389a()).mo25197c("channelid", ApplicationC3307b.f13548a.f13553f).mo25199e(mo25528S.mo25190h(), mo25528S.mo25183a()).mo25195a());
    }
}
