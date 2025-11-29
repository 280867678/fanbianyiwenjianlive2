package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class ac implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2846a;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public ac(a aVar) {
        this.f2846a = aVar;
    }

    private void c() {
        if (com.kwad.components.core.c.kwai.b.a()) {
            return;
        }
        az.a(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.ac.1
            @Override // java.lang.Runnable
            public final void run() {
                if (ac.this.f2846a != null) {
                    ac.this.f2846a.a();
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "showDownloadTips";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        c();
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
