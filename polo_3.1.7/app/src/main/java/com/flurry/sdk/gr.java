package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gr extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2173a;

    public gr(int i2) {
        this.f2173a = i2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        int i2 = this.f2173a;
        if (i2 != Integer.MIN_VALUE) {
            a2.put("fl.demo.gender", i2);
        }
        return a2;
    }
}
