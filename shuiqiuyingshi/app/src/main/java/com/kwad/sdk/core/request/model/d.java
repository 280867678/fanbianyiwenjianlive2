package com.kwad.sdk.core.request.model;

import android.content.Context;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d implements com.kwad.sdk.core.b {

    /* renamed from: a */
    private String f3418a;

    /* renamed from: b */
    private int f3419b;
    private int c;

    public static d a() {
        Context a2 = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a();
        d dVar = new d();
        dVar.f3418a = ao.d(a2);
        dVar.f3419b = ac.f(a2);
        dVar.c = ac.a(a2, ao.g(a2));
        return dVar;
    }

    public static d b() {
        d dVar = new d();
        dVar.f3419b = ac.f(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a());
        return dVar;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "mac", this.f3418a);
        r.a(jSONObject, "connectionType", this.f3419b);
        r.a(jSONObject, "operatorType", this.c);
        return jSONObject;
    }
}
