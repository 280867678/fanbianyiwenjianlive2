package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ih */
/* loaded from: classes.dex */
public final class C1360ih extends AbstractC1393jm {

    /* renamed from: a */
    public final boolean f3057a;

    public C1360ih(boolean z) {
        this.f3057a = z;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.ccpa.optout", this.f3057a);
        return a;
    }
}
