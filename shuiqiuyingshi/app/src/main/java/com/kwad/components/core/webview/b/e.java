package com.kwad.components.core.webview.b;

/* loaded from: classes6.dex */
public final class e implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2795a;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "clickGift";
    }

    public final void a(a aVar) {
        this.f2795a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        a aVar = this.f2795a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2795a = null;
    }
}
