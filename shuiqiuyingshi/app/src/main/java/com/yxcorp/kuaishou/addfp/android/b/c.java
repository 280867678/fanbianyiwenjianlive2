package com.yxcorp.kuaishou.addfp.android.b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    boolean f5315a;

    /* renamed from: b  reason: collision with root package name */
    int f5316b;
    boolean c;
    String d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.f5315a = true;
        if (TextUtils.isEmpty(str)) {
            this.f5315a = false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f5316b = jSONObject.optInt("errorCode", 2);
            this.c = jSONObject.optBoolean("userSet", true);
            this.d = jSONObject.optString("value", "KWE_OTHER");
        } catch (JSONException e) {
            this.f5315a = false;
            e.printStackTrace();
        }
    }

    public String a(boolean z) {
        if (!this.f5315a) {
            return "KWE_OTHER";
        }
        if (z != this.c) {
            return "KWE_NPN";
        }
        int i = this.f5316b;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "KWE_OTHER" : "KWE_NS" : "KWE_N" : "KWE_PE" : "KWE_PN" : !TextUtils.isEmpty(this.d) ? this.d : "KWE_N";
    }
}
