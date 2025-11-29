package com.alipay.p066b.p067a.p068a.p074e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC2660w;
import com.alipay.android.phone.mrpc.core.C2632aa;
import com.alipay.android.phone.mrpc.core.C2644h;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p074e.p075a.C2708a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.umeng.socialize.net.dplus.C16398a;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.e.b */
/* loaded from: classes2.dex */
public class C2709b implements AbstractC2707a {

    /* renamed from: d */
    private static C2709b f5301d;

    /* renamed from: e */
    private static DataReportResult f5302e;

    /* renamed from: a */
    private AbstractC2660w f5303a;

    /* renamed from: b */
    private BugTrackMessageService f5304b;

    /* renamed from: c */
    private DataReportService f5305c;

    private C2709b(Context context, String str) {
        this.f5303a = null;
        this.f5304b = null;
        this.f5305c = null;
        C2632aa aaVar = new C2632aa();
        aaVar.m67181a(str);
        this.f5303a = new C2644h(context);
        this.f5304b = (BugTrackMessageService) this.f5303a.mo67110a(BugTrackMessageService.class, aaVar);
        this.f5305c = (DataReportService) this.f5303a.mo67110a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C2709b m66902a(Context context, String str) {
        C2709b bVar;
        synchronized (C2709b.class) {
            if (f5301d == null) {
                f5301d = new C2709b(context, str);
            }
            bVar = f5301d;
        }
        return bVar;
    }

    @Override // com.alipay.p066b.p067a.p068a.p074e.AbstractC2707a
    /* renamed from: a */
    public DataReportResult mo66900a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f5305c != null) {
            f5302e = null;
            new Thread(new RunnableC2714c(this, dataReportRequest)).start();
            for (int i = C2708a.f5299a; f5302e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f5302e;
    }

    @Override // com.alipay.p066b.p067a.p068a.p074e.AbstractC2707a
    /* renamed from: a */
    public boolean mo66898a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C2688a.m67004a(str) || (bugTrackMessageService = this.f5304b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C2688a.m66995f(str));
        } catch (Throwable unused) {
        }
        if (!C2688a.m67004a(str2)) {
            return ((Boolean) new JSONObject(str2).get(C16398a.f51290X)).booleanValue();
        }
        return false;
    }
}
