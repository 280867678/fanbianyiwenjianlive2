package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2950a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.c.a.b f2951b;
    private com.kwad.sdk.core.webview.kwai.c c;
    private KsAppDownloadListener d;
    private AdTemplate e;

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public double f2953a;

        /* renamed from: b  reason: collision with root package name */
        public int f2954b;
    }

    /* loaded from: classes6.dex */
    public static final class b extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f2955a;

        /* renamed from: b  reason: collision with root package name */
        public String f2956b;
        public String c;
        public int d;
        public long e;
        public String f;
        public String g;
        public String h;
        public String i;
    }

    public v(com.kwad.sdk.core.webview.b bVar) {
        this.f2950a = bVar;
        try {
            this.e = new AdTemplate();
            AdTemplate a2 = bVar.a();
            if (a2 == null) {
                return;
            }
            if (a2.mOriginJString != null) {
                this.e.parseJson(new JSONObject(a2.mOriginJString));
            } else {
                this.e.parseJson(a2.toJson());
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f) {
        if (this.c != null) {
            a aVar = new a();
            aVar.f2953a = f;
            aVar.f2954b = i;
            this.c.a(aVar);
        }
    }

    private static void a(AdInfo adInfo, b bVar) {
        adInfo.adBaseInfo.adOperationType = 1;
        adInfo.adBaseInfo.appPackageName = bVar.f2956b;
        adInfo.adBaseInfo.appName = bVar.f2955a;
        adInfo.adBaseInfo.appVersion = bVar.c;
        adInfo.adBaseInfo.packageSize = bVar.e;
        adInfo.adBaseInfo.appIconUrl = bVar.h;
        adInfo.adBaseInfo.appDescription = bVar.i;
        adInfo.adConversionInfo.appDownloadUrl = bVar.g;
        adInfo.downloadId = com.kwad.sdk.utils.z.a(adInfo.adConversionInfo.appDownloadUrl);
    }

    private KsAppDownloadListener c() {
        return new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.core.webview.jshandler.v.1
            @Override // com.kwad.sdk.core.download.kwai.a
            public final void a(int i) {
                v.this.a(3, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                v.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                v.this.a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                v.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                v.this.a(6, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                v.this.a(2, (i * 1.0f) / 100.0f);
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerApkStatusListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        com.kwad.components.core.c.a.b bVar;
        int i;
        AdTemplate adTemplate = this.e;
        if (adTemplate == null) {
            cVar.a(-1, "native photo is null");
            return;
        }
        if (com.kwad.sdk.core.response.a.a.I(com.kwad.sdk.core.response.a.d.i(adTemplate))) {
            if (this.f2951b == null) {
                this.f2951b = new com.kwad.components.core.c.a.b(this.e);
            }
            bVar = this.f2951b;
            i = 2;
        } else {
            AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.e);
            b bVar2 = new b();
            try {
                bVar2.parseJson(new JSONObject(str));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
            a(i2, bVar2);
            if (this.f2951b == null) {
                this.f2951b = new com.kwad.components.core.c.a.b(this.e);
            }
            bVar = this.f2951b;
            i = 1;
        }
        bVar.a(i);
        this.c = cVar;
        KsAppDownloadListener ksAppDownloadListener = this.d;
        if (ksAppDownloadListener != null) {
            this.f2951b.c(ksAppDownloadListener);
            return;
        }
        KsAppDownloadListener c = c();
        this.d = c;
        this.f2951b.a(c);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        KsAppDownloadListener ksAppDownloadListener;
        this.c = null;
        com.kwad.components.core.c.a.b bVar = this.f2951b;
        if (bVar == null || (ksAppDownloadListener = this.d) == null) {
            return;
        }
        bVar.b(ksAppDownloadListener);
        this.d = null;
    }
}
