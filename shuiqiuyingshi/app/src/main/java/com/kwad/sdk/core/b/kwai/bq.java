package com.kwad.sdk.core.b.kwai;

import androidx.core.app.NotificationCompat;
import com.kwad.components.core.webview.a.a;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class bq implements com.kwad.sdk.core.d<a.b> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.f2785a = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        bVar.f2786b = jSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS);
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_STATUS, bVar.f2785a);
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_PROGRESS, bVar.f2786b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }
}
