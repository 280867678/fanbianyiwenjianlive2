package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʻʻ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0063 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f12;

    public C0063(Context context) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f79).intValue(), 0, 0, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f12 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1395(String str) {
        JSONObject jSONObject = this.f12;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    if (!string.contains("{}")) {
                        return string;
                    }
                    return null;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m1396(String str) {
        JSONObject jSONObject = this.f12;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (!TextUtils.isEmpty(string) && string.length() > 3) {
                    return new JSONObject(string);
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
