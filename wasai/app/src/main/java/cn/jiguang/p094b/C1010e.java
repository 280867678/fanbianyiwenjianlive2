package cn.jiguang.p094b;

import android.content.Context;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p098bd.C1050f;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p112c.C1152b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.e */
/* loaded from: classes.dex */
public class C1010e extends AbstractRunnableC1142b implements ReportCallBack {
    public C1010e() {
        this.f5980h = "ReportCrashLogDirect";
    }

    /* renamed from: a */
    private JSONObject m20485a(Context context) {
        JSONArray c = C1009d.m20488c(context);
        JSONObject jSONObject = null;
        if (c == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("crashlogs", c);
            jSONObject2.put("network_type", C1180a.m19470n(context));
            C1170a.m19593a(context, jSONObject2, "crash_log");
            Object a = C1152b.m19721a(context);
            if (a instanceof JSONObject) {
                jSONObject = (JSONObject) a;
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                jSONObject2.put("device_info", jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
    /* renamed from: a */
    public void mo19294a() {
        try {
            Context appContext = JConstants.getAppContext(null);
            if (appContext == null) {
                C1037c.m20337g("ReportCrashLogDirect", "ReportDirect context is null");
                return;
            }
            JSONObject a = m20485a(appContext);
            if (a != null) {
                C1050f.m20277a(appContext, a, this);
            }
        } catch (Throwable th) {
            C1037c.m20335i("ReportCrashLogDirect", "run report crash e:" + th);
        }
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        C1037c.m20337g("ReportCrashLogDirect", "ReportDirect finish : " + i);
        if (i == 0) {
            C1009d.m20487d(JConstants.getAppContext(null));
        }
    }
}
