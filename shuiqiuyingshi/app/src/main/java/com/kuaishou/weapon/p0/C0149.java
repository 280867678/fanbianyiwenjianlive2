package com.kuaishou.weapon.p0;

import org.json.JSONArray;

/* renamed from: com.kuaishou.weapon.p0.ʽᴵ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0149 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f333 = "bGlidmErKw==";

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f334 = "WnBvc2VkQnJpZGdlLmphcg==";

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final String f335 = "bGlienBvc2VkX2FydC5zbw==";

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Integer m1755(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() <= 0) {
                    return null;
                }
                String str = new String(C0217.m2288(f333.getBytes(), 2));
                return (str.length() <= 1 || !m1756(jSONArray, str)) ? null : 1;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1756(JSONArray jSONArray, String str) {
        try {
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (((String) jSONArray.get(i)).contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1757(JSONArray jSONArray, String str, String str2) {
        try {
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str3 = (String) jSONArray.get(i);
                    if (str3.contains(str) || str3.contains(str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static Integer m1758(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() <= 0) {
                    return null;
                }
                String str = new String(C0217.m2288(f334.getBytes(), 2));
                byte[] m2288 = C0217.m2288(f335.getBytes(), 2);
                return (m2288 == null || !m1757(jSONArray, str, new String(m2288))) ? null : 1;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
