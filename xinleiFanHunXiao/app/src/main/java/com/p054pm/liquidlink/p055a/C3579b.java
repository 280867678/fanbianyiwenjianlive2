package com.p054pm.liquidlink.p055a;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.a.b */
/* loaded from: classes7.dex */
public class C3579b implements Serializable {

    /* renamed from: a */
    private String f1475a = "";

    /* renamed from: b */
    private String f1476b = "";

    /* renamed from: c */
    private String f1477c = "";

    /* renamed from: d */
    public static C3579b m1411d(String str) {
        C3579b bVar = new C3579b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("market")) {
            bVar.m1415a(jSONObject.optString("market"));
        }
        if (jSONObject.has("channelCode")) {
            bVar.m1413b(jSONObject.optString("channelCode"));
        }
        if (jSONObject.has("bind")) {
            bVar.m1412c(jSONObject.optString("bind"));
        }
        return bVar;
    }

    /* renamed from: a */
    public String m1416a() {
        return this.f1476b;
    }

    /* renamed from: a */
    public void m1415a(String str) {
        this.f1475a = str;
    }

    /* renamed from: b */
    public String m1414b() {
        return this.f1477c;
    }

    /* renamed from: b */
    public void m1413b(String str) {
        this.f1476b = str;
    }

    /* renamed from: c */
    public void m1412c(String str) {
        this.f1477c = str;
    }
}
