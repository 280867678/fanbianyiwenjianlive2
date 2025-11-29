package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gx */
/* loaded from: classes.dex */
public final class C1317gx extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3004a;

    public C1317gx(int i) {
        this.f3004a = i;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.error.count", this.f3004a);
        return a;
    }
}
