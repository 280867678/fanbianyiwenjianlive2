package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class hj extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2205a;

    public hj(String str) {
        this.f2205a = str == null ? "" : str;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (!TextUtils.isEmpty(this.f2205a)) {
            a2.put("fl.demo.userid", this.f2205a);
        }
        return a2;
    }
}
