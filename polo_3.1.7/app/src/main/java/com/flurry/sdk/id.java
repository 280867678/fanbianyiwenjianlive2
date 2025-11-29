package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class id extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2227a;

    public id(int i2) {
        this.f2227a = i2 < 0 ? 0 : i2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.app.orientation", this.f2227a);
        return a2;
    }
}
