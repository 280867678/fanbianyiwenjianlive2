package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gx extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2184a;

    public gx(int i2) {
        this.f2184a = i2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.error.count", this.f2184a);
        return a2;
    }
}
