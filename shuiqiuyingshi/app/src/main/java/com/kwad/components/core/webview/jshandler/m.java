package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2903a;

    /* renamed from: b  reason: collision with root package name */
    private final AdTemplate f2904b;
    private com.kwad.components.core.c.a.b c;
    private final Handler d = new Handler(Looper.getMainLooper());

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2907a;

        /* renamed from: b  reason: collision with root package name */
        public String f2908b;
        public String c;
        public String d;
        public int e;
        public int f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        @Deprecated
        public boolean n;
        public boolean o;
        public boolean p;
    }

    public m(com.kwad.sdk.core.webview.b bVar) {
        this.f2903a = bVar;
        AdTemplate adTemplate = new AdTemplate();
        this.f2904b = adTemplate;
        try {
            AdTemplate a2 = bVar.a();
            if (a2 == null) {
                return;
            }
            if (a2.mOriginJString != null) {
                adTemplate.parseJson(new JSONObject(a2.mOriginJString));
            } else {
                adTemplate.parseJson(a2.toJson());
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    private static void a(AdInfo adInfo, a aVar) {
        AdInfo.AdConversionInfo adConversionInfo = adInfo.adConversionInfo;
        adConversionInfo.deeplinkUrl = aVar.i;
        adConversionInfo.marketUrl = aVar.m;
        adInfo.adBaseInfo.adOperationType = aVar.f2907a;
        adInfo.adBaseInfo.appPackageName = aVar.c;
        adInfo.adBaseInfo.appName = aVar.f2908b;
        adInfo.adBaseInfo.appVersion = aVar.d;
        adInfo.adBaseInfo.packageSize = aVar.f;
        adInfo.adBaseInfo.appIconUrl = aVar.j;
        adInfo.adBaseInfo.appDescription = aVar.k;
        if (!com.kwad.sdk.core.response.a.a.I(adInfo)) {
            adInfo.adConversionInfo.h5Url = aVar.h;
            return;
        }
        adInfo.adConversionInfo.appDownloadUrl = aVar.h;
        adInfo.downloadId = com.kwad.sdk.utils.z.a(adInfo.adConversionInfo.appDownloadUrl);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "handleAdUrl";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        com.kwad.components.core.c.a.b bVar;
        int i;
        if (com.kwad.sdk.core.response.a.a.I(com.kwad.sdk.core.response.a.d.i(this.f2904b))) {
            if (this.c == null) {
                this.c = new com.kwad.components.core.c.a.b(this.f2904b);
            }
            bVar = this.c;
            i = 2;
        } else {
            AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f2904b);
            a aVar = new a();
            try {
                aVar.parseJson(new JSONObject(str));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
            a(i2, aVar);
            if (this.c == null) {
                this.c = new com.kwad.components.core.c.a.b(this.f2904b);
            }
            bVar = this.c;
            i = 1;
        }
        bVar.a(i);
        this.d.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.m.1
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.core.c.a.a.a(new a.C0278a(m.this.f2903a.d.getContext()).a(m.this.f2904b).a(m.this.c).a(new a.b() { // from class: com.kwad.components.core.webview.jshandler.m.1.1
                    @Override // com.kwad.components.core.c.a.a.b
                    public final void a() {
                    }
                }));
            }
        });
        cVar.a(null);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.d.removeCallbacksAndMessages(null);
    }
}
