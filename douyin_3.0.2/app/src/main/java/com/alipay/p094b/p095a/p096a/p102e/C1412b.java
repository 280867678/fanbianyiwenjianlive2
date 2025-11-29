package com.alipay.p094b.p095a.p096a.p102e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC1363w;
import com.alipay.android.phone.mrpc.core.C1335aa;
import com.alipay.android.phone.mrpc.core.C1347h;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p102e.p103a.C1411a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.e.b */
/* loaded from: classes.dex */
public class C1412b implements AbstractC1410a {

    /* renamed from: d */
    private static C1412b f9529d;

    /* renamed from: e */
    private static DataReportResult f9530e;

    /* renamed from: a */
    private AbstractC1363w f9531a;

    /* renamed from: b */
    private BugTrackMessageService f9532b;

    /* renamed from: c */
    private DataReportService f9533c;

    private C1412b(Context context, String str) {
        this.f9531a = null;
        this.f9532b = null;
        this.f9533c = null;
        C1335aa aaVar = new C1335aa();
        aaVar.m29291a(str);
        this.f9531a = new C1347h(context);
        this.f9532b = (BugTrackMessageService) this.f9531a.mo29220a(BugTrackMessageService.class, aaVar);
        this.f9533c = (DataReportService) this.f9531a.mo29220a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C1412b m29012a(Context context, String str) {
        C1412b bVar;
        synchronized (C1412b.class) {
            if (f9529d == null) {
                f9529d = new C1412b(context, str);
            }
            bVar = f9529d;
        }
        return bVar;
    }

    @Override // com.alipay.p094b.p095a.p096a.p102e.AbstractC1410a
    /* renamed from: a */
    public DataReportResult mo29010a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f9533c != null) {
            f9530e = null;
            new Thread(new RunnableC1417c(this, dataReportRequest)).start();
            for (int i = C1411a.f9527a; f9530e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f9530e;
    }

    @Override // com.alipay.p094b.p095a.p096a.p102e.AbstractC1410a
    /* renamed from: a */
    public boolean mo29008a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C1391a.m29114a(str) || (bugTrackMessageService = this.f9532b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C1391a.m29105f(str));
        } catch (Throwable unused) {
        }
        if (!C1391a.m29114a(str2)) {
            return ((Boolean) new JSONObject(str2).get(FirebaseAnalytics.C4012b.f22892F)).booleanValue();
        }
        return false;
    }
}
