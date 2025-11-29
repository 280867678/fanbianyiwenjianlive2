package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ix extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2246a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2247b;

    public ix(@NonNull String str, boolean z) {
        this.f2246a = str;
        this.f2247b = z;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (!TextUtils.isEmpty(this.f2246a)) {
            a2.put("fl.notification.key", this.f2246a);
        }
        a2.put("fl.notification.enabled", this.f2247b);
        return a2;
    }
}
