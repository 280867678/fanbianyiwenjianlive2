package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.hb */
/* loaded from: classes.dex */
public final class C1324hb extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3019a;

    /* renamed from: b */
    public final String f3020b;

    public C1324hb(String str, String str2) {
        this.f3019a = str == null ? "" : str;
        this.f3020b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.session.deeplink", this.f3020b);
        a.put("fl.session.origin.name", this.f3019a);
        return a;
    }
}
