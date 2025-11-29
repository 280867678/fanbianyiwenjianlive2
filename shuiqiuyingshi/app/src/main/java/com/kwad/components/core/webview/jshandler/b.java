package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class b implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private a f2855a;

    /* loaded from: classes6.dex */
    public interface a {
        void onPlayAgainClick();
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "showPlayAgain";
    }

    public final void a(a aVar) {
        this.f2855a = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        az.a(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.f2855a != null) {
                    b.this.f2855a.onPlayAgainClick();
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
