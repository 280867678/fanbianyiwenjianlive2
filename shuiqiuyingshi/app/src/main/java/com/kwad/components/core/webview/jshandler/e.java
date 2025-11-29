package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import org.eclipse.jetty.http.HttpHeaderValues;

/* loaded from: classes6.dex */
public final class e implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private Handler f2868a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.sdk.core.webview.a.kwai.b f2869b;
    private com.kwad.sdk.core.webview.kwai.c c;

    public e(com.kwad.sdk.core.webview.a.kwai.b bVar) {
        this.f2869b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.kwad.sdk.core.webview.a.kwai.b bVar = this.f2869b;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return HttpHeaderValues.CLOSE;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.c = cVar;
        this.f2868a.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.e.1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.c();
                if (e.this.c != null) {
                    e.this.c.a(null);
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2869b = null;
        this.c = null;
        this.f2868a.removeCallbacksAndMessages(null);
    }
}
