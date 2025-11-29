package com.kwad.sdk.core.b.kwai;

import com.kwad.components.ad.f.kwai.kwai.a;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class fl implements com.kwad.sdk.core.d<a.C0232a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.C0232a c0232a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0232a.f1513a = jSONObject.optInt("timerName");
        c0232a.f1514b = jSONObject.optInt("time");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0232a c0232a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "timerName", c0232a.f1513a);
        com.kwad.sdk.utils.r.a(jSONObject, "time", c0232a.f1514b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0232a c0232a, JSONObject jSONObject) {
        a2(c0232a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0232a c0232a, JSONObject jSONObject) {
        return b2(c0232a, jSONObject);
    }
}
