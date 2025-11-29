package c.a.c.a.a.e;

import android.content.Context;
import c.a.c.a.a.e.d.a;
import com.alipay.android.phone.mrpc.core.aa;
import com.alipay.android.phone.mrpc.core.h;
import com.alipay.android.phone.mrpc.core.w;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: d  reason: collision with root package name */
    private static b f2664d;
    private static DataReportResult e;

    /* renamed from: a  reason: collision with root package name */
    private w f2665a;

    /* renamed from: b  reason: collision with root package name */
    private BugTrackMessageService f2666b;

    /* renamed from: c  reason: collision with root package name */
    private DataReportService f2667c;

    private b(Context context, String str) {
        this.f2665a = null;
        this.f2666b = null;
        this.f2667c = null;
        aa aaVar = new aa();
        aaVar.a(str);
        this.f2665a = new h(context);
        this.f2666b = (BugTrackMessageService) this.f2665a.a(BugTrackMessageService.class, aaVar);
        this.f2667c = (DataReportService) this.f2665a.a(DataReportService.class, aaVar);
    }

    public static synchronized b a(Context context, String str) {
        b bVar;
        synchronized (b.class) {
            if (f2664d == null) {
                f2664d = new b(context, str);
            }
            bVar = f2664d;
        }
        return bVar;
    }

    @Override // c.a.c.a.a.e.a
    public DataReportResult a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f2667c != null) {
            e = null;
            new Thread(new c(this, dataReportRequest)).start();
            for (int i = a.f2668a; e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return e;
    }

    @Override // c.a.c.a.a.e.a
    public boolean a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (c.a.c.a.a.a.b.a(str) || (bugTrackMessageService = this.f2666b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(c.a.c.a.a.a.b.f(str));
        } catch (Throwable unused) {
        }
        if (!c.a.c.a.a.a.b.a(str2)) {
            return ((Boolean) new JSONObject(str2).get(FirebaseAnalytics.b.F)).booleanValue();
        }
        return false;
    }
}
