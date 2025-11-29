package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class dd implements com.kwad.sdk.core.d<com.kwad.sdk.core.webview.a.a.c> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.webview.a.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.f3521a = jSONObject.optInt("convertType");
        cVar.f3522b = jSONObject.optString("payload");
        if (jSONObject.opt("payload") == JSONObject.NULL) {
            cVar.f3522b = "";
        }
        cVar.c = new com.kwad.sdk.core.webview.a.a.b();
        cVar.c.parseJson(jSONObject.optJSONObject("clickInfo"));
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.webview.a.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "convertType", cVar.f3521a);
        com.kwad.sdk.utils.r.a(jSONObject, "payload", cVar.f3522b);
        com.kwad.sdk.utils.r.a(jSONObject, "clickInfo", cVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.webview.a.a.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.webview.a.a.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }
}
