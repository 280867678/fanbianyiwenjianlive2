package com.kwad.sdk.core.b.kwai;

import com.google.common.net.HttpHeaders;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cl implements com.kwad.sdk.core.d<com.kwad.components.a.kwai.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.a.kwai.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f1369a = jSONObject.optString(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN);
        if (jSONObject.opt(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN) == JSONObject.NULL) {
            aVar.f1369a = "";
        }
        aVar.f1370b = jSONObject.optString(HttpHeaders.TIMING_ALLOW_ORIGIN);
        if (jSONObject.opt(HttpHeaders.TIMING_ALLOW_ORIGIN) == JSONObject.NULL) {
            aVar.f1370b = "";
        }
        aVar.c = jSONObject.optString("content-type");
        if (jSONObject.opt("content-type") == JSONObject.NULL) {
            aVar.c = "";
        }
        aVar.d = jSONObject.optString("Date");
        if (jSONObject.opt("Date") != JSONObject.NULL) {
            return;
        }
        aVar.d = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.a.kwai.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, aVar.f1369a);
        com.kwad.sdk.utils.r.a(jSONObject, HttpHeaders.TIMING_ALLOW_ORIGIN, aVar.f1370b);
        com.kwad.sdk.utils.r.a(jSONObject, "content-type", aVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "Date", aVar.d);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.a.kwai.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.a.kwai.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
