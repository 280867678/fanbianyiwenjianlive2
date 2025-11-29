package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class dm implements com.kwad.sdk.core.d<com.kwad.components.core.webview.a.b> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.f2787a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (jSONObject.opt(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL) == JSONObject.NULL) {
            bVar.f2787a = "";
        }
        bVar.f2788b = jSONObject.optString("title");
        if (jSONObject.opt("title") == JSONObject.NULL) {
            bVar.f2788b = "";
        }
        bVar.c = jSONObject.optString("params");
        if (jSONObject.opt("params") != JSONObject.NULL) {
            return;
        }
        bVar.c = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, bVar.f2787a);
        com.kwad.sdk.utils.r.a(jSONObject, "title", bVar.f2788b);
        com.kwad.sdk.utils.r.a(jSONObject, "params", bVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }
}
