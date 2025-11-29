package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class y implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final a f2960a;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public y(a aVar) {
        this.f2960a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerMotionListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, final com.kwad.sdk.core.webview.kwai.c cVar) {
        az.a(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.y.1
            @Override // java.lang.Runnable
            public final void run() {
                if (y.this.f2960a != null) {
                    y.this.f2960a.a();
                }
                cVar.a(null);
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
