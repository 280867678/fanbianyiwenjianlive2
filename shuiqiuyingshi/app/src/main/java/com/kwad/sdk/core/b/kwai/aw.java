package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class aw implements com.kwad.sdk.core.d<com.kwad.components.core.webview.b.kwai.e> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.b.kwai.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        eVar.f2801a = jSONObject.optString("payload");
        if (jSONObject.opt("payload") == JSONObject.NULL) {
            eVar.f2801a = "";
        }
        eVar.f2802b = jSONObject.optInt("actionType");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.b.kwai.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "payload", eVar.f2801a);
        com.kwad.sdk.utils.r.a(jSONObject, "actionType", eVar.f2802b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.b.kwai.e eVar, JSONObject jSONObject) {
        a2(eVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.b.kwai.e eVar, JSONObject jSONObject) {
        return b2(eVar, jSONObject);
    }
}
