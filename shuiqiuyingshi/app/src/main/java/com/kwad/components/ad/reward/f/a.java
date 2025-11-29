package com.kwad.components.ad.reward.f;

import com.kwad.components.core.webview.b.kwai.d;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private int f1907a;

    public a(int i) {
        this.f1907a = i;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getCloseDelaySeconds";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        d dVar = new d();
        dVar.f2800a = this.f1907a;
        cVar.a(dVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
