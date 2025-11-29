package com.kwad.sdk.core.b.kwai;

import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class fv implements com.kwad.sdk.core.d<WebViewLoadMsg> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(WebViewLoadMsg webViewLoadMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        webViewLoadMsg.url = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (jSONObject.opt(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL) == JSONObject.NULL) {
            webViewLoadMsg.url = "";
        }
        webViewLoadMsg.state = jSONObject.optInt("state");
        webViewLoadMsg.interval = jSONObject.optString(com.umeng.analytics.pro.am.aU);
        if (jSONObject.opt(com.umeng.analytics.pro.am.aU) == JSONObject.NULL) {
            webViewLoadMsg.interval = "";
        }
        webViewLoadMsg.failReason = jSONObject.optString("fail_reason");
        if (jSONObject.opt("fail_reason") == JSONObject.NULL) {
            webViewLoadMsg.failReason = "";
        }
        webViewLoadMsg.costTime = jSONObject.optString("cost_time");
        if (jSONObject.opt("cost_time") != JSONObject.NULL) {
            return;
        }
        webViewLoadMsg.costTime = "";
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(WebViewLoadMsg webViewLoadMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, webViewLoadMsg.url);
        com.kwad.sdk.utils.r.a(jSONObject, "state", webViewLoadMsg.state);
        com.kwad.sdk.utils.r.a(jSONObject, com.umeng.analytics.pro.am.aU, webViewLoadMsg.interval);
        com.kwad.sdk.utils.r.a(jSONObject, "fail_reason", webViewLoadMsg.failReason);
        com.kwad.sdk.utils.r.a(jSONObject, "cost_time", webViewLoadMsg.costTime);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(WebViewLoadMsg webViewLoadMsg, JSONObject jSONObject) {
        a2(webViewLoadMsg, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(WebViewLoadMsg webViewLoadMsg, JSONObject jSONObject) {
        return b2(webViewLoadMsg, jSONObject);
    }
}
