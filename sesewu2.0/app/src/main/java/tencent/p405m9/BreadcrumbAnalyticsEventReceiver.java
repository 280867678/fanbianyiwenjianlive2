package tencent.p405m9;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p436n9.BreadcrumbHandler;
import tencent.p436n9.BreadcrumbSource;

/* renamed from: tencent.m9.d */
/* loaded from: classes.dex */
public class BreadcrumbAnalyticsEventReceiver implements AnalyticsEventReceiver, BreadcrumbSource {

    /* renamed from: a */
    public BreadcrumbHandler f13718a;

    /* renamed from: c */
    public static String m7056c(String str, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // tencent.p436n9.BreadcrumbSource
    /* renamed from: a */
    public void mo6792a(BreadcrumbHandler aVar) {
        this.f13718a = aVar;
        Logger.f13258a.m7187b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // tencent.p405m9.AnalyticsEventReceiver
    /* renamed from: b */
    public void mo7057b(String str, Bundle bundle) {
        BreadcrumbHandler aVar = this.f13718a;
        if (aVar != null) {
            try {
                aVar.mo5429a("$A$:" + m7056c(str, bundle));
            } catch (JSONException unused) {
                Logger.f13258a.m7183f("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
