package com.one.cucumber.p290i;

import android.text.TextUtils;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.gson.Gson;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.NetReportEntity;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10723w;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.net.SocketTimeoutException;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.i.a */
/* loaded from: classes4.dex */
public class C8985a {

    /* renamed from: a */
    private static final String f29648a = "NetTrack";

    /* renamed from: b */
    private static final long f29649b = 21600000;

    /* renamed from: c */
    private static C8949d<String> m41176c(NetReportEntity netReportEntity) {
        return C8940b.m41303c(C8915i.f29313dW).m41250a(C16737c.f52576F, netReportEntity.getBrand()).m41250a("model", netReportEntity.getModel()).m41250a("signal", Integer.valueOf(netReportEntity.getSignal())).m41250a("operator", netReportEntity.getOperator()).m41250a(TopicDb.COLUMN_NAME_USERID, Long.valueOf(netReportEntity.getUserId())).m41250a("fullVersion", netReportEntity.getFulVersion());
    }

    /* renamed from: e */
    private static C8949d<String> m41170e() {
        long j;
        String str = "";
        try {
            j = C10633an.m36595a().m36558l().getUserId();
        } catch (Exception unused) {
            j = -1;
        }
        try {
            str = "v" + C10680c.m36265t() + AbstractC17582d.f55805a + Integer.parseInt(C8915i.f29237c.replace("dd", str));
            if (C10633an.m36595a().m36551s() != -1) {
                str = str + AbstractC17582d.f55805a + C10633an.m36595a().m36551s();
            }
        } catch (Exception unused2) {
        }
        return C8940b.m41303c(C8915i.f29313dW).m41250a(C16737c.f52576F, C10680c.m36285j()).m41250a("model", C10680c.m36287i()).m41250a("signal", Integer.valueOf(NetUtils.getNetworkState(BaseApplication.application()))).m41250a("operator", NetUtils.getOperatorName(BaseApplication.application())).m41249a(TopicDb.COLUMN_NAME_USERID, Long.valueOf(j), j != -1).m41250a("fullVersion", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m41164g(String str) {
        m41170e().m41250a("okTimeout", str).m41244d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m41165f(String str, String str2) {
        m41170e().m41250a("okError", str).m41250a(C10723w.f36403b, str2).m41244d();
    }

    /* renamed from: a */
    public static void m41183a(String str) {
        if (m41163h(C8911g.f29038aU)) {
            C1002b.m70391a(f29648a).mo70352c("reportPic: 图片超时上报：%s", str);
            m41170e().m41250a("picTimeout", str).m41244d();
            m41162i(C8911g.f29038aU);
        }
    }

    /* renamed from: a */
    public static void m41182a(String str, String str2) {
        if (m41163h(C8911g.f29038aU)) {
            C1002b.m70391a(f29648a).mo70352c("reportPic: 图片异常上报：%s，异常信息：%s", str, str2);
            m41170e().m41250a("picError", str).m41250a(C10723w.f36403b, str2).m41244d();
            m41162i(C8911g.f29038aU);
        }
    }

    /* renamed from: b */
    public static void m41179b(String str) {
        if (m41163h(C8911g.f29039aV)) {
            C1002b.m70391a(f29648a).mo70352c("videoTimeoutException: 视频卡顿超时上报：%s", str);
            m41162i(C8911g.f29039aV);
            m41170e().m41250a("videoTimeout", str).m41244d();
        }
    }

    /* renamed from: b */
    public static void m41178b(String str, String str2) {
        if (m41163h(C8911g.f29039aV)) {
            C1002b.m70391a(f29648a).mo70352c("videoErrorException: 视频播放异常上报：%s，错误信息：%s", str, str2);
            m41162i(C8911g.f29039aV);
            m41170e().m41250a("videoError", str).m41250a(C10723w.f36403b, str2).m41244d();
        }
    }

    /* renamed from: a */
    public static void m41184a(NetReportEntity netReportEntity) {
        m41176c(netReportEntity).m41250a("domainTimeout", netReportEntity.getDomainTimeout()).m41250a("domainError", netReportEntity.getDomainError()).m41250a("logTimeout", netReportEntity.getLogTimeout()).m41250a("logError", netReportEntity.getLogError()).m41250a(C10723w.f36403b, netReportEntity.getLog()).m41244d();
    }

    /* renamed from: c */
    public static void m41175c(String str) {
        NetReportEntity f = m41167f();
        f.addDomainTimeout(str);
        m41180b(f);
    }

    /* renamed from: c */
    public static void m41174c(String str, String str2) {
        NetReportEntity f = m41167f();
        f.addDomainError(str, str2);
        m41180b(f);
    }

    /* renamed from: d */
    public static void m41172d(String str) {
        NetReportEntity f = m41167f();
        f.addLogTimeout(str);
        m41180b(f);
    }

    /* renamed from: d */
    public static void m41171d(String str, String str2) {
        NetReportEntity f = m41167f();
        f.addLogError(str, str2);
        m41180b(f);
    }

    /* renamed from: f */
    private static NetReportEntity m41167f() {
        NetReportEntity a = m41185a();
        return a == null ? new NetReportEntity() : a;
    }

    /* renamed from: b */
    public static void m41180b(NetReportEntity netReportEntity) {
        C10633an.m36595a().m36582a(C8911g.f29036aS, new Gson().toJson(netReportEntity));
    }

    /* renamed from: a */
    public static NetReportEntity m41185a() {
        String f = C10633an.m36595a().m36566f(C8911g.f29036aS);
        if (TextUtils.isEmpty(f)) {
            return null;
        }
        try {
            return (NetReportEntity) new Gson().fromJson(f, (Class<Object>) NetReportEntity.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m41181b() {
        C10633an.m36595a().m36582a(C8911g.f29036aS, "");
    }

    /* renamed from: c */
    public static void m41177c() {
        NetReportEntity a = m41185a();
        if (a != null) {
            m41184a(a);
            m41181b();
        }
    }

    /* renamed from: d */
    public static void m41173d() {
        if (m41163h(C8911g.f29037aT)) {
            final String a = C8915i.m41417a(1001);
            C8940b.m41305b(C8915i.f29314dX).m41252a(a).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.i.a.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    String str = a + C8915i.f29314dX;
                    if (th instanceof SocketTimeoutException) {
                        C8985a.m41164g(str);
                    } else {
                        C8985a.m41165f(str, th.getMessage());
                    }
                    C8985a.m41162i(C8911g.f29037aT);
                }
            });
        }
    }

    /* renamed from: h */
    private static boolean m41163h(String str) {
        long c = C10633an.m36595a().m36572c(str);
        return c == 0 || System.currentTimeMillis() > c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m41162i(String str) {
        C10633an.m36595a().m36583a(str, System.currentTimeMillis() + f29649b);
    }
}
