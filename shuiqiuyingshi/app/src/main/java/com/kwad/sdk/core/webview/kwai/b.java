package com.kwad.sdk.core.webview.kwai;

import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public String f3529a;

    /* renamed from: b  reason: collision with root package name */
    public String f3530b;
    public String c;

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f3529a = jSONObject.optString("action");
        this.f3530b = jSONObject.optString("data");
        this.c = jSONObject.optString("callback");
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "action", this.f3529a);
        r.a(jSONObject, "data", this.f3530b);
        r.a(jSONObject, "callback", this.c);
        return jSONObject;
    }
}
