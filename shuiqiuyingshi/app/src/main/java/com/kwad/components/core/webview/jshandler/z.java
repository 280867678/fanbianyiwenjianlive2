package com.kwad.components.core.webview.jshandler;

import androidx.core.app.NotificationCompat;
import com.kwad.sdk.api.KsAppDownloadListener;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a */
    private final com.kwad.sdk.core.webview.b f2963a;

    /* renamed from: b */
    private final com.kwad.components.core.c.a.b f2964b;
    private com.kwad.sdk.core.webview.kwai.c c;
    private KsAppDownloadListener d;

    /* loaded from: classes6.dex */
    public static final class a implements com.kwad.sdk.core.b {

        /* renamed from: a */
        public float f2966a;

        /* renamed from: b */
        public int f2967b;
        public long c;
        public long d;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_PROGRESS, this.f2966a);
            com.kwad.sdk.utils.r.a(jSONObject, NotificationCompat.CATEGORY_STATUS, this.f2967b);
            com.kwad.sdk.utils.r.a(jSONObject, "totalBytes", this.c);
            com.kwad.sdk.utils.r.a(jSONObject, "creativeId", this.d);
            return jSONObject;
        }
    }

    public z(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.c.a.b bVar2) {
        this.f2963a = bVar;
        this.f2964b = bVar2;
    }

    public void a(int i, float f) {
        if (this.c != null) {
            a aVar = new a();
            aVar.f2966a = f;
            aVar.f2967b = i;
            aVar.c = com.kwad.sdk.core.response.a.d.i(this.f2963a.a()).totalBytes;
            this.c.a(aVar);
        }
    }

    private KsAppDownloadListener c() {
        return new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.core.webview.jshandler.z.1
            {
                z.this = this;
            }

            @Override // com.kwad.sdk.core.download.kwai.a
            public final void a(int i) {
                z.this.a(3, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                z.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                z.this.a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                z.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                z.this.a(6, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                z.this.a(2, (i * 1.0f) / 100.0f);
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerProgressListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2963a.c()) {
            cVar.a(-1, "native photo is null");
            return;
        }
        this.c = cVar;
        com.kwad.components.core.c.a.b bVar = this.f2964b;
        if (bVar == null) {
            return;
        }
        KsAppDownloadListener ksAppDownloadListener = this.d;
        if (ksAppDownloadListener != null) {
            bVar.c(ksAppDownloadListener);
            return;
        }
        KsAppDownloadListener c = c();
        this.d = c;
        this.f2964b.a(c);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        KsAppDownloadListener ksAppDownloadListener;
        this.c = null;
        com.kwad.components.core.c.a.b bVar = this.f2964b;
        if (bVar == null || (ksAppDownloadListener = this.d) == null) {
            return;
        }
        bVar.b(ksAppDownloadListener);
        this.d = null;
    }
}
