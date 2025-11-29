package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class ae implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    protected Context f2853a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2854b;
    private a c;

    /* loaded from: classes6.dex */
    public interface a {
        boolean j_();
    }

    public ae(Context context, AdTemplate adTemplate) {
        this.f2853a = context;
        this.f2854b = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "showPlayable";
    }

    public final void a(a aVar) {
        this.c = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        a aVar = this.c;
        boolean j_ = aVar != null ? aVar.j_() : true;
        com.kwad.sdk.core.d.b.a("WebShowPlayableHandler", "handleJsCall launch AdPlayableActivityProxy : " + j_);
        if (j_) {
            com.kwad.components.core.page.a.a(this.f2853a, this.f2854b);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
