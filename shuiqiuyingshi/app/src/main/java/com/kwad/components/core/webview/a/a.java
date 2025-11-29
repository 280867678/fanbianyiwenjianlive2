package com.kwad.components.core.webview.a;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.bd;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private WebView f2778a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2779b;
    private com.kwad.sdk.core.webview.b c;
    private KsAppDownloadListener d;
    private boolean e;
    private com.kwad.components.core.c.a.b f;
    private int g = -100;
    private int h = 0;

    /* renamed from: com.kwad.components.core.webview.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0290a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f2783a;

        /* renamed from: b  reason: collision with root package name */
        public String f2784b;
    }

    /* loaded from: classes6.dex */
    public static final class b extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2785a;

        /* renamed from: b  reason: collision with root package name */
        public int f2786b;
    }

    public a(WebView webView, com.kwad.sdk.core.webview.b bVar) {
        this.f2778a = webView;
        this.f2779b = bVar.a();
        this.c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        this.h = i2;
        if (this.g != i) {
            this.g = i;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            c("onDownLoadStatusCallback", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            C0290a c0290a = new C0290a();
            c0290a.parseJson(new JSONObject(str));
            if (b(c0290a.f2783a, c0290a.f2784b)) {
                return;
            }
            if (this.f == null) {
                a(c0290a.f2783a, c0290a.f2784b);
            }
            if (this.f.f()) {
                return;
            }
            this.f.c(this.d);
            this.f.a(new a.C0278a(this.c.e.getContext()).a(true).b(false).a(this.f2779b).d(false));
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    private synchronized void a(String str, String str2) {
        this.f = new com.kwad.components.core.c.a.b(this.f2779b, null, str, str2);
        if (this.d == null) {
            KsAppDownloadListener b2 = b();
            this.d = b2;
            this.f.a(b2);
        }
    }

    private KsAppDownloadListener b() {
        return new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.core.webview.a.a.2
            @Override // com.kwad.sdk.core.download.kwai.a
            public final void a(int i) {
                a.this.a(4, i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                a.this.a(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                a.this.a(8, 100);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                a.this.a(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                a.this.a(12, 100);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (i == 0) {
                    a.this.a(1, 0);
                } else {
                    a.this.a(2, i);
                }
            }
        };
    }

    private static boolean b(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2);
    }

    private void c(String str, String str2) {
        WebView webView;
        if (!this.e && !TextUtils.isEmpty(str) && (webView = this.f2778a) != null) {
            bd.a(webView, str, str2);
        }
    }

    public final void a() {
        this.e = true;
        com.kwad.components.core.c.a.b bVar = this.f;
        if (bVar != null) {
            bVar.b(this.d);
        }
    }

    @JavascriptInterface
    public final int getDownLoadStatus(String str, String str2) {
        if (b(str, str2)) {
            return 0;
        }
        if (this.f == null) {
            a(str, str2);
        }
        return this.f.a();
    }

    @JavascriptInterface
    public final int getProgress(String str, String str2) {
        if (b(str, str2)) {
            return 0;
        }
        if (this.f == null) {
            a(str, str2);
        }
        return this.h;
    }

    @JavascriptInterface
    public final void handleAdClick(final String str) {
        az.a(new Runnable() { // from class: com.kwad.components.core.webview.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(str);
            }
        });
    }
}
