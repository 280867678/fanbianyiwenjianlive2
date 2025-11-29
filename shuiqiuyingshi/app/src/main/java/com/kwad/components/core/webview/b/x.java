package com.kwad.components.core.webview.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2831a;

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.components.core.webview.b.kwai.p pVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "skipVideo";
    }

    public final void a(a aVar) {
        this.f2831a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2831a != null) {
            com.kwad.components.core.webview.b.kwai.p pVar = new com.kwad.components.core.webview.b.kwai.p();
            try {
                try {
                    pVar.parseJson(new JSONObject(str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } finally {
                this.f2831a.a(pVar);
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2831a = null;
    }
}
