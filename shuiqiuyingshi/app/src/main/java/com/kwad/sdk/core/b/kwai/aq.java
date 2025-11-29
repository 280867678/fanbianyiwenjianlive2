package com.kwad.sdk.core.b.kwai;

import com.kwad.sdk.core.report.u;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class aq implements com.kwad.sdk.core.d<u.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(u.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f3404a = jSONObject.optString("template_id");
        if (jSONObject.opt("template_id") == JSONObject.NULL) {
            aVar.f3404a = "";
        }
        aVar.c = jSONObject.optString("template_show_type");
        if (jSONObject.opt("template_show_type") != JSONObject.NULL) {
            return;
        }
        aVar.c = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(u.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "template_id", aVar.f3404a);
        com.kwad.sdk.utils.r.a(jSONObject, "template_show_type", aVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(u.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(u.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
