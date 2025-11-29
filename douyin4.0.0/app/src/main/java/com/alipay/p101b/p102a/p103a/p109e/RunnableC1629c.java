package com.alipay.p101b.p102a.p103a.p109e;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.b.a.a.e.c */
/* loaded from: classes.dex */
class RunnableC1629c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f11090a;

    /* renamed from: b */
    final /* synthetic */ C1624b f11091b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1629c(C1624b bVar, DataReportRequest dataReportRequest) {
        this.f11091b = bVar;
        this.f11090a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f11091b.f11063c;
            DataReportResult unused = C1624b.f11060e = dataReportService.reportData(this.f11090a);
        } catch (Throwable th) {
            DataReportResult unused2 = C1624b.f11060e = new DataReportResult();
            dataReportResult = C1624b.f11060e;
            dataReportResult.success = false;
            dataReportResult2 = C1624b.f11060e;
            dataReportResult2.resultCode = "static data rpc upload error, " + C1603a.m32956a(th);
            new StringBuilder("rpc failed:").append(C1603a.m32956a(th));
        }
    }
}
