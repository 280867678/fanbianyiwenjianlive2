package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d implements com.kwad.sdk.core.d<com.kwad.sdk.core.webview.a.a.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.webview.a.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f3516b = jSONObject.optBoolean("clickActionButton");
        aVar.c = jSONObject.optInt("area");
        aVar.d = new com.kwad.sdk.core.webview.a.a.c();
        aVar.d.parseJson(jSONObject.optJSONObject("logParam"));
        aVar.e = jSONObject.optBoolean("needReport", new Boolean("true").booleanValue());
        aVar.f = jSONObject.optLong("creativeId", new Long("-1").longValue());
        aVar.g = jSONObject.optInt("adStyle", new Integer("-1").intValue());
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.webview.a.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "clickActionButton", aVar.f3516b);
        com.kwad.sdk.utils.r.a(jSONObject, "area", aVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "logParam", aVar.d);
        com.kwad.sdk.utils.r.a(jSONObject, "needReport", aVar.e);
        com.kwad.sdk.utils.r.a(jSONObject, "creativeId", aVar.f);
        com.kwad.sdk.utils.r.a(jSONObject, "adStyle", aVar.g);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.webview.a.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.webview.a.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
