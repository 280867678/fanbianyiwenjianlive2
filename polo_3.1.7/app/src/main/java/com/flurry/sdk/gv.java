package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gv extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2176a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2177b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2178c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2179d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2180e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2181f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2182g;

    /* renamed from: h  reason: collision with root package name */
    public final int f2183h;

    public gv(int i2, String str, String str2, String str3, String str4, String str5, String str6, int i3) {
        this.o = 2;
        this.f2176a = i2 < 0 ? -1 : i2;
        this.f2177b = str;
        this.f2178c = str2;
        this.f2179d = str3;
        this.f2180e = str4;
        this.f2181f = str5;
        this.f2182g = str6;
        this.f2183h = i3;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.network.status", this.f2176a);
        String str = this.f2177b;
        if (str != null) {
            a2.put("fl.cellular.name", str);
            a2.put("fl.cellular.operator", this.f2178c);
            a2.put("fl.cellular.sim.operator", this.f2179d);
            a2.put("fl.cellular.sim.id", this.f2180e);
            a2.put("fl.cellular.sim.name", this.f2181f);
            a2.put("fl.cellular.band", this.f2182g);
            a2.put("fl.cellular.signal.strength", this.f2183h);
        }
        return a2;
    }
}
