package com.youdao.sdk.app;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.youdao.sdk.app.d */
/* loaded from: classes5.dex */
public class C17323d {
    /* renamed from: a */
    public static List<String> m18762a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || jSONObject.isNull(str)) {
            return arrayList;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(String.valueOf(jSONArray.get(i)));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m18760a(JSONObject jSONObject, String str, String str2) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getString(str) : str2;
    }

    /* renamed from: a */
    public static int m18761a(JSONObject jSONObject, String str, int i) {
        return (jSONObject != null && !jSONObject.isNull(str)) ? jSONObject.getInt(str) : i;
    }

    /* renamed from: b */
    public static JSONObject m18759b(JSONObject jSONObject, String str) {
        if (jSONObject != null && !jSONObject.isNull(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }

    /* renamed from: c */
    public static JSONArray m18758c(JSONObject jSONObject, String str) {
        if (jSONObject != null && !jSONObject.isNull(str)) {
            return jSONObject.getJSONArray(str);
        }
        return null;
    }
}
