package com.kwad.components.core.webview.b;

/* loaded from: classes6.dex */
public final class k implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.core.webview.b.kwai.g f2796a;

    public k(com.kwad.components.core.webview.b.kwai.g gVar) {
        this.f2796a = gVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getKsAdExtraData";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        com.kwad.components.core.webview.b.kwai.g gVar = this.f2796a;
        if (gVar != null) {
            cVar.a(gVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
