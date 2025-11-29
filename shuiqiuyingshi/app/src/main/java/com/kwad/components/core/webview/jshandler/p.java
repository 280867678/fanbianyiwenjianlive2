package com.kwad.components.core.webview.jshandler;

import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.core.webview.b f2921a;

    /* renamed from: b  reason: collision with root package name */
    private int f2922b = 0;
    private a c;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes6.dex */
    public static final class b implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        private int f2923a;

        /* renamed from: b  reason: collision with root package name */
        private String f2924b;
        private AdTemplate c;
        private int d;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f2923a = jSONObject.optInt("actionType");
            this.d = jSONObject.optInt("refreshType");
            this.f2924b = jSONObject.optString("payload");
            try {
                String string = jSONObject.getString("adTemplate");
                if (this.c == null) {
                    this.c = new AdTemplate();
                }
                this.c.parseJson(new JSONObject(string));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.r.a(jSONObject, "actionType", this.f2923a);
            com.kwad.sdk.utils.r.a(jSONObject, "payload", this.f2924b);
            com.kwad.sdk.utils.r.a(jSONObject, "refreshType", this.d);
            com.kwad.sdk.utils.r.a(jSONObject, "adTemplate", this.c);
            return jSONObject;
        }
    }

    public p(com.kwad.sdk.core.webview.b bVar) {
        this.f2921a = bVar;
    }

    private void a(b bVar) {
        com.kwad.sdk.core.d.b.a("WebCardLogHandler", "handleH5Log actionType actionType" + bVar.f2923a);
        if (bVar.f2923a == 1) {
            com.kwad.sdk.core.report.f a2 = new com.kwad.sdk.core.report.f().a(bVar.f2924b);
            a aVar = this.c;
            if (aVar != null) {
                aVar.a();
            }
            if (bVar.c == null) {
                com.kwad.components.core.l.c.a().a(this.f2921a.a(), null, a2);
                return;
            }
            a2.d(this.f2922b);
            com.kwad.components.core.l.c.a().a(bVar.c, null, a2);
        } else if (bVar.f2923a != 2) {
            if (bVar.f2923a == 12006) {
                com.kwad.components.core.i.a.a().a(b(bVar), bVar.d, this.f2922b);
            } else {
                com.kwad.sdk.core.report.a.a(b(bVar), bVar.f2923a, this.f2921a.c, bVar.f2924b);
            }
        } else {
            com.kwad.sdk.widget.e eVar = this.f2921a.f3528b;
            com.kwad.sdk.core.report.f a3 = new com.kwad.sdk.core.report.f().d(this.f2922b).a(bVar.f2924b);
            if (eVar != null) {
                a3.a(eVar.getTouchCoords());
            }
            com.kwad.sdk.core.report.a.a(b(bVar), a3, this.f2921a.c);
        }
    }

    private AdTemplate b(b bVar) {
        return bVar.c != null ? bVar.c : this.f2921a.a();
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "log";
    }

    public final void a(a aVar) {
        this.c = aVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        if (this.f2921a.c()) {
            cVar.a(-1, "native adTemplate is null");
        }
        try {
            b bVar = new b();
            bVar.parseJson(new JSONObject(str));
            a(bVar);
            cVar.a(null);
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
            cVar.a(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
