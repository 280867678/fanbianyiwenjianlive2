package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʽـ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0146 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1739(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray != null) {
            if (jSONArray.length() > 0 && jSONArray2 != null && jSONArray2.length() > 0) {
                Set m1766 = C0151.m1766(jSONArray);
                Set m17662 = C0151.m1766(jSONArray2);
                if (m1766 != null && m17662 != null) {
                    m1766.removeAll(m17662);
                    if (m1766.size() > 0) {
                        return new JSONArray((Collection) m1766);
                    }
                    return null;
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1740(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str2 = (String) jSONArray.get(i);
                    if (str2.contains("frida")) {
                        hashSet.add(str2);
                    }
                }
                if (hashSet.size() <= 0) {
                    return null;
                }
                return new JSONArray((Collection) hashSet);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONArray m1741(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string) || string.length() <= 2) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add((String) jSONArray.get(i));
                }
                if (hashSet.size() <= 0) {
                    return null;
                }
                return new JSONArray((Collection) hashSet);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public JSONArray m1742(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str2 = (String) jSONArray.get(i);
                    if (str2.contains("substrate") || str2.contains(".jar") || str2.contains("xposed")) {
                        hashSet.add(str2);
                    }
                }
                if (hashSet.size() <= 0) {
                    return null;
                }
                return new JSONArray((Collection) hashSet);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
