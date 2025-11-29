package com.alipay.p101b.p102a.p103a.p109e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC1575w;
import com.alipay.android.phone.mrpc.core.C1547aa;
import com.alipay.android.phone.mrpc.core.C1559h;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p109e.p110a.C1623a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* renamed from: com.alipay.b.a.a.e.b */
/* loaded from: classes.dex */
public class C1624b implements AbstractC1622a {

    /* renamed from: d */
    private static C1624b f11059d;

    /* renamed from: e */
    private static DataReportResult f11060e;

    /* renamed from: a */
    private AbstractC1575w f11061a;

    /* renamed from: b */
    private BugTrackMessageService f11062b;

    /* renamed from: c */
    private DataReportService f11063c;

    private C1624b(Context context, String str) {
        this.f11061a = null;
        this.f11062b = null;
        this.f11063c = null;
        C1547aa aaVar = new C1547aa();
        aaVar.m33135a(str);
        this.f11061a = new C1559h(context);
        this.f11062b = (BugTrackMessageService) this.f11061a.mo33064a(BugTrackMessageService.class, aaVar);
        this.f11063c = (DataReportService) this.f11061a.mo33064a(DataReportService.class, aaVar);
    }

    /* renamed from: a */
    public static synchronized C1624b m32856a(Context context, String str) {
        C1624b bVar;
        synchronized (C1624b.class) {
            if (f11059d == null) {
                f11059d = new C1624b(context, str);
            }
            bVar = f11059d;
        }
        return bVar;
    }

    @Override // com.alipay.p101b.p102a.p103a.p109e.AbstractC1622a
    /* renamed from: a */
    public DataReportResult mo32854a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f11063c != null) {
            f11060e = null;
            new Thread(new RunnableC1629c(this, dataReportRequest)).start();
            for (int i = C1623a.f11057a; f11060e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f11060e;
    }

    @Override // com.alipay.p101b.p102a.p103a.p109e.AbstractC1622a
    /* renamed from: a */
    public boolean mo32852a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (C1603a.m32958a(str) || (bugTrackMessageService = this.f11062b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(C1603a.m32949f(str));
        } catch (Throwable unused) {
        }
        if (!C1603a.m32958a(str2)) {
            return ((Boolean) new JSONObject(str2).get(FirebaseAnalytics.C4375b.f24918F)).booleanValue();
        }
        return false;
    }
}
