package com.kwad.components.core.webview.jshandler;

/* loaded from: classes6.dex */
public final class j implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2897a;

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f2898a;
    }

    public j(com.kwad.sdk.core.webview.b bVar) {
        this.f2897a = bVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getKsPlayableAdData";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2897a.c()) {
            cVar.a(-1, "native adTemplate is null");
            return;
        }
        a aVar = new a();
        try {
            aVar.f2898a = this.f2897a.a().adInfoList.get(0).adStyleInfo.playableExtraData;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
        cVar.a(aVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
