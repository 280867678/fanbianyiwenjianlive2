package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jf */
/* loaded from: classes.dex */
public final class C1385jf extends AbstractC1393jm {

    /* renamed from: a */
    public final Map<EnumC1004al, String> f3080a;

    /* renamed from: b */
    public final boolean f3081b;

    public C1385jf(@NonNull Map<EnumC1004al, String> map, boolean z) {
        this.f3080a = new HashMap(map);
        this.f3081b = z;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<EnumC1004al, String> entry : this.f3080a.entrySet()) {
            jSONObject.put(entry.getKey().name(), entry.getValue());
        }
        a.put("fl.reported.id", jSONObject);
        a.put("fl.ad.tracking", this.f3081b);
        return a;
    }
}
