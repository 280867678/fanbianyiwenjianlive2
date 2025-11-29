package com.kwad.sdk.core.report;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class c extends com.kwad.sdk.core.response.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public String f3375a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f3376b;

    public final JSONObject a() {
        JSONObject json = toJson();
        if (this.f3376b != null) {
            json.remove("mMergeJsonData");
            com.kwad.sdk.utils.s.a(json, this.f3376b);
        }
        return json;
    }

    @Override // com.kwad.sdk.core.response.kwai.a
    public void afterParseJson(JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        if (jSONObject != null) {
            this.f3376b = jSONObject.optJSONObject("mMergeJsonData");
        }
    }

    @Override // com.kwad.sdk.core.response.kwai.a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        JSONObject jSONObject2 = this.f3376b;
        if (jSONObject2 != null) {
            com.kwad.sdk.utils.r.a(jSONObject, "mMergeJsonData", jSONObject2);
        }
    }
}
