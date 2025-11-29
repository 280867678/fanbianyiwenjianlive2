package com.kwad.sdk.core.b.kwai;

import androidx.core.app.NotificationCompat;
import com.kwad.components.core.webview.jshandler.aa;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class fu implements com.kwad.sdk.core.d<aa.a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(aa.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f2843a = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(aa.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_STATUS, aVar.f2843a);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(aa.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(aa.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }
}
