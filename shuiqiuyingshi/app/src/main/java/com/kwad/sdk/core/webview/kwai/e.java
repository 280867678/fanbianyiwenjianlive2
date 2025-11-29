package com.kwad.sdk.core.webview.kwai;

import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f3531a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3532b;

    public e(int i, String str) {
        this.f3531a = i;
        this.f3532b = str;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "result", this.f3531a);
        r.a(jSONObject, "error_msg", this.f3532b);
        return jSONObject;
    }
}
