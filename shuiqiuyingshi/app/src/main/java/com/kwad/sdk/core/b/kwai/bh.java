package com.kwad.sdk.core.b.kwai;

import com.kwad.components.core.webview.jshandler.q;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class bh implements com.kwad.sdk.core.d<q.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(q.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f2931a = jSONObject.optBoolean("clickActionButton");
        aVar.f2932b = jSONObject.optString("adTemplate");
        if (jSONObject.opt("adTemplate") == JSONObject.NULL) {
            aVar.f2932b = "";
        }
        aVar.c = jSONObject.optInt("area");
        aVar.d = new com.kwad.sdk.core.webview.a.a.c();
        aVar.d.parseJson(jSONObject.optJSONObject("logParam"));
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(q.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "clickActionButton", aVar.f2931a);
        com.kwad.sdk.utils.r.a(jSONObject, "adTemplate", aVar.f2932b);
        com.kwad.sdk.utils.r.a(jSONObject, "area", aVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "logParam", aVar.d);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(q.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(q.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
