package com.kwad.sdk.core.webview.a;

import com.kwad.sdk.core.webview.kwai.c;
import com.kwad.sdk.core.webview.request.WebCardGetDataResponse;
import com.kwad.sdk.core.webview.request.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private c f3523a;

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        public String f3525a;

        /* renamed from: b  reason: collision with root package name */
        public String f3526b;
        public String c;
    }

    private void a(a aVar) {
        new com.kwad.sdk.core.webview.request.b().a(aVar, new b.a() { // from class: com.kwad.sdk.core.webview.a.b.1
            @Override // com.kwad.sdk.core.webview.request.b.a
            public final void a(int i, String str) {
                if (b.this.f3523a != null) {
                    b.this.f3523a.a(i, str);
                }
            }

            @Override // com.kwad.sdk.core.webview.request.b.a
            public final void a(WebCardGetDataResponse webCardGetDataResponse) {
                if (b.this.f3523a != null) {
                    b.this.f3523a.a(webCardGetDataResponse);
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "requestData";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, c cVar) {
        this.f3523a = cVar;
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
            a(aVar);
        } catch (JSONException e) {
            c cVar2 = this.f3523a;
            if (cVar2 != null) {
                cVar2.a(-1, "data parse json error.");
            }
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f3523a = null;
    }
}
