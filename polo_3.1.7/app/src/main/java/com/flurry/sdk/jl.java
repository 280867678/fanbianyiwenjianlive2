package com.flurry.sdk;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jl extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2269a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2270b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2271c;

    /* renamed from: d  reason: collision with root package name */
    public final List<String> f2272d;

    /* renamed from: e  reason: collision with root package name */
    public final a f2273e;

    /* loaded from: classes.dex */
    public enum a {
        Set(1),
        Add(2),
        Remove(3),
        Clear(4),
        Assign(5),
        Flag(6),
        Unknown(0);
        

        /* renamed from: h  reason: collision with root package name */
        public final int f2282h;

        a(int i2) {
            this.f2282h = i2;
        }
    }

    public jl(int i2, long j, String str, List<String> list, a aVar) {
        this.f2269a = i2;
        this.f2270b = j;
        this.f2271c = str;
        this.f2272d = list;
        this.f2273e = aVar;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.user.property.id", this.f2269a);
        a2.put("fl.user.property.uptime", this.f2270b);
        a2.put("fl.user.property.key", this.f2271c);
        List<String> list = this.f2272d;
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                jSONArray.put(str);
            }
        }
        a2.put("fl.user.property.values", jSONArray);
        a2.put("fl.user.property.call.type", this.f2273e.f2282h);
        return a2;
    }
}
