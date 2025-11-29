package com.kwad.components.core.webview.jshandler;

import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class r implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private List<c> f2933a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.core.download.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        private c f2934a;

        public a(c cVar) {
            this.f2934a = cVar;
        }

        @Override // com.kwad.sdk.core.download.kwai.a
        public final void a(int i) {
            r.b(this.f2934a, 3, (i * 1.0f) / 100.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            r.b(this.f2934a, 1, 0.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            r.b(this.f2934a, 5, 1.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            r.b(this.f2934a, 1, 0.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            r.b(this.f2934a, 6, 1.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            r.b(this.f2934a, 2, (i * 1.0f) / 100.0f);
        }
    }

    /* loaded from: classes6.dex */
    public static class b extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public long f2935a = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private com.kwad.sdk.core.webview.kwai.c f2936a;

        /* renamed from: b  reason: collision with root package name */
        private com.kwad.components.core.c.a.b f2937b;
        private AdTemplate c;
        private a d;

        public c(com.kwad.components.core.c.a.b bVar, AdTemplate adTemplate) {
            this.f2937b = bVar;
            this.c = adTemplate;
        }

        public final void a() {
            a aVar;
            com.kwad.components.core.c.a.b bVar = this.f2937b;
            if (bVar == null || (aVar = this.d) == null) {
                return;
            }
            bVar.b(aVar);
        }

        public final void a(a aVar) {
            this.f2937b.a(aVar);
            this.d = aVar;
        }

        public final long b() {
            AdTemplate adTemplate = this.c;
            if (adTemplate == null) {
                return -1L;
            }
            return com.kwad.sdk.core.response.a.d.t(adTemplate);
        }
    }

    public r(List<AdTemplate> list, List<com.kwad.components.core.c.a.b> list2) {
        if (list == null || list2 == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.f2933a.add(new c(list2.get(i), list.get(i)));
        }
    }

    private c a(long j) {
        if (j == -1) {
            return null;
        }
        for (c cVar : this.f2933a) {
            if (cVar.b() == j) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(c cVar, int i, float f) {
        if (cVar == null || cVar.f2936a == null) {
            return;
        }
        com.kwad.sdk.core.d.b.a("MultiProgressListener", "notifyDownloadProgress: " + cVar.f2936a + f);
        com.kwad.sdk.core.webview.kwai.c cVar2 = cVar.f2936a;
        z.a aVar = new z.a();
        aVar.f2966a = f;
        aVar.f2967b = i;
        aVar.d = cVar.b();
        aVar.c = com.kwad.sdk.core.response.a.d.i(cVar.c).totalBytes;
        cVar2.a(aVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerMultiProgressListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                b bVar = new b();
                bVar.parseJson(jSONObject);
                c a2 = a(bVar.f2935a);
                if (a2 == null) {
                    return;
                }
                a2.f2936a = cVar;
                a2.a(new a(a2));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        for (c cVar : this.f2933a) {
            cVar.a();
        }
    }
}
