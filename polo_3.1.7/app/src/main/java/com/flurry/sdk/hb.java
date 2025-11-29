package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class hb extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2199a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2200b;

    public hb(String str, String str2) {
        this.f2199a = str == null ? "" : str;
        this.f2200b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.session.deeplink", this.f2200b);
        a2.put("fl.session.origin.name", this.f2199a);
        return a2;
    }
}
