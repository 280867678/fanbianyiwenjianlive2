package com.kwad.sdk.contentalliance.kwai.kwai;

import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.k;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public long f3145a;

    /* renamed from: b */
    public long f3146b;
    public long c;
    public int d;

    public a() {
        this.f3146b = -1L;
    }

    public a(AdTemplate adTemplate, long j) {
        this.f3146b = -1L;
        this.f3145a = d.n(adTemplate);
        this.f3146b = j;
        this.c = d.d(adTemplate);
        this.d = d.e(adTemplate);
    }

    public static a a(AdTemplate adTemplate) {
        return new a(adTemplate, k.d(adTemplate));
    }

    public final String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentType", this.d);
            jSONObject.put("adStyle", this.c);
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        return jSONObject.toString();
    }
}
