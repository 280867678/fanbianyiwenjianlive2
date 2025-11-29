package com.kwad.components.core.webview.b;

import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public class p implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2825a;

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerConvertStatusListener";
    }

    public final void a(final com.kwad.sdk.core.response.kwai.a aVar) {
        if (this.f2825a != null) {
            az.a(new Runnable() { // from class: com.kwad.components.core.webview.b.p.1
                @Override // java.lang.Runnable
                public final void run() {
                    p.this.f2825a.a(aVar);
                }
            });
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2825a = cVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2825a = null;
    }
}
