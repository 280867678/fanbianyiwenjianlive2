package com.flurry.sdk;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gj extends jm {

    /* renamed from: a  reason: collision with root package name */
    public List<a> f2128a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f2129a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2130b;

        public a(long j, int i2) {
            this.f2129a = j;
            this.f2130b = i2;
        }
    }

    public gj(List<a> list) {
        this.f2128a = new ArrayList(list);
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < this.f2128a.size(); i2++) {
            a aVar = this.f2128a.get(i2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fl.variant.id", aVar.f2129a);
            jSONObject.put("fl.variant.version", aVar.f2130b);
            jSONArray.put(jSONObject);
        }
        a2.put("fl.variants", jSONArray);
        return a2;
    }
}
