package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gt */
/* loaded from: classes.dex */
public final class C1313gt extends AbstractC1393jm {

    /* renamed from: a */
    public final String f2994a;

    /* renamed from: b */
    public final String f2995b;

    public C1313gt(String str, String str2) {
        this.f2994a = str == null ? "" : str;
        this.f2995b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        if (!TextUtils.isEmpty(this.f2994a)) {
            a.put("fl.language", this.f2994a);
        }
        if (!TextUtils.isEmpty(this.f2995b)) {
            a.put("fl.country", this.f2995b);
        }
        return a;
    }
}
