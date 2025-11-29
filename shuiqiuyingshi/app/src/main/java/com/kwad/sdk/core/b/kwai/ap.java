package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ap implements com.kwad.sdk.core.d<com.kwad.sdk.core.webview.a.a.b> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.webview.a.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.f3519a = jSONObject.optDouble("x");
        bVar.f3520b = jSONObject.optDouble("y");
        bVar.c = jSONObject.optInt("width");
        bVar.d = jSONObject.optInt("height");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.webview.a.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "x", bVar.f3519a);
        com.kwad.sdk.utils.r.a(jSONObject, "y", bVar.f3520b);
        com.kwad.sdk.utils.r.a(jSONObject, "width", bVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "height", bVar.d);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.webview.a.a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.webview.a.a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }
}
