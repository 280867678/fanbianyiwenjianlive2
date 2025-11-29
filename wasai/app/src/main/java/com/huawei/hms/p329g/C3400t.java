package com.huawei.hms.p329g;

import android.content.Context;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.t */
/* loaded from: classes.dex */
public class C3400t implements AbstractRunnableC3403w {

    /* renamed from: a */
    private Context f15979a = AbstractC3328ab.m8724j();

    /* renamed from: b */
    private String f15980b;

    /* renamed from: c */
    private JSONObject f15981c;

    /* renamed from: d */
    private String f15982d;

    /* renamed from: e */
    private String f15983e;

    /* renamed from: f */
    private String f15984f;

    /* renamed from: g */
    private String f15985g;

    /* renamed from: h */
    private Boolean f15986h;

    public C3400t(String str, JSONObject jSONObject, String str2, String str3, long j) {
        this.f15980b = str;
        this.f15981c = jSONObject;
        this.f15982d = str2;
        this.f15983e = str3;
        this.f15984f = String.valueOf(j);
        if (AbstractC3326a.m8748e(str2, "oper")) {
            C3395p a = C3394o.m8380a().m8378a(str2, j);
            this.f15985g = a.m8376a();
            this.f15986h = Boolean.valueOf(a.m8372b());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        C3385g.m8415b("EventRecordTask", "Begin to run EventRecordTask...");
        int h = AbstractC3328ab.m8726h();
        int h2 = AbstractC3353ax.m8618h(this.f15982d, this.f15983e);
        if (C3407z.m8337a(this.f15979a, "stat_v2_1", h * NTLMConstants.FLAG_UNIDENTIFIED_4)) {
            C3385g.m8415b("hmsSdk", "stat sp file reach max limited size, discard new event");
            C3398r.m8358a().m8354a("", "alltype");
            return;
        }
        C3376bq bqVar = new C3376bq();
        bqVar.m8466b(this.f15980b);
        bqVar.m8464c(this.f15981c.toString());
        bqVar.m8469a(this.f15983e);
        bqVar.m8462d(this.f15984f);
        bqVar.m8461e(this.f15985g);
        Boolean bool = this.f15986h;
        bqVar.m8460f(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject d = bqVar.m8463d();
            String a = AbstractC3330ad.m8713a(this.f15982d, this.f15983e);
            try {
                jSONArray = new JSONArray(C3397q.m8360b(this.f15979a, "stat_v2_1", a, ""));
            } catch (JSONException unused) {
                C3385g.m8415b("EventRecordTask", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(d);
            C3397q.m8364a(this.f15979a, "stat_v2_1", a, jSONArray.toString());
            if (jSONArray.toString().length() > h2 * 1024) {
                C3398r.m8358a().m8354a(this.f15982d, this.f15983e);
            }
        } catch (JSONException unused2) {
            C3385g.m8413c("EventRecordTask", "eventRecord toJson error! The record failed.");
        }
    }
}
