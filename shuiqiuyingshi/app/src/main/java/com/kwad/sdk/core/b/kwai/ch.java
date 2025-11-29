package com.kwad.sdk.core.b.kwai;

import com.kwad.components.core.webview.jshandler.a;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cg implements com.kwad.sdk.core.d<a.C0292a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.C0292a c0292a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0292a.f2838a = jSONObject.optString("target");
        if (jSONObject.opt("target") != JSONObject.NULL) {
            return;
        }
        c0292a.f2838a = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0292a c0292a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "target", c0292a.f2838a);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0292a c0292a, JSONObject jSONObject) {
        a2(c0292a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0292a c0292a, JSONObject jSONObject) {
        return b2(c0292a, jSONObject);
    }
}
