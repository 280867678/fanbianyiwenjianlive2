package com.p054pm.liquidlink.p055a;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.a.b */
/* loaded from: classes8.dex */
public class C3567b implements Serializable {

    /* renamed from: a */
    private String f1474a = "";

    /* renamed from: b */
    private String f1475b = "";

    /* renamed from: c */
    private String f1476c = "";

    /* renamed from: d */
    public static C3567b m1284d(String str) {
        C3567b bVar = new C3567b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("market")) {
            bVar.m1288a(jSONObject.optString("market"));
        }
        if (jSONObject.has("channelCode")) {
            bVar.m1286b(jSONObject.optString("channelCode"));
        }
        if (jSONObject.has("bind")) {
            bVar.m1285c(jSONObject.optString("bind"));
        }
        return bVar;
    }

    /* renamed from: a */
    public String m1289a() {
        return this.f1475b;
    }

    /* renamed from: a */
    public void m1288a(String str) {
        this.f1474a = str;
    }

    /* renamed from: b */
    public String m1287b() {
        return this.f1476c;
    }

    /* renamed from: b */
    public void m1286b(String str) {
        this.f1475b = str;
    }

    /* renamed from: c */
    public void m1285c(String str) {
        this.f1476c = str;
    }
}
