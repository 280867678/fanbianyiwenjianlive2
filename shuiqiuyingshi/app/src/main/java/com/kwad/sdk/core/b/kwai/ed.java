package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ed implements com.kwad.sdk.core.d<com.kwad.sdk.core.response.model.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f3427a = jSONObject.optLong("posId");
        aVar.f3428b = jSONObject.optInt("adPhotoCountForMedia");
        aVar.c = jSONObject.optBoolean("enablePreload");
        aVar.d = jSONObject.optLong("increaseAdLoadTime", new Long("10000").longValue());
        aVar.e = jSONObject.optInt("adLoadStrategy");
        aVar.f = jSONObject.optInt("drawAdForcedWatchTimes", new Integer("3").intValue());
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "posId", aVar.f3427a);
        com.kwad.sdk.utils.r.a(jSONObject, "adPhotoCountForMedia", aVar.f3428b);
        com.kwad.sdk.utils.r.a(jSONObject, "enablePreload", aVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "increaseAdLoadTime", aVar.d);
        com.kwad.sdk.utils.r.a(jSONObject, "adLoadStrategy", aVar.e);
        com.kwad.sdk.utils.r.a(jSONObject, "drawAdForcedWatchTimes", aVar.f);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
