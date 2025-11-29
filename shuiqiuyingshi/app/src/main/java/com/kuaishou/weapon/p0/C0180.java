package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˋˋ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0180 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f477;

    public C0180(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f75).intValue(), 2, i < 10 ? 10 : i, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f477 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    private String m1897(String str) {
        JSONObject jSONObject = this.f477;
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
    public JSONObject m1898(String str) {
        try {
            String m1897 = m1897(str);
            if (TextUtils.isEmpty(m1897)) {
                return null;
            }
            return new JSONObject(m1897);
        } catch (Exception unused) {
            return null;
        }
    }
}
