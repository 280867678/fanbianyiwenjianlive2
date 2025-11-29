package com.kwad.components.core.webview.jshandler;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2958a;

    /* loaded from: classes6.dex */
    public static final class a implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        private String f2959a;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.r.a(jSONObject, "lifeStatus", this.f2959a);
            return jSONObject;
        }
    }

    private void a(String str) {
        if (this.f2958a != null) {
            a aVar = new a();
            aVar.f2959a = str;
            this.f2958a.a(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerLifecycleListener";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2958a = cVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2958a = null;
    }

    public final void c() {
        a("showStart");
    }

    public final void d() {
        a("showEnd");
    }

    public final void e() {
        a("hideStart");
    }

    public final void f() {
        a("hideEnd");
    }
}
