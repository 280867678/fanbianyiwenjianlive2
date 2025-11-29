package com.kwad.sdk.core.webview.kwai;

import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public final int f3533a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final com.kwad.sdk.core.b f3534b;

    public f(com.kwad.sdk.core.b bVar) {
        this.f3534b = bVar;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "result", this.f3533a);
        r.a(jSONObject, "data", this.f3534b);
        return jSONObject;
    }
}
