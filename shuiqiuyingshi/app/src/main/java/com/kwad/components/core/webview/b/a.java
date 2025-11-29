package com.kwad.components.core.webview.b;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private AbstractC0291a f2791a;

    /* renamed from: com.kwad.components.core.webview.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0291a {
        void a();
    }

    public a(AbstractC0291a abstractC0291a) {
        this.f2791a = abstractC0291a;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "cardImpression";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        AbstractC0291a abstractC0291a = this.f2791a;
        if (abstractC0291a != null) {
            abstractC0291a.a();
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
