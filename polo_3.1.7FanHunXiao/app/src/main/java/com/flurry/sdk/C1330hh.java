package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.hh */
/* loaded from: classes.dex */
public final class C1330hh extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3024a;

    public C1330hh(String str) {
        this.f3024a = str == null ? "" : str;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        if (!TextUtils.isEmpty(this.f3024a)) {
            a.put("fl.timezone.value", this.f3024a);
        }
        return a;
    }
}
