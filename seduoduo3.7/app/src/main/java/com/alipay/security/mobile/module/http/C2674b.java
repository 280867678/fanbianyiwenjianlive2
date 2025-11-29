package com.alipay.security.mobile.module.http;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC2526w;
import com.alipay.android.phone.mrpc.core.C2498aa;
import com.alipay.android.phone.mrpc.core.C2510h;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* renamed from: com.alipay.security.mobile.module.http.b */
/* loaded from: classes.dex */
public class C2674b implements AbstractC2673a {

    /* renamed from: a */
    public static C2674b f9052a;

    /* renamed from: b */
    public static DataReportResult f9053b;

    /* renamed from: c */
    public AbstractC2526w f9054c;

    /* renamed from: d */
    public BugTrackMessageService f9055d;

    /* renamed from: e */
    public DataReportService f9056e;

    public C2674b(Context context, String str) {
        this.f9054c = null;
        this.f9055d = null;
        this.f9056e = null;
        C2498aa aaVar = new C2498aa();
        aaVar.m35898a(str);
        this.f9054c = new C2510h(context);
        this.f9055d = (BugTrackMessageService) this.f9054c.mo35827a(BugTrackMessageService.class, aaVar);
        this.f9056e = (DataReportService) this.f9054c.mo35827a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C2674b m35219a(Context context, String str) {
        C2674b bVar;
        synchronized (C2674b.class) {
            if (f9052a == null) {
                f9052a = new C2674b(context, str);
            }
            bVar = f9052a;
        }
        return bVar;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC2673a
    /* renamed from: a */
    public DataReportResult mo35217a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f9056e != null) {
            f9053b = null;
            new Thread(new RunnableC2675c(this, dataReportRequest)).start();
            for (int i = 300000; f9053b == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f9053b;
    }

    @Override // com.alipay.security.mobile.module.http.AbstractC2673a
    /* renamed from: a */
    public boolean mo35215a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C2654a.m35321a(str) || (bugTrackMessageService = this.f9055d) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C2654a.m35312f(str));
        } catch (Throwable unused) {
        }
        if (!C2654a.m35321a(str2)) {
            return ((Boolean) new JSONObject(str2).get("success")).booleanValue();
        }
        return false;
    }
}
