package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.id */
/* loaded from: classes.dex */
public final class C1356id extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3054a;

    public C1356id(int i) {
        this.f3054a = i < 0 ? 0 : i;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.app.orientation", this.f3054a);
        return a;
    }
}
