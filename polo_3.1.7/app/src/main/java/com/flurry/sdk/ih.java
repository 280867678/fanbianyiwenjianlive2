package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ih extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2230a;

    public ih(boolean z) {
        this.f2230a = z;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.ccpa.optout", this.f2230a);
        return a2;
    }
}
