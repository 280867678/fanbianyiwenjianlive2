package com.alipay.security.mobile.module.http;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC0903w;
import com.alipay.android.phone.mrpc.core.C0875aa;
import com.alipay.android.phone.mrpc.core.C0887h;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* renamed from: com.alipay.security.mobile.module.http.b */
public class C1047b implements AbstractC1046a {

    /* renamed from: d */
    private static C1047b f1150d;

    /* renamed from: e */
    private static DataReportResult f1151e;

    /* renamed from: a */
    private AbstractC0903w f1152a = null;

    /* renamed from: b */
    private BugTrackMessageService f1153b = null;

    /* renamed from: c */
    private DataReportService f1154c = null;

    private C1047b(Context context, String str) {
        C0875aa aaVar = new C0875aa();
        aaVar.mo12524a(str);
        this.f1152a = new C0887h(context);
        this.f1153b = (BugTrackMessageService) this.f1152a.mo12552a(BugTrackMessageService.class, aaVar);
        this.f1154c = (DataReportService) this.f1152a.mo12552a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C1047b m1567a(Context context, String str) {
        C1047b bVar;
        synchronized (C1047b.class) {
            if (f1150d == null) {
                f1150d = new C1047b(context, str);
            }
            bVar = f1150d;
        }
        return bVar;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC1046a
    /* renamed from: a */
    public DataReportResult mo12804a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f1154c != null) {
            f1151e = null;
            new Thread(new RunnableC1048c(this, dataReportRequest)).start();
            int i = 300000;
            while (f1151e == null && i >= 0) {
                Thread.sleep(50);
                i -= 50;
            }
        }
        return f1151e;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC1046a
    /* renamed from: a */
    public boolean mo12805a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C1027a.m1466a(str) || (bugTrackMessageService = this.f1153b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C1027a.m1473f(str));
        } catch (Throwable unused) {
        }
        if (!C1027a.m1466a(str2)) {
            return ((Boolean) new JSONObject(str2).get("success")).booleanValue();
        }
        return false;
    }
}
