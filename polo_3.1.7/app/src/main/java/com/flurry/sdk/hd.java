package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class hd extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2201a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2202b;

    public hd(String str, String str2) {
        this.f2201a = str == null ? "" : str;
        this.f2202b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.session.property.param.name", this.f2201a);
        a2.put("fl.session.property.param.value", this.f2202b);
        return a2;
    }
}
