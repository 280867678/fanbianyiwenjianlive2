package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ix */
/* loaded from: classes.dex */
public final class C1376ix extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3073a;

    /* renamed from: b */
    public final boolean f3074b;

    public C1376ix(@NonNull String str, boolean z) {
        this.f3073a = str;
        this.f3074b = z;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        if (!TextUtils.isEmpty(this.f3073a)) {
            a.put("fl.notification.key", this.f3073a);
        }
        a.put("fl.notification.enabled", this.f3074b);
        return a;
    }
}
