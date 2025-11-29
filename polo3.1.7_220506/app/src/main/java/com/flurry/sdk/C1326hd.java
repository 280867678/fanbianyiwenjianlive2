package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.hd */
/* loaded from: classes.dex */
public final class C1326hd extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3021a;

    /* renamed from: b */
    public final String f3022b;

    public C1326hd(String str, String str2) {
        this.f3021a = str == null ? "" : str;
        this.f3022b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.session.property.param.name", this.f3021a);
        a.put("fl.session.property.param.value", this.f3022b);
        return a;
    }
}
