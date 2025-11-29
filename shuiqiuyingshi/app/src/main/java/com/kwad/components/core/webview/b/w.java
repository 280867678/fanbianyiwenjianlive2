package com.kwad.components.core.webview.b;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2830a;

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.components.core.webview.b.kwai.o oVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "showToast";
    }

    public final void a(a aVar) {
        this.f2830a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2830a != null) {
            com.kwad.components.core.webview.b.kwai.o oVar = new com.kwad.components.core.webview.b.kwai.o();
            try {
                oVar.parseJson(new JSONObject(str));
                this.f2830a.a(oVar);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2830a = null;
    }
}
