package com.kwad.sdk.core.b.kwai;

import androidx.core.app.NotificationCompat;
import com.kwad.components.core.webview.jshandler.u;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ds implements com.kwad.sdk.core.d<u.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(u.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f2948a = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        aVar.f2949b = jSONObject.optString("errorMsg");
        if (jSONObject.opt("errorMsg") != JSONObject.NULL) {
            return;
        }
        aVar.f2949b = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(u.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_STATUS, aVar.f2948a);
        com.kwad.sdk.utils.r.a(jSONObject, "errorMsg", aVar.f2949b);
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
