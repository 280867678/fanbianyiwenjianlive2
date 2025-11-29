package f.a.a.e;

import a.b.a.g0;
import android.os.Bundle;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.b.e;
import com.taobao.tao.remotebusiness.c;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import f.a.a.d;
import f.b.c.e;
import f.c.d.h;
import f.c.d.i;
import f.c.g.a;

/* compiled from: CheckSessionDuplexFilter.java */
/* loaded from: classes.dex */
public final class b implements f.a.a.b, d {
    @Override // f.a.a.f
    @g0
    public final String a() {
        return "mtopsdk.CheckSessionDuplexFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        MtopBusiness mtopBusiness = eVar.k;
        if (!(mtopBusiness instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness2 = mtopBusiness;
        h hVar = eVar.b;
        a aVar = eVar.a;
        i iVar = eVar.c;
        if (aVar.e().B) {
            String a2 = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-session-ret");
            if (f.b.c.d.c(a2)) {
                Bundle bundle = new Bundle();
                bundle.putString("x-session-ret", a2);
                bundle.putString("Date", com.taobao.tao.remotebusiness.b.a(iVar.f(), "Date"));
                RemoteLogin.setSessionInvalid(aVar, bundle);
            }
        }
        if (!iVar.z() || !hVar.g() || mtopBusiness2.getRetryTime() != 0) {
            return "CONTINUE";
        }
        if (f.b.c.e.a(e.a.ErrorEnable)) {
            f.b.c.e.b("mtopsdk.CheckSessionDuplexFilter", eVar.h, "execute CheckSessionAfterFilter.");
        }
        String str = mtopBusiness2.mtopProp.J;
        c.a("SESSION").a(aVar, str, mtopBusiness2);
        RemoteLogin.login(aVar, str, mtopBusiness2.isShowLoginUI(), iVar);
        return "STOP";
    }

    @Override // f.a.a.d
    public final String b(com.taobao.tao.remotebusiness.b.e eVar) {
        String str;
        MtopBusiness mtopBusiness = eVar.k;
        if (!(mtopBusiness instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness2 = mtopBusiness;
        h hVar = eVar.b;
        a aVar = eVar.a;
        boolean g2 = hVar.g();
        try {
            str = mtopBusiness2.mtopProp.J;
        } catch (Exception e2) {
            f.b.c.e.a("mtopsdk.CheckSessionDuplexFilter", eVar.h, " execute CheckSessionBeforeFilter error.", e2);
        }
        if (!g2 || RemoteLogin.isSessionValid(aVar, str)) {
            if (g2 && f.b.c.d.a(aVar.a(str))) {
                LoginContext loginContext = RemoteLogin.getLoginContext(aVar, str);
                if (loginContext == null || f.b.c.d.a(loginContext.sid)) {
                    if (f.b.c.e.a(e.a.ErrorEnable)) {
                        f.b.c.e.b("mtopsdk.CheckSessionDuplexFilter", eVar.h, "execute CheckSessionBeforeFilter.isSessionInvalid = true,getLoginContext = null");
                    }
                    c.a("SESSION").a(aVar, str, mtopBusiness2);
                    RemoteLogin.login(aVar, str, mtopBusiness2.isShowLoginUI(), hVar);
                    return "STOP";
                }
                if (f.b.c.e.a(e.a.ErrorEnable)) {
                    f.b.c.e.b("mtopsdk.CheckSessionDuplexFilter", eVar.h, "session in loginContext is valid but mtopInstance's sid is null");
                }
                aVar.a(str, loginContext.sid, loginContext.userId);
            }
            return "CONTINUE";
        }
        if (f.b.c.e.a(e.a.ErrorEnable)) {
            f.b.c.e.b("mtopsdk.CheckSessionDuplexFilter", eVar.h, "execute CheckSessionBeforeFilter.isSessionInvalid = false");
        }
        c.a("SESSION").a(aVar, str, mtopBusiness2);
        RemoteLogin.login(aVar, str, mtopBusiness2.isShowLoginUI(), hVar);
        return "STOP";
    }
}
