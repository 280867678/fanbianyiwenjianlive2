package com.pm.liquidlink.p087a;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.a.b */
public class C2707b implements Serializable {

    /* renamed from: a */
    private String f1785a = "";

    /* renamed from: b */
    private String f1786b = "";

    /* renamed from: c */
    private String f1787c = "";

    /* renamed from: d */
    public static C2707b m2066d(String str) {
        C2707b bVar = new C2707b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("market")) {
            bVar.mo39746a(jSONObject.optString("market"));
        }
        if (jSONObject.has("channelCode")) {
            bVar.mo39748b(jSONObject.optString("channelCode"));
        }
        if (jSONObject.has("bind")) {
            bVar.mo39749c(jSONObject.optString("bind"));
        }
        return bVar;
    }

    /* renamed from: a */
    public String mo39745a() {
        return this.f1786b;
    }

    /* renamed from: a */
    public void mo39746a(String str) {
        this.f1785a = str;
    }

    /* renamed from: b */
    public String mo39747b() {
        return this.f1787c;
    }

    /* renamed from: b */
    public void mo39748b(String str) {
        this.f1786b = str;
    }

    /* renamed from: c */
    public void mo39749c(String str) {
        this.f1787c = str;
    }
}
