package com.alipay.security.mobile.module.http;

import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.security.mobile.module.http.c */
/* loaded from: classes.dex */
class RunnableC1102c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f770a;

    /* renamed from: b */
    final /* synthetic */ C1101b f771b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1102c(C1101b bVar, DataReportRequest dataReportRequest) {
        this.f771b = bVar;
        this.f770a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f771b.f769c;
            DataReportResult unused = C1101b.f766e = dataReportService.reportData(this.f770a);
        } catch (Throwable th) {
            DataReportResult unused2 = C1101b.f766e = new DataReportResult();
            dataReportResult = C1101b.f766e;
            dataReportResult.success = false;
            dataReportResult2 = C1101b.f766e;
            dataReportResult2.resultCode = "static data rpc upload error, " + C1081a.m1889a(th);
            new StringBuilder("rpc failed:").append(C1081a.m1889a(th));
        }
    }
}
