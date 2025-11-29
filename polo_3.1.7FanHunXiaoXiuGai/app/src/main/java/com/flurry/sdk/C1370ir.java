package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ir */
/* loaded from: classes.dex */
public final class C1370ir extends AbstractC1393jm {

    /* renamed from: a */
    public final long f3066a;

    public C1370ir(long j) {
        this.f3066a = j;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.frame.log.counter", this.f3066a);
        return a;
    }
}
