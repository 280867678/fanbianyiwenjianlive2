package com.flurry.sdk;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ij */
/* loaded from: classes.dex */
public final class C1362ij extends AbstractC1393jm {

    /* renamed from: a */
    public boolean f3058a;

    /* renamed from: b */
    public Map<String, String> f3059b;

    public C1362ij(boolean z, Map<String, String> map) {
        this.f3058a = z;
        this.f3059b = map;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.consent.isGdprScope", this.f3058a);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : this.f3059b.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        a.put("fl.consent.strings", jSONObject);
        return a;
    }
}
