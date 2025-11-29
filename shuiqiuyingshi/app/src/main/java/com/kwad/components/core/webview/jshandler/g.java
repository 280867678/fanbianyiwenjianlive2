package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes6.dex */
public final class g implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2878a;

    /* renamed from: b  reason: collision with root package name */
    private a f2879b;
    private Handler c = new Handler(Looper.getMainLooper());

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public g(com.kwad.sdk.core.webview.b bVar, a aVar) {
        this.f2878a = bVar;
        this.f2879b = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "dislike";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.c.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.g.1
            @Override // java.lang.Runnable
            public final void run() {
                g.this.f2879b.a();
            }
        });
        cVar.a(null);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.c.removeCallbacksAndMessages(null);
    }
}
