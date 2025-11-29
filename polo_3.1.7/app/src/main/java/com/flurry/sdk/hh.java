package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class hh extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2204a;

    public hh(String str) {
        this.f2204a = str == null ? "" : str;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (!TextUtils.isEmpty(this.f2204a)) {
            a2.put("fl.timezone.value", this.f2204a);
        }
        return a2;
    }
}
