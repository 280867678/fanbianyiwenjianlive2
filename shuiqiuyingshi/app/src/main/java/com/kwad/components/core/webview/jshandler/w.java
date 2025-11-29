package com.kwad.components.core.webview.jshandler;

/* loaded from: classes6.dex */
public final class w implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2957a;

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerDeeplinkListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2957a = cVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2957a = null;
    }

    public final void c() {
        com.kwad.sdk.core.webview.kwai.c cVar = this.f2957a;
        if (cVar != null) {
            cVar.a(null);
        }
    }

    public final void d() {
        com.kwad.sdk.core.webview.kwai.c cVar = this.f2957a;
        if (cVar != null) {
            cVar.a(-1, "deep link error");
        }
    }
}
