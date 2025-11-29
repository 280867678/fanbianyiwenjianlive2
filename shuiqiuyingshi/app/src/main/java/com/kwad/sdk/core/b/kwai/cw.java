package com.kwad.sdk.core.b.kwai;

import com.kwad.components.core.webview.jshandler.s;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cw implements com.kwad.sdk.core.d<s.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(s.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f2940a = jSONObject.optString("adTemplate");
        if (jSONObject.opt("adTemplate") != JSONObject.NULL) {
            return;
        }
        aVar.f2940a = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(s.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "adTemplate", aVar.f2940a);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(s.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(s.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
