package com.kwad.components.core.webview.b.kwai;

import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class g extends com.kwad.sdk.core.response.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public int f2804a;

    /* renamed from: b  reason: collision with root package name */
    public int f2805b = -1;

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "insertScreenAdShowStrategy", this.f2804a);
        int i = this.f2805b;
        if (i != -1) {
            r.a(jSONObject, "triggerType", i);
        }
        return jSONObject;
    }
}
