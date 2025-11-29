package com.flurry.sdk;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ij extends jm {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2231a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, String> f2232b;

    public ij(boolean z, Map<String, String> map) {
        this.f2231a = z;
        this.f2232b = map;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.consent.isGdprScope", this.f2231a);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : this.f2232b.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        a2.put("fl.consent.strings", jSONObject);
        return a2;
    }
}
