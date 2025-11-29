package com.flurry.sdk;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jl */
/* loaded from: classes.dex */
public final class C1391jl extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3096a;

    /* renamed from: b */
    public final long f3097b;

    /* renamed from: c */
    public final String f3098c;

    /* renamed from: d */
    public final List<String> f3099d;

    /* renamed from: e */
    public final EnumC1392a f3100e;

    /* renamed from: com.flurry.sdk.jl$a */
    /* loaded from: classes.dex */
    public enum EnumC1392a {
        Set(1),
        Add(2),
        Remove(3),
        Clear(4),
        Assign(5),
        Flag(6),
        Unknown(0);
        

        /* renamed from: h */
        public final int f3109h;

        EnumC1392a(int i) {
            this.f3109h = i;
        }
    }

    public C1391jl(int i, long j, String str, List<String> list, EnumC1392a aVar) {
        this.f3096a = i;
        this.f3097b = j;
        this.f3098c = str;
        this.f3099d = list;
        this.f3100e = aVar;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.user.property.id", this.f3096a);
        a.put("fl.user.property.uptime", this.f3097b);
        a.put("fl.user.property.key", this.f3098c);
        List<String> list = this.f3099d;
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                jSONArray.put(str);
            }
        }
        a.put("fl.user.property.values", jSONArray);
        a.put("fl.user.property.call.type", this.f3100e.f3109h);
        return a;
    }
}
