package com.kwad.sdk.core.request.model;

import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class g implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public int f3423a;

    /* renamed from: b  reason: collision with root package name */
    public int f3424b;
    public String c;
    private String d;
    private String e;

    public static g a() {
        return new g();
    }

    public final void a(String str) {
        this.e = str;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "user_id", this.d);
        r.a(jSONObject, "thirdUserId", this.e);
        int i = this.f3423a;
        if (i != 0) {
            r.a(jSONObject, "thirdAge", i);
        }
        int i2 = this.f3424b;
        if (i2 != 0) {
            r.a(jSONObject, "thirdGender", i2);
        }
        r.a(jSONObject, "thirdInterest", this.c);
        return jSONObject;
    }
}
