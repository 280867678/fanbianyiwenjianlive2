package f.a.a.e;

import a.b.a.g0;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.auth.AuthParam;
import com.taobao.tao.remotebusiness.auth.RemoteAuth;
import com.taobao.tao.remotebusiness.b.e;
import com.taobao.tao.remotebusiness.c;
import f.a.a.b;
import f.a.a.d;
import f.b.c.e;
import f.c.d.h;
import f.c.d.i;

/* compiled from: CheckAuthDuplexFilter.java */
/* loaded from: classes.dex */
public final class a implements b, d {
    @Override // f.a.a.f
    @g0
    public final String a() {
        return "mtopsdk.CheckAuthDuplexFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        MtopBusiness mtopBusiness = eVar.k;
        if (!(mtopBusiness instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness2 = mtopBusiness;
        f.c.g.a aVar = eVar.a;
        i iVar = eVar.c;
        String l = iVar.l();
        try {
            if (mtopBusiness2.isNeedAuth() && mtopBusiness2.getRetryTime() < 3 && f.c.f.e.authErrorCodeSet.contains(l)) {
                if (f.b.c.e.a(e.a.InfoEnable)) {
                    f.b.c.e.c("mtopsdk.CheckAuthDuplexFilter", eVar.h, " execute CheckAuthAfterFilter.");
                }
                AuthParam authParam = new AuthParam(mtopBusiness2.mtopProp.y, mtopBusiness2.authParam, mtopBusiness2.showAuthUI);
                authParam.apiInfo = mtopBusiness2.request.c();
                if (mtopBusiness2.mtopProp.A) {
                    authParam.failInfo = l;
                } else {
                    authParam.failInfo = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-act-hint");
                }
                c.a("AUTH").a(aVar, authParam.openAppKey, mtopBusiness2);
                RemoteAuth.authorize(aVar, authParam);
                return "STOP";
            }
        } catch (Exception e2) {
            f.b.c.e.a("mtopsdk.CheckAuthDuplexFilter", eVar.h, " execute CheckAuthAfterFilter error.", e2);
        }
        return "CONTINUE";
    }

    @Override // f.a.a.d
    public final String b(com.taobao.tao.remotebusiness.b.e eVar) {
        MtopBusiness mtopBusiness = eVar.k;
        if (!(mtopBusiness instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness2 = mtopBusiness;
        h hVar = eVar.b;
        f.c.g.a aVar = eVar.a;
        boolean g2 = hVar.g();
        boolean isNeedAuth = mtopBusiness2.isNeedAuth();
        if (g2 && isNeedAuth) {
            try {
                if (mtopBusiness2.getRetryTime() < 3) {
                    AuthParam authParam = new AuthParam(mtopBusiness2.mtopProp.y, mtopBusiness2.authParam, mtopBusiness2.showAuthUI);
                    if (!RemoteAuth.isAuthInfoValid(aVar, authParam)) {
                        if (f.b.c.e.a(e.a.InfoEnable)) {
                            f.b.c.e.c("mtopsdk.CheckAuthDuplexFilter", eVar.h, " execute CheckAuthBeforeFilter.isAuthInfoValid = false");
                        }
                        c.a("AUTH").a(aVar, authParam.openAppKey, mtopBusiness2);
                        RemoteAuth.authorize(aVar, authParam);
                        return "STOP";
                    }
                    String a2 = f.b.c.d.a(aVar.d(), authParam.openAppKey);
                    if (f.b.c.d.a(mtopsdk.xstate.b.a(a2, "accessToken"))) {
                        String authToken = RemoteAuth.getAuthToken(aVar, authParam);
                        if (f.b.c.d.c(authToken)) {
                            mtopsdk.xstate.b.a(a2, "accessToken", authToken);
                        } else {
                            if (f.b.c.e.a(e.a.InfoEnable)) {
                                f.b.c.e.c("mtopsdk.CheckAuthDuplexFilter", eVar.h, " execute CheckAuthBeforeFilter.isAuthInfoValid = true,getAuthToken is null.");
                            }
                            c.a("AUTH").a(aVar, authParam.openAppKey, mtopBusiness2);
                            RemoteAuth.authorize(aVar, authParam);
                            return "STOP";
                        }
                    }
                }
            } catch (Exception e2) {
                f.b.c.e.a("mtopsdk.CheckAuthDuplexFilter", eVar.h, " execute CheckAuthBeforeFilter error.", e2);
            }
        }
        return "CONTINUE";
    }
}
