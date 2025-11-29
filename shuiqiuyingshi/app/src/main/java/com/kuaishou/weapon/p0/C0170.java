package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˆˆ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0170 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f399;

    public C0170(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f75).intValue(), 4, i, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f399 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1841(String str) {
        JSONObject jSONObject = this.f399;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                if (string.length() <= 2) {
                    return null;
                }
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
