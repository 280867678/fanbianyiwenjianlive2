package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0181 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1899(Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            String m2165 = C0204.m2165();
            if (!TextUtils.isEmpty(m2165) && !m2165.startsWith("RISK")) {
                JSONArray jSONArray2 = new JSONArray(m2165);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i).getString("appName"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i).getString("pkgName"));
                    jSONObject.put("3", jSONArray2.getJSONObject(i).getString("appVersion"));
                    jSONObject.put("5", jSONArray2.getJSONObject(i).getString("system_app"));
                    jSONObject.put("6", jSONArray2.getJSONObject(i).getString("firstInstallTime"));
                    jSONObject.put("7", jSONArray2.getJSONObject(i).getString("lastUpdateTime"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
