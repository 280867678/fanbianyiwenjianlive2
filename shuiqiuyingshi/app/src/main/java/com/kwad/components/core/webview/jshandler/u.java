package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private b f2944a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f2945b = new Handler(Looper.getMainLooper());
    private com.kwad.sdk.core.webview.kwai.c c;
    private String d;

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2948a;

        /* renamed from: b  reason: collision with root package name */
        public String f2949b;

        public final boolean a() {
            return this.f2948a == 1;
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(a aVar);
    }

    @Deprecated
    public u(b bVar) {
        this.f2944a = bVar;
    }

    public u(b bVar, String str) {
        this.f2944a = bVar;
        this.d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        b bVar = this.f2944a;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "pageStatus";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.c = cVar;
        try {
            final a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            this.f2945b.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.u.1
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.a(aVar);
                    if (u.this.c != null) {
                        u.this.c.a(null);
                    }
                }
            });
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.e("WebCardPageStatusHandler", "handleJsCall error: " + e);
            com.kwad.components.a.b.b.b(this.d, e.getMessage());
            cVar.a(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2944a = null;
        this.c = null;
        this.f2945b.removeCallbacksAndMessages(null);
    }
}
