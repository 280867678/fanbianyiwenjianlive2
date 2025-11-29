package com.kwad.sdk.core.webview.request;

import android.os.Handler;
import android.os.Looper;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.m;
import com.kwad.sdk.core.webview.a.b;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    private static final Handler f3537a = new Handler(Looper.getMainLooper());

    /* loaded from: classes6.dex */
    public interface a {
        void a(int i, String str);

        void a(WebCardGetDataResponse webCardGetDataResponse);
    }

    public final void a(final b.a aVar, final a aVar2) {
        new l<com.kwad.sdk.core.webview.request.a, WebCardGetDataResponse>() { // from class: com.kwad.sdk.core.webview.request.b.1
            {
                b.this = this;
            }

            private static WebCardGetDataResponse a(String str) {
                JSONObject jSONObject = new JSONObject(str);
                WebCardGetDataResponse webCardGetDataResponse = new WebCardGetDataResponse();
                webCardGetDataResponse.parseJson(jSONObject);
                return webCardGetDataResponse;
            }

            @Override // com.kwad.sdk.core.network.a
            /* renamed from: a */
            public com.kwad.sdk.core.webview.request.a mo2341createRequest() {
                return new com.kwad.sdk.core.webview.request.a(aVar.f3525a, aVar.f3526b, aVar.c);
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final /* synthetic */ WebCardGetDataResponse mo2342parseData(String str) {
                return a(str);
            }
        }.request(new m<com.kwad.sdk.core.webview.request.a, WebCardGetDataResponse>() { // from class: com.kwad.sdk.core.webview.request.b.2
            {
                b.this = this;
            }

            private void a(final int i, final String str) {
                com.kwad.sdk.core.d.b.a("WebCardGetDataRequestManager", "onError errorCode=" + i + " errorMsg=" + str);
                b.f3537a.post(new Runnable() { // from class: com.kwad.sdk.core.webview.request.b.2.3
                    {
                        AnonymousClass2.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kwad.sdk.core.d.b.a("WebCardGetDataRequestManager", "load onError:" + String.format("code:%s__msg:%s", Integer.valueOf(i), str));
                        aVar2.a(i, str);
                    }
                });
            }

            private void a(final WebCardGetDataResponse webCardGetDataResponse) {
                com.kwad.sdk.core.d.b.a("WebCardGetDataRequestManager", "onSuccess");
                b.f3537a.post(new Runnable() { // from class: com.kwad.sdk.core.webview.request.b.2.2
                    {
                        AnonymousClass2.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar2.a(webCardGetDataResponse);
                    }
                });
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            /* renamed from: a */
            public void onStartRequest(com.kwad.sdk.core.webview.request.a aVar3) {
                super.onStartRequest(aVar3);
                com.kwad.sdk.core.d.b.a("WebCardGetDataRequestManager", "onStartRequest");
                b.f3537a.post(new Runnable() { // from class: com.kwad.sdk.core.webview.request.b.2.1
                    {
                        AnonymousClass2.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onError(g gVar, int i, String str) {
                a(i, str);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(g gVar, BaseResultData baseResultData) {
                a((WebCardGetDataResponse) baseResultData);
            }
        });
    }
}
