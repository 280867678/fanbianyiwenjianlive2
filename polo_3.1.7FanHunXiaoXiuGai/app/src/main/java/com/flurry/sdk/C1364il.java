package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.il */
/* loaded from: classes.dex */
public final class C1364il extends AbstractC1393jm {

    /* renamed from: a */
    public final Map<String, String> f3060a;

    public C1364il(@NonNull Map<String, String> map) {
        this.f3060a = new HashMap(map);
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.device.properties", C1203ea.m19500a(this.f3060a));
        return a;
    }
}
