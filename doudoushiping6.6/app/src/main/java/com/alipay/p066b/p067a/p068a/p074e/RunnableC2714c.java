package com.alipay.p066b.p067a.p068a.p074e;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.b.a.a.e.c */
/* loaded from: classes2.dex */
class RunnableC2714c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f5332a;

    /* renamed from: b */
    final /* synthetic */ C2709b f5333b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2714c(C2709b bVar, DataReportRequest dataReportRequest) {
        this.f5333b = bVar;
        this.f5332a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f5333b.f5305c;
            DataReportResult unused = C2709b.f5302e = dataReportService.reportData(this.f5332a);
        } catch (Throwable th) {
            DataReportResult unused2 = C2709b.f5302e = new DataReportResult();
            dataReportResult = C2709b.f5302e;
            dataReportResult.success = false;
            dataReportResult2 = C2709b.f5302e;
            dataReportResult2.resultCode = "static data rpc upload error, " + C2688a.m67002a(th);
            new StringBuilder("rpc failed:").append(C2688a.m67002a(th));
        }
    }
}
