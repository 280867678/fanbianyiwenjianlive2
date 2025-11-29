package com.kwad.components.core.webview.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2832a;

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.components.core.webview.b.kwai.h hVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "updateVideoMuteState";
    }

    public final void a(a aVar) {
        this.f2832a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2832a != null) {
            com.kwad.components.core.webview.b.kwai.h hVar = new com.kwad.components.core.webview.b.kwai.h();
            try {
                hVar.parseJson(new JSONObject(str));
                this.f2832a.a(hVar);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2832a = null;
    }
}
