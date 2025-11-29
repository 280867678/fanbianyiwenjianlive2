package com.kwad.sdk.core.request.model;

import com.kwad.sdk.core.network.k;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.b f3420a;

    public static e a() {
        e eVar = new e();
        k kVar = (k) ServiceProvider.a(k.class);
        if (kVar != null) {
            eVar.f3420a = kVar.a();
        }
        return eVar;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "modeInfo", this.f3420a);
        return jSONObject;
    }
}
