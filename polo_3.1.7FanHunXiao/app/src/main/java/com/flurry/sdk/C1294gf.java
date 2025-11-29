package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gf */
/* loaded from: classes.dex */
public final class C1294gf extends AbstractC1393jm {

    /* renamed from: a */
    public final Long f2941a;

    public C1294gf(Long l) {
        this.f2941a = l;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        if (this.f2941a.longValue() != Long.MIN_VALUE) {
            a.put("fl.demo.birthdate", this.f2941a);
        }
        return a;
    }
}
