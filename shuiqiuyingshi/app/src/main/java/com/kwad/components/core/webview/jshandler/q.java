package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2925a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f2926b;
    private final b c;

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2931a;

        /* renamed from: b  reason: collision with root package name */
        public String f2932b;
        public int c;
        public com.kwad.sdk.core.webview.a.a.c d;
    }

    /* loaded from: classes6.dex */
    public interface b {
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "clickAction";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        final com.kwad.components.core.c.a.b bVar;
        final a aVar = new a();
        final AdTemplate adTemplate = new AdTemplate();
        try {
            aVar.parseJson(new JSONObject(str));
            adTemplate.parseJson(new JSONObject(aVar.f2932b));
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        if (!com.kwad.sdk.core.response.a.d.a(adTemplate)) {
            return;
        }
        if (this.f2925a.f != null) {
            bVar = (com.kwad.components.core.c.a.b) this.f2925a.f.a(com.kwad.sdk.core.response.a.d.i(adTemplate).downloadId);
        } else {
            bVar = null;
        }
        if (this.f2925a.g) {
            this.f2926b.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.q.1
                @Override // java.lang.Runnable
                public final void run() {
                    u.b bVar2 = new u.b();
                    bVar2.j = aVar.d.f3522b;
                    com.kwad.components.core.c.a.a.a(new a.C0278a(q.this.f2925a.d.getContext()).a(adTemplate).a(bVar).a(aVar.c).a(true).a(bVar2).c(true).a(new a.b() { // from class: com.kwad.components.core.webview.jshandler.q.1.1
                        @Override // com.kwad.components.core.c.a.a.b
                        public final void a() {
                        }
                    }));
                }
            });
        } else if (this.c != null) {
            this.f2926b.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.q.2
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
        cVar.a(null);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2926b.removeCallbacksAndMessages(null);
    }
}
