package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ft implements com.kwad.sdk.core.d<com.kwad.components.core.webview.b.kwai.q> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.b.kwai.q qVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        qVar.f2818a = jSONObject.optInt("currentTime");
        qVar.f2819b = jSONObject.optBoolean("failed");
        qVar.c = jSONObject.optBoolean("finished");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.b.kwai.q qVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "currentTime", qVar.f2818a);
        com.kwad.sdk.utils.r.a(jSONObject, "failed", qVar.f2819b);
        com.kwad.sdk.utils.r.a(jSONObject, "finished", qVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.b.kwai.q qVar, JSONObject jSONObject) {
        a2(qVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.b.kwai.q qVar, JSONObject jSONObject) {
        return b2(qVar, jSONObject);
    }
}
