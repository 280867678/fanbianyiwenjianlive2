package com.kwad.components.core.webview.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2794a;

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.components.core.webview.b.kwai.l lVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "clickCall";
    }

    public final void a(a aVar) {
        this.f2794a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        com.kwad.components.core.webview.b.kwai.l lVar = new com.kwad.components.core.webview.b.kwai.l();
        try {
            lVar.parseJson(new JSONObject(str));
            a aVar = this.f2794a;
            if (aVar == null) {
                return;
            }
            aVar.a(lVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2794a = null;
    }
}
