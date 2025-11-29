package com.alipay.security.mobile.module.http;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC0949w;
import com.alipay.android.phone.mrpc.core.C0921aa;
import com.alipay.android.phone.mrpc.core.C0933h;
import com.alipay.security.mobile.module.http.constant.C1103a;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* renamed from: com.alipay.security.mobile.module.http.b */
/* loaded from: classes.dex */
public class C1101b implements AbstractC1100a {

    /* renamed from: d */
    private static C1101b f765d;

    /* renamed from: e */
    private static DataReportResult f766e;

    /* renamed from: a */
    private AbstractC0949w f767a;

    /* renamed from: b */
    private BugTrackMessageService f768b;

    /* renamed from: c */
    private DataReportService f769c;

    private C1101b(Context context, String str) {
        this.f767a = null;
        this.f768b = null;
        this.f769c = null;
        C0921aa aaVar = new C0921aa();
        aaVar.m2614a(str);
        this.f767a = new C0933h(context);
        this.f768b = (BugTrackMessageService) this.f767a.mo2543a(BugTrackMessageService.class, aaVar);
        this.f769c = (DataReportService) this.f767a.mo2543a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C1101b m1916a(Context context, String str) {
        C1101b bVar;
        synchronized (C1101b.class) {
            if (f765d == null) {
                f765d = new C1101b(context, str);
            }
            bVar = f765d;
        }
        return bVar;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC1100a
    /* renamed from: a */
    public DataReportResult mo1914a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f769c != null) {
            f766e = null;
            new Thread(new RunnableC1102c(this, dataReportRequest)).start();
            for (int i = C1103a.f772a; f766e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f766e;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC1100a
    /* renamed from: a */
    public boolean mo1912a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C1081a.m2018a(str) || (bugTrackMessageService = this.f768b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C1081a.m2009f(str));
        } catch (Throwable unused) {
        }
        if (!C1081a.m2018a(str2)) {
            return ((Boolean) new JSONObject(str2).get("success")).booleanValue();
        }
        return false;
    }
}
