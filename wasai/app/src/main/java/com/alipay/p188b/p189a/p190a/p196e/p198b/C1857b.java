package com.alipay.p188b.p189a.p190a.p196e.p198b;

import android.content.Context;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p196e.AbstractC1850a;
import com.alipay.p188b.p189a.p190a.p196e.C1855b;
import com.alipay.p188b.p189a.p190a.p196e.p197a.C1852b;
import com.alipay.p188b.p189a.p190a.p196e.p197a.C1853c;
import com.alipay.p188b.p189a.p190a.p196e.p197a.C1854d;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.e.b.b */
/* loaded from: classes.dex */
public final class C1857b implements AbstractC1856a {

    /* renamed from: a */
    private static AbstractC1856a f8147a;

    /* renamed from: b */
    private static AbstractC1850a f8148b;

    @Override // com.alipay.p188b.p189a.p190a.p196e.p198b.AbstractC1856a
    /* renamed from: a */
    public final boolean mo16507a(String str) {
        return f8148b.mo16510a(str);
    }

    @Override // com.alipay.p188b.p189a.p190a.p196e.p198b.AbstractC1856a
    /* renamed from: a */
    public final C1853c mo16508a(C1854d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        dataReportRequest.f8351os = C1831a.m16614d(dVar.f8132a);
        dataReportRequest.rpcVersion = dVar.f8141j;
        dataReportRequest.bizType = "1";
        dataReportRequest.bizData = new HashMap();
        dataReportRequest.bizData.put("apdid", C1831a.m16614d(dVar.f8133b));
        dataReportRequest.bizData.put("apdidToken", C1831a.m16614d(dVar.f8134c));
        dataReportRequest.bizData.put("umidToken", C1831a.m16614d(dVar.f8135d));
        dataReportRequest.bizData.put("dynamicKey", dVar.f8136e);
        dataReportRequest.deviceData = dVar.f8137f == null ? new HashMap<>() : dVar.f8137f;
        return C1852b.m16516a(f8148b.mo16512a(dataReportRequest));
    }

    /* renamed from: a */
    public static AbstractC1856a m16509a(Context context, String str) {
        C1855b bVar = null;
        if (context == null) {
            return null;
        }
        if (f8147a == null) {
            if (context != null) {
                bVar = C1855b.m16514a(context, str);
            }
            f8148b = bVar;
            f8147a = new C1857b();
        }
        return f8147a;
    }
}
