package com.kwad.sdk.core.b.kwai;

import androidx.core.app.NotificationCompat;
import com.kwad.components.core.webview.jshandler.s;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class cx implements com.kwad.sdk.core.d<s.b> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(s.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.f2941a = jSONObject.optDouble(NotificationCompat.CATEGORY_PROGRESS);
        bVar.f2942b = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        bVar.c = jSONObject.optLong("totalBytes");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(s.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_PROGRESS, bVar.f2941a);
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_STATUS, bVar.f2942b);
        com.kwad.sdk.utils.r.a(jSONObject, "totalBytes", bVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(s.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(s.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }
}
