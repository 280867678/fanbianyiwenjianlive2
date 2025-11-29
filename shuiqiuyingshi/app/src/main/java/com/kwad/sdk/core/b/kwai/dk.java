package com.kwad.sdk.core.b.kwai;

import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class dk implements com.kwad.sdk.core.d<com.kwad.sdk.core.network.i> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.network.i iVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        iVar.f3337a = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (jSONObject.opt(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL) == JSONObject.NULL) {
            iVar.f3337a = "";
        }
        iVar.f3338b = jSONObject.optString("host");
        if (jSONObject.opt("host") == JSONObject.NULL) {
            iVar.f3338b = "";
        }
        iVar.c = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_HTTP_CODE);
        iVar.d = jSONObject.optString("error_msg");
        if (jSONObject.opt("error_msg") == JSONObject.NULL) {
            iVar.d = "";
        }
        iVar.e = jSONObject.optString("req_type");
        if (jSONObject.opt("req_type") == JSONObject.NULL) {
            iVar.e = "";
        }
        iVar.f = jSONObject.optInt("use_ip");
        iVar.g = jSONObject.optInt("rate_reciprocal");
        iVar.h = jSONObject.optInt("rate");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.network.i iVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, iVar.f3337a);
        com.kwad.sdk.utils.r.a(jSONObject, "host", iVar.f3338b);
        com.kwad.sdk.utils.r.a(jSONObject, IjkMediaPlayer.OnNativeInvokeListener.ARG_HTTP_CODE, iVar.c);
        com.kwad.sdk.utils.r.a(jSONObject, "error_msg", iVar.d);
        com.kwad.sdk.utils.r.a(jSONObject, "req_type", iVar.e);
        com.kwad.sdk.utils.r.a(jSONObject, "use_ip", iVar.f);
        com.kwad.sdk.utils.r.a(jSONObject, "rate_reciprocal", iVar.g);
        com.kwad.sdk.utils.r.a(jSONObject, "rate", iVar.h);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.network.i iVar, JSONObject jSONObject) {
        a2(iVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.network.i iVar, JSONObject jSONObject) {
        return b2(iVar, jSONObject);
    }
}
