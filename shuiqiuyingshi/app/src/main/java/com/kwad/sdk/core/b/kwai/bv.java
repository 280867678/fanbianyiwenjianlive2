package com.kwad.sdk.core.b.kwai;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.kwad.sdk.core.report.a;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class bv implements com.kwad.sdk.core.d<a.C0315a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.C0315a c0315a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0315a.f3361a = jSONObject.optInt(PluginConstants.KEY_ERROR_CODE);
        c0315a.f3362b = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
        if (jSONObject.opt(NotificationCompat.CATEGORY_MESSAGE) != JSONObject.NULL) {
            return;
        }
        c0315a.f3362b = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0315a c0315a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, PluginConstants.KEY_ERROR_CODE, c0315a.f3361a);
        com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_MESSAGE, c0315a.f3362b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0315a c0315a, JSONObject jSONObject) {
        a2(c0315a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0315a c0315a, JSONObject jSONObject) {
        return b2(c0315a, jSONObject);
    }
}
