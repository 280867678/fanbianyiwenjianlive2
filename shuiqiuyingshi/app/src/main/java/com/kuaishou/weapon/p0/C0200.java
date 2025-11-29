package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.יי  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0200 extends C0146 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f605;

    public C0200(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f75).intValue(), 5, i, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f605 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m2142(String str) {
        JSONObject jSONObject = this.f605;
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
    public JSONObject m2143() {
        return this.f605;
    }
}
