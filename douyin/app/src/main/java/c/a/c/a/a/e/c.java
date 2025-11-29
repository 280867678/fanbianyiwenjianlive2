package c.a.c.a.a.e;

import c.a.c.a.a.a.b;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* loaded from: classes.dex */
class c implements Runnable {
    final /* synthetic */ DataReportRequest o0;
    final /* synthetic */ b p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, DataReportRequest dataReportRequest) {
        this.p0 = bVar;
        this.o0 = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.p0.f2667c;
            DataReportResult unused = b.e = dataReportService.reportData(this.o0);
        } catch (Throwable th) {
            DataReportResult unused2 = b.e = new DataReportResult();
            dataReportResult = b.e;
            dataReportResult.success = false;
            dataReportResult2 = b.e;
            dataReportResult2.resultCode = "static data rpc upload error, " + b.a(th);
            new StringBuilder("rpc failed:").append(b.a(th));
        }
    }
}
