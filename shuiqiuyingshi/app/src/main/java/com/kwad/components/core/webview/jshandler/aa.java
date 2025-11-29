package com.kwad.components.core.webview.jshandler;

/* loaded from: classes6.dex */
public final class aa implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2841a;

    /* renamed from: b  reason: collision with root package name */
    private a f2842b = new a();

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        public int f2843a;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerVideoListener";
    }

    public final void a(int i) {
        if (this.f2841a != null) {
            this.f2842b.f2843a = i;
            this.f2841a.a(this.f2842b);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2841a = cVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2841a = null;
    }
}
