package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼˆ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0095 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f66;

    public C0095(Context context) {
        if (Engine.loadSuccess) {
            String nop = Engine.getInstance(context).nop();
            if (TextUtils.isEmpty(nop)) {
                return;
            }
            try {
                this.f66 = new JSONObject(nop);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1546(String str) {
        JSONObject jSONObject = this.f66;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                try {
                    if (jSONArray.length() > 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String m1488 = C0075.m1488(jSONObject2.optString("1"));
                            String m14882 = C0075.m1488(jSONObject2.optString("2"));
                            if (!TextUtils.isEmpty(m1488)) {
                                jSONObject2.put("1", m1488);
                            }
                            if (!TextUtils.isEmpty(m14882)) {
                                jSONObject2.put("2", m14882);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                return jSONArray;
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1547(String str) {
        JSONObject jSONObject = this.f66;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
