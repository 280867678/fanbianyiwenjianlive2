package com.flurry.sdk;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gj */
/* loaded from: classes.dex */
public final class C1298gj extends AbstractC1393jm {

    /* renamed from: a */
    public List<C1299a> f2942a;

    /* renamed from: com.flurry.sdk.gj$a */
    /* loaded from: classes.dex */
    public static class C1299a {

        /* renamed from: a */
        public final long f2943a;

        /* renamed from: b */
        public final int f2944b;

        public C1299a(long j, int i) {
            this.f2943a = j;
            this.f2944b = i;
        }
    }

    public C1298gj(List<C1299a> list) {
        this.f2942a = new ArrayList(list);
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.f2942a.size(); i++) {
            C1299a aVar = this.f2942a.get(i);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fl.variant.id", aVar.f2943a);
            jSONObject.put("fl.variant.version", aVar.f2944b);
            jSONArray.put(jSONObject);
        }
        a.put("fl.variants", jSONArray);
        return a;
    }
}
