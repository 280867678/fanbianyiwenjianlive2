package com.kwad.components.core.webview;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.kwad.sdk.core.webview.kwai.c;
import com.kwad.sdk.core.webview.kwai.d;
import com.kwad.sdk.core.webview.kwai.e;
import com.kwad.sdk.core.webview.kwai.f;
import com.kwad.sdk.utils.bd;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private WebView f2774b;
    private boolean d;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, com.kwad.sdk.core.webview.kwai.a> f2773a = new ConcurrentHashMap(32);
    private com.kwad.sdk.core.webview.kwai.a c = new d();

    public a(WebView webView) {
        this.f2774b = webView;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        String str3;
        if (this.d) {
            str3 = "callJS after destroy jsInterface, " + str2;
        } else if (!TextUtils.isEmpty(str)) {
            com.kwad.sdk.core.d.b.a("KSAdJSBridge", "callJS callback:+ " + str + "--params: " + str2);
            WebView webView = this.f2774b;
            if (webView == null) {
                return;
            }
            bd.a(webView, str, str2);
            return;
        } else {
            str3 = "callJS callback is empty";
        }
        com.kwad.sdk.core.d.b.a("KSAdJSBridge", str3);
    }

    private void b() {
        a(new com.kwad.sdk.core.webview.a.a());
        a(new com.kwad.sdk.core.webview.a.b());
    }

    public final void a() {
        com.kwad.sdk.core.d.b.c("KSAdJSBridge", "destroy jsInterface");
        for (Map.Entry<String, com.kwad.sdk.core.webview.kwai.a> entry : this.f2773a.entrySet()) {
            com.kwad.sdk.core.webview.kwai.a value = entry.getValue();
            if (value != null) {
                value.b();
            }
        }
        this.d = true;
    }

    public final void a(com.kwad.sdk.core.webview.kwai.a aVar) {
        if (aVar == null || TextUtils.isEmpty(aVar.a())) {
            com.kwad.sdk.core.d.b.e("KSAdJSBridge", "handler and handler'key cannot be null");
            return;
        }
        if (this.f2773a.containsKey(aVar.a())) {
            com.kwad.sdk.core.d.b.e("KSAdJSBridge", "cannot register handler again, handler: " + aVar.a());
        }
        this.f2773a.put(aVar.a(), aVar);
    }

    @JavascriptInterface
    public final void callAdBridge(String str) {
        com.kwad.sdk.core.d.b.a("KSAdJSBridge", "callAdBridge ==" + str);
        try {
            final com.kwad.sdk.core.webview.kwai.b bVar = new com.kwad.sdk.core.webview.kwai.b();
            bVar.parseJson(new JSONObject(str));
            com.kwad.sdk.core.webview.kwai.a aVar = this.f2773a.get(bVar.f3529a);
            if (aVar == null) {
                aVar = this.c;
            }
            WebView webView = this.f2774b;
            if (webView != null && (webView instanceof KsAdWebView)) {
                KsAdWebView ksAdWebView = (KsAdWebView) webView;
                com.kwad.components.a.b.b.a(ksAdWebView.getLoadUrl(), ksAdWebView.getUniqueId(), bVar.f3529a, bVar.f3530b);
            }
            if (aVar != null) {
                aVar.a(bVar.f3530b, !TextUtils.isEmpty(bVar.c) ? new c() { // from class: com.kwad.components.core.webview.a.1
                    @Override // com.kwad.sdk.core.webview.kwai.c
                    public final void a(int i, String str2) {
                        a.this.a(bVar.c, new e(i, str2).toJson().toString());
                    }

                    @Override // com.kwad.sdk.core.webview.kwai.c
                    public final void a(com.kwad.sdk.core.b bVar2) {
                        a.this.a(bVar.c, new f(bVar2).toJson().toString());
                    }
                } : new c() { // from class: com.kwad.components.core.webview.a.2
                    @Override // com.kwad.sdk.core.webview.kwai.c
                    public final void a(int i, String str2) {
                    }

                    @Override // com.kwad.sdk.core.webview.kwai.c
                    public final void a(com.kwad.sdk.core.b bVar2) {
                    }
                });
            } else {
                com.kwad.sdk.core.d.b.e("KSAdJSBridge", "bridgeHandler is null");
            }
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
            com.kwad.sdk.core.d.b.e("KSAdJSBridge", "callAdBridge JSONException:" + e);
        }
    }
}
