package com.kwad.components.core.webview.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n implements com.kwad.sdk.core.webview.kwai.a {
    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "openURL";
    }

    public void a(com.kwad.components.core.webview.b.kwai.i iVar) {
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        com.kwad.components.core.webview.b.kwai.i iVar = new com.kwad.components.core.webview.b.kwai.i();
        try {
            iVar.parseJson(new JSONObject(str));
            a(iVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
