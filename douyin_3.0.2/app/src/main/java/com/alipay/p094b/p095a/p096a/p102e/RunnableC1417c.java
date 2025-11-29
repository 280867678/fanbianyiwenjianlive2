package com.alipay.p094b.p095a.p096a.p102e;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* renamed from: com.alipay.b.a.a.e.c */
/* loaded from: classes.dex */
class RunnableC1417c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DataReportRequest f9560a;

    /* renamed from: b */
    final /* synthetic */ C1412b f9561b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1417c(C1412b bVar, DataReportRequest dataReportRequest) {
        this.f9561b = bVar;
        this.f9560a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.f9561b.f9533c;
            DataReportResult unused = C1412b.f9530e = dataReportService.reportData(this.f9560a);
        } catch (Throwable th) {
            DataReportResult unused2 = C1412b.f9530e = new DataReportResult();
            dataReportResult = C1412b.f9530e;
            dataReportResult.success = false;
            dataReportResult2 = C1412b.f9530e;
            dataReportResult2.resultCode = "static data rpc upload error, " + C1391a.m29112a(th);
            new StringBuilder("rpc failed:").append(C1391a.m29112a(th));
        }
    }
}
