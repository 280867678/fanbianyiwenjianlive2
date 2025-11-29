package com.alipay.sdk.p205f;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.b */
/* loaded from: classes.dex */
public final class C1909b {

    /* renamed from: a */
    String f8272a;

    /* renamed from: b */
    public String f8273b;

    public C1909b(String str, String str2) {
        this.f8272a = str;
        this.f8273b = str2;
    }

    /* renamed from: a */
    public final JSONObject m16428a() {
        if (TextUtils.isEmpty(this.f8273b)) {
            return null;
        }
        try {
            return new JSONObject(this.f8273b);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String toString() {
        return "\nenvelop:" + this.f8272a + "\nbody:" + this.f8273b;
    }
}
