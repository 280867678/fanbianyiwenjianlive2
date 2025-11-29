package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˈˈ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0173 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f432;

    public C0173(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f75).intValue(), 2, i, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f432 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1859(String str) {
        JSONObject jSONObject = this.f432;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1860() {
        return this.f432;
    }
}
