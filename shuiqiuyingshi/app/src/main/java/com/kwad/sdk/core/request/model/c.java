package com.kwad.sdk.core.request.model;

import android.location.Location;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c implements com.kwad.sdk.core.b {

    /* renamed from: a */
    private static c f3416a;

    /* renamed from: b */
    private double f3417b;
    private double c;

    public static c a() {
        c cVar = f3416a;
        if (cVar != null) {
            return cVar;
        }
        Location l = ao.l(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a());
        if (l != null) {
            c cVar2 = new c();
            f3416a = cVar2;
            cVar2.f3417b = l.getLatitude();
            f3416a.c = l.getLongitude();
        }
        return f3416a;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "latitude", this.f3417b);
        r.a(jSONObject, "longitude", this.c);
        return jSONObject;
    }
}
