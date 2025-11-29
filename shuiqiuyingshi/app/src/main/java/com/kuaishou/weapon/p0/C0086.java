package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʻﹳ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0086 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f58;

    public C0086(Context context) {
        if (Engine.loadSuccess) {
            String cde = Engine.getInstance(context).cde();
            if (TextUtils.isEmpty(cde)) {
                return;
            }
            try {
                this.f58 = new JSONObject(cde);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1535(String str) {
        JSONObject jSONObject = this.f58;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return new JSONArray(string);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1536(String str) {
        JSONObject jSONObject = this.f58;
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
