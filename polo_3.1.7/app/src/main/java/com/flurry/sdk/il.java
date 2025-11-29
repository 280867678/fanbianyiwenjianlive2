package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class il extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f2233a;

    public il(@NonNull Map<String, String> map) {
        this.f2233a = new HashMap(map);
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.device.properties", ea.a(this.f2233a));
        return a2;
    }
}
