package com.kwad.sdk.core.b.kwai;

import com.kwad.components.core.webview.a.a;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class bn implements com.kwad.sdk.core.d<a.C0290a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.C0290a c0290a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0290a.f2783a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (jSONObject.opt(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL) == JSONObject.NULL) {
            c0290a.f2783a = "";
        }
        c0290a.f2784b = jSONObject.optString("packageName");
        if (jSONObject.opt("packageName") != JSONObject.NULL) {
            return;
        }
        c0290a.f2784b = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0290a c0290a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, c0290a.f2783a);
        com.kwad.sdk.utils.r.a(jSONObject, "packageName", c0290a.f2784b);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0290a c0290a, JSONObject jSONObject) {
        a2(c0290a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0290a c0290a, JSONObject jSONObject) {
        return b2(c0290a, jSONObject);
    }
}
