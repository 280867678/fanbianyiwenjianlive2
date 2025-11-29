package com.kwad.sdk.core.b.kwai;

import com.kwad.sdk.core.config.item.f;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cp implements com.kwad.sdk.core.d<f.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f3176a = jSONObject.optString("imei");
        if (jSONObject.opt("imei") == JSONObject.NULL) {
            aVar.f3176a = "";
        }
        aVar.f3177b = jSONObject.optString("oaid");
        if (jSONObject.opt("oaid") != JSONObject.NULL) {
            return;
        }
        aVar.f3177b = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "imei", aVar.f3176a);
        com.kwad.sdk.utils.r.a(jSONObject, "oaid", aVar.f3177b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(f.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(f.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
