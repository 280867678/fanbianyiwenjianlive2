package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʽᵎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0150 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static int m1759() {
        try {
            String m1403 = C0065.m1403();
            if (TextUtils.isEmpty(m1403) || m1403.contains("arm64")) {
                return 0;
            }
            return !m1403.contains("64") ? 1 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static JSONObject m1760() {
        try {
            String str = System.getenv("LD_PRELOAD");
            String str2 = System.getenv("LD_LIBRARY_PATH");
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("0", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("1", str2);
            }
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
