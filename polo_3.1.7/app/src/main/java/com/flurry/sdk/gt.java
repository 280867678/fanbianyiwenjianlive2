package com.flurry.sdk;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gt extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2174a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2175b;

    public gt(String str, String str2) {
        this.f2174a = str == null ? "" : str;
        this.f2175b = str2 == null ? "" : str2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (!TextUtils.isEmpty(this.f2174a)) {
            a2.put("fl.language", this.f2174a);
        }
        if (!TextUtils.isEmpty(this.f2175b)) {
            a2.put("fl.country", this.f2175b);
        }
        return a2;
    }
}
