package com.kwad.sdk.g.kwai;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.r;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {

    /* renamed from: a */
    public int f3624a;

    /* renamed from: b */
    public int f3625b;
    public int c;

    public b(int i, int i2, int i3) {
        this.f3624a = i;
        this.f3625b = i2;
        this.c = i3;
    }

    public static synchronized b a() {
        synchronized (b.class) {
            if (!((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).c()) {
                return null;
            }
            return aq.a();
        }
    }

    private static void a(b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.f3624a = jSONObject.optInt("cellId", -1);
        bVar.f3625b = jSONObject.optInt("lac", -1);
        bVar.c = jSONObject.optInt("bsss", -1);
    }

    private static JSONObject b(b bVar, JSONObject jSONObject) {
        r.a(jSONObject, "cellId", bVar.f3624a);
        r.a(jSONObject, "lac", bVar.f3625b);
        r.a(jSONObject, "bsss", bVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        a(this, jSONObject);
        super.afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        return b(this, new JSONObject());
    }
}
