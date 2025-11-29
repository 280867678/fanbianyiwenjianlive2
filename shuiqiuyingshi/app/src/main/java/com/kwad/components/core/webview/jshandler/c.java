package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private List<AdTemplate> f2857a;

    /* renamed from: b  reason: collision with root package name */
    private b f2858b;

    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public long f2859a = -1;

        /* renamed from: b  reason: collision with root package name */
        public int f2860b = -1;
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(AdTemplate adTemplate, long j);
    }

    public c(List<AdTemplate> list) {
        this.f2857a = list;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "adImpression";
    }

    public final void a(b bVar) {
        this.f2858b = bVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            long j = aVar.f2859a;
            AdTemplate a2 = com.kwad.sdk.core.response.a.d.a(this.f2857a, j, aVar.f2860b);
            b bVar = this.f2858b;
            if (bVar == null) {
                return;
            }
            bVar.a(a2, j);
        } catch (JSONException unused) {
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
