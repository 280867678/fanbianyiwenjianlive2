package com.kwad.components.ad.reward;

import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class k extends com.kwad.sdk.core.network.d {
    public k(AdTemplate adTemplate) {
        putBody("callbackUrlInfo", com.kwad.sdk.core.response.a.a.av(com.kwad.sdk.core.response.a.d.i(adTemplate)));
        com.kwad.components.core.j.kwai.b bVar = new com.kwad.components.core.j.kwai.b(adTemplate.mAdScene);
        JSONArray jSONArray = new JSONArray();
        com.kwad.sdk.utils.r.a(jSONArray, bVar.toJson());
        putBody("impInfo", jSONArray);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.g
    public final String getUrl() {
        return com.kwad.sdk.b.h();
    }
}
