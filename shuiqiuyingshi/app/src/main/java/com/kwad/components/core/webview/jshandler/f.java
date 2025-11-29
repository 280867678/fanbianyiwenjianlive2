package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import com.kwad.components.core.c.a.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2871a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f2872b;
    private boolean c;
    private final com.kwad.components.core.c.a.b d;
    private com.kwad.sdk.core.webview.a.kwai.a e;

    public f(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.c.a.b bVar2, com.kwad.sdk.core.webview.a.kwai.a aVar) {
        this(bVar, bVar2, aVar, false);
    }

    public f(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.c.a.b bVar2, com.kwad.sdk.core.webview.a.kwai.a aVar, boolean z) {
        this.c = false;
        this.c = z;
        this.f2872b = new Handler(Looper.getMainLooper());
        this.f2871a = bVar;
        this.d = bVar2;
        if (bVar2 != null) {
            bVar2.a(1);
        }
        this.e = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "convert";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        Handler handler;
        Runnable runnable;
        if (this.f2871a.c()) {
            cVar.a(-1, "native adTemplate is null");
            return;
        }
        final com.kwad.sdk.core.webview.a.a.a aVar = new com.kwad.sdk.core.webview.a.a.a();
        try {
            aVar.parseJson(new JSONObject(str));
            aVar.f3515a = true;
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        if (!this.f2871a.g) {
            if (this.e != null) {
                handler = this.f2872b;
                runnable = new Runnable() { // from class: com.kwad.components.core.webview.jshandler.f.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (f.this.e != null) {
                            f.this.e.a(aVar);
                        }
                    }
                };
            }
            cVar.a(null);
        }
        handler = this.f2872b;
        runnable = new Runnable() { // from class: com.kwad.components.core.webview.jshandler.f.1
            @Override // java.lang.Runnable
            public final void run() {
                if (f.this.f2871a.h || aVar.f3516b) {
                    com.kwad.components.core.c.a.a.a(f.this.f2871a.d.getContext(), f.this.f2871a.a(), new a.b() { // from class: com.kwad.components.core.webview.jshandler.f.1.1
                        @Override // com.kwad.components.core.c.a.a.b
                        public final void a() {
                            if (f.this.e != null) {
                                f.this.e.a(aVar);
                            }
                        }
                    }, f.this.d, aVar.f3516b, f.this.c);
                }
            }
        };
        handler.post(runnable);
        cVar.a(null);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2872b.removeCallbacksAndMessages(null);
        this.e = null;
    }
}
