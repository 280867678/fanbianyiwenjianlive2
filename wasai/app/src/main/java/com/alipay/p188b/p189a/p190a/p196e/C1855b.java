package com.alipay.p188b.p189a.p190a.p196e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC1803w;
import com.alipay.android.phone.mrpc.core.C1775aa;
import com.alipay.android.phone.mrpc.core.C1787h;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.tscenter.biz.rpc.p212a.AbstractC1941a;
import com.alipay.tscenter.biz.rpc.report.general.AbstractC1942a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.e.b */
/* loaded from: classes.dex */
public final class C1855b implements AbstractC1850a {

    /* renamed from: d */
    private static C1855b f8142d;

    /* renamed from: e */
    private static DataReportResult f8143e;

    /* renamed from: a */
    private AbstractC1803w f8144a;

    /* renamed from: b */
    private AbstractC1941a f8145b;

    /* renamed from: c */
    private AbstractC1942a f8146c;

    private C1855b(Context context, String str) {
        this.f8144a = null;
        this.f8145b = null;
        this.f8146c = null;
        C1775aa aaVar = new C1775aa();
        aaVar.m16806a(str);
        this.f8144a = new C1787h(context);
        this.f8145b = (AbstractC1941a) this.f8144a.mo16735a(AbstractC1941a.class, aaVar);
        this.f8146c = (AbstractC1942a) this.f8144a.mo16735a(AbstractC1942a.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C1855b m16514a(Context context, String str) {
        C1855b bVar;
        synchronized (C1855b.class) {
            if (f8142d == null) {
                f8142d = new C1855b(context, str);
            }
            bVar = f8142d;
        }
        return bVar;
    }

    @Override // com.alipay.p188b.p189a.p190a.p196e.AbstractC1850a
    /* renamed from: a */
    public final DataReportResult mo16512a(DataReportRequest dataReportRequest) {
        if (this.f8146c != null) {
            f8143e = null;
            new Thread(new RunnableC1858c(this, dataReportRequest)).start();
            for (int i = 300000; f8143e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f8143e;
    }

    @Override // com.alipay.p188b.p189a.p190a.p196e.AbstractC1850a
    /* renamed from: a */
    public final boolean mo16510a(String str) {
        AbstractC1941a aVar;
        if (C1831a.m16621a(str) || (aVar = this.f8145b) == null) {
            return false;
        }
        String str2 = null;
        try {
            C1831a.m16612f(str);
            str2 = aVar.m16326a();
        } catch (Throwable unused) {
        }
        if (!C1831a.m16621a(str2)) {
            return ((Boolean) new JSONObject(str2).get("success")).booleanValue();
        }
        return false;
    }
}
