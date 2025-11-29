package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class at implements com.kwad.sdk.core.d<com.kwad.sdk.core.report.g> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.report.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        gVar.f3384a = jSONObject.optLong("llsid");
        gVar.f3385b = jSONObject.optLong("creative_id");
        gVar.c = jSONObject.optInt("score");
        gVar.d = jSONObject.optInt("is_bidding");
        gVar.e = jSONObject.optString("source");
        if (jSONObject.opt("source") != JSONObject.NULL) {
            return;
        }
        gVar.e = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.report.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "llsid", gVar.f3384a);
        com.kwad.sdk.utils.r.a(jSONObject, "creative_id", gVar.f3385b);
        com.kwad.sdk.utils.r.a(jSONObject, "score", gVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "is_bidding", gVar.d);
        com.kwad.sdk.utils.r.a(jSONObject, "source", gVar.e);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.report.g gVar, JSONObject jSONObject) {
        a2(gVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.report.g gVar, JSONObject jSONObject) {
        return b2(gVar, jSONObject);
    }
}
