package com.kwad.components.core.j.kwai;

import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public long f2592a;

    /* renamed from: b  reason: collision with root package name */
    public long f2593b;

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "photoId", this.f2592a);
        r.a(jSONObject, URLPackage.KEY_AUTHOR_ID, this.f2593b);
        return jSONObject;
    }
}
