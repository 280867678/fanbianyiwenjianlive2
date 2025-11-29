package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jf extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final Map<al, String> f2253a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2254b;

    public jf(@NonNull Map<al, String> map, boolean z) {
        this.f2253a = new HashMap(map);
        this.f2254b = z;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<al, String> entry : this.f2253a.entrySet()) {
            jSONObject.put(entry.getKey().name(), entry.getValue());
        }
        a2.put("fl.reported.id", jSONObject);
        a2.put("fl.ad.tracking", this.f2254b);
        return a2;
    }
}
