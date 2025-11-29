package f.a.a.e;

import com.alibaba.wireless.security.open.middletier.fc.FCAction;
import com.taobao.tao.remotebusiness.b;
import com.taobao.tao.remotebusiness.c;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import f.b.c.d;
import f.b.c.e;
import f.c.j.a;
import f.c.j.g;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* compiled from: FCDuplexFilter.java */
/* loaded from: classes.dex */
final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ long f11422a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ FCAction.FCMainAction f11423b;

    /* renamed from: c  reason: collision with root package name */
    private /* synthetic */ long f11424c;

    /* renamed from: d  reason: collision with root package name */
    private /* synthetic */ HashMap f11425d;

    /* renamed from: e  reason: collision with root package name */
    private /* synthetic */ d f11426e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar, long j2, FCAction.FCMainAction fCMainAction, long j3, HashMap hashMap) {
        this.f11426e = dVar;
        this.f11422a = j2;
        this.f11423b = fCMainAction;
        this.f11424c = j3;
        this.f11425d = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b.c.e.b("mtopsdk.FCDuplexFilter", " [IFCActionCallback] onAction: " + ("--->###sessionId = " + this.f11422a + ", MainAction = " + this.f11423b + ", subAction = " + this.f11424c + ", extraInfo = " + this.f11425d.toString() + "### ") + this.f11426e.f11418a.h);
        g gVar = this.f11426e.f11418a.g;
        gVar.s0 = gVar.b();
        this.f11426e.f11418a.g.l0 = this.f11423b.ordinal();
        g gVar2 = this.f11426e.f11418a.g;
        long j2 = this.f11424c;
        gVar2.m0 = j2;
        FCAction.FCMainAction fCMainAction = this.f11423b;
        if (fCMainAction == FCAction.FCMainAction.RETRY) {
            gVar2.n0 = 1;
            String str = (String) this.f11425d.get("x-bx-resend");
            if (d.c(str)) {
                HashMap hashMap = new HashMap();
                try {
                    hashMap.put("x-bx-resend", URLEncoder.encode(str, "utf-8"));
                    this.f11426e.f11419b.headers(hashMap);
                } catch (UnsupportedEncodingException unused) {
                    f.b.c.e.b("mtopsdk.FCDuplexFilter", "[IFCActionCallback]urlEncode x-bx-resend=" + str + "error");
                }
            }
            if ((this.f11424c & FCAction.FCSubAction.LOGIN.getValue()) > 0) {
                b a2 = c.a("ANTI");
                d dVar = this.f11426e;
                a2.c(dVar.f11420c, "", dVar.f11419b);
                String str2 = this.f11426e.f11419b.mtopProp.J;
                b a3 = c.a("SESSION");
                d dVar2 = this.f11426e;
                a3.a(dVar2.f11420c, str2, dVar2.f11419b);
                d dVar3 = this.f11426e;
                RemoteLogin.login(dVar3.f11420c, str2, true, dVar3.f11419b);
                return;
            }
            if ((this.f11424c & FCAction.FCSubAction.WUA.getValue()) > 0) {
                this.f11426e.f11418a.d.w = true;
            }
            b a4 = c.a("ANTI");
            d dVar4 = this.f11426e;
            a4.b(dVar4.f11420c, "", dVar4.f11419b);
        } else if (fCMainAction != FCAction.FCMainAction.FAIL) {
            b a5 = c.a("ANTI");
            d dVar5 = this.f11426e;
            a5.c(dVar5.f11420c, "", dVar5.f11419b);
            if (f.b.c.e.a(e.a.WarnEnable)) {
                f.b.c.e.d("mtopsdk.FCDuplexFilter", this.f11426e.f11418a.h, "[IFCActionCallback][SUCCESS/CANCEL/TIMEOUT] execute FCDuplexFilter apiKey=" + this.f11426e.f11418a.b.c());
            }
            this.f11426e.f11418a.c.b(a.ERRCODE_API_41X_ANTI_ATTACK);
            this.f11426e.f11418a.c.c(a.ERRMSG_API_41X_ANTI_ATTACK);
            f.a.c.a.a(this.f11426e.f11418a);
        } else if ((j2 & FCAction.FCSubAction.LOGIN.getValue()) > 0) {
            d dVar6 = this.f11426e;
            f.c.g.b bVar = dVar6.f11419b;
            RemoteLogin.login(dVar6.f11420c, bVar.mtopProp.J, true, bVar);
            b a6 = c.a("ANTI");
            d dVar7 = this.f11426e;
            a6.c(dVar7.f11420c, "", dVar7.f11419b);
            this.f11426e.f11421d.b(a.ERRCODE_API_41X_ANTI_ATTACK);
            this.f11426e.f11421d.c(a.ERRMSG_API_41X_ANTI_ATTACK);
            if (f.b.c.e.a(e.a.WarnEnable)) {
                f.b.c.e.d("mtopsdk.FCDuplexFilter", this.f11426e.f11418a.h, "[IFCActionCallback] execute FCDuplexFilter apiKey=" + this.f11426e.f11418a.b.c());
            }
            f.a.c.a.a(this.f11426e.f11418a);
        } else if ((this.f11424c & FCAction.FCSubAction.FL.getValue()) > 0) {
            b a7 = c.a("ANTI");
            d dVar8 = this.f11426e;
            a7.c(dVar8.f11420c, "", dVar8.f11419b);
            String c2 = this.f11426e.f11418a.b.c();
            long longValue = ((Long) this.f11425d.get("bx-sleep")).longValue();
            f.c.b.b.a(c2, f.c.f.d.a(), longValue);
            d dVar9 = this.f11426e;
            dVar9.f11418a.g.o0 = longValue;
            f.a.c.a.a(dVar9.f11421d);
            if (d.a(this.f11426e.f11421d.l())) {
                this.f11426e.f11418a.c.b(a.ERRCODE_API_FLOW_LIMIT_LOCKED);
                this.f11426e.f11418a.c.c(a.ERRMSG_API_FLOW_LIMIT_LOCKED);
            }
            if (f.b.c.e.a(e.a.WarnEnable)) {
                f.b.c.e.d("mtopsdk.FCDuplexFilter", this.f11426e.f11418a.h, "[IFCActionCallback] doAfter execute FlowLimitDuplexFilter apiKey=" + c2 + " ,retCode=" + this.f11426e.f11421d.l());
            }
            f.a.c.a.a(this.f11426e.f11418a);
        } else {
            b a8 = c.a("ANTI");
            d dVar10 = this.f11426e;
            a8.c(dVar10.f11420c, "", dVar10.f11419b);
            this.f11426e.f11418a.c.b(a.ERRCODE_API_41X_ANTI_ATTACK);
            this.f11426e.f11418a.c.c(a.ERRMSG_API_41X_ANTI_ATTACK);
            if (f.b.c.e.a(e.a.WarnEnable)) {
                f.b.c.e.d("mtopsdk.FCDuplexFilter", this.f11426e.f11418a.h, "[IFCActionCallback][FAIL] execute FCDuplexFilter apiKey=" + this.f11426e.f11418a.b.c());
            }
            f.a.c.a.a(this.f11426e.f11418a);
        }
    }
}
