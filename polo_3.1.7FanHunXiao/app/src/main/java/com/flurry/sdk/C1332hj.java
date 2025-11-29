package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.hj */
/* loaded from: classes.dex */
public final class C1332hj extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3025a;

    public C1332hj(String str) {
        this.f3025a = str == null ? "" : str;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        if (!TextUtils.isEmpty(this.f3025a)) {
            a.put("fl.demo.userid", this.f3025a);
        }
        return a;
    }
}
