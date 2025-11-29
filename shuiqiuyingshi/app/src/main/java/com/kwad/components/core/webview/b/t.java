package com.kwad.components.core.webview.b;

/* loaded from: classes6.dex */
public class t extends m {

    /* renamed from: a  reason: collision with root package name */
    private boolean f2828a = true;

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerVideoProgressListener";
    }

    public final void a(com.kwad.components.core.webview.b.kwai.q qVar) {
        com.kwad.sdk.core.d.b.a("RegisterVideoProgress", "setData enable: " + this.f2828a);
        if (qVar != null) {
            com.kwad.sdk.core.d.b.a("RegisterVideoProgress", "setData data: " + qVar.toJson());
        }
        if (this.f2828a) {
            super.a((com.kwad.sdk.core.response.kwai.a) qVar);
        }
    }

    @Override // com.kwad.components.core.webview.b.m, com.kwad.sdk.core.webview.kwai.a
    public void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        super.a(str, cVar);
    }

    public final void a(boolean z) {
        this.f2828a = false;
    }
}
