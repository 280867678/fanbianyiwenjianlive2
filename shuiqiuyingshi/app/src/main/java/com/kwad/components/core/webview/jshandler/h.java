package com.kwad.components.core.webview.jshandler;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    protected final com.kwad.sdk.core.webview.b f2881a;

    /* renamed from: b  reason: collision with root package name */
    protected b f2882b;

    /* loaded from: classes6.dex */
    public static class a implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        public int f2883a;

        /* renamed from: b  reason: collision with root package name */
        public int f2884b;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.r.a(jSONObject, "width", this.f2883a);
            com.kwad.sdk.utils.r.a(jSONObject, "height", this.f2884b);
            return jSONObject;
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(a aVar);
    }

    public h(com.kwad.sdk.core.webview.b bVar) {
        this.f2881a = bVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getContainerLimit";
    }

    public final void a(b bVar) {
        this.f2882b = bVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        a aVar = new a();
        b bVar = this.f2882b;
        if (bVar != null) {
            bVar.a(aVar);
        } else {
            aVar.f2883a = this.f2881a.d.getWidth();
            aVar.f2884b = this.f2881a.d.getHeight();
        }
        cVar.a(aVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
