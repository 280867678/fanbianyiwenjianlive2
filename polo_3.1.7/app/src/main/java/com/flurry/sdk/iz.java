package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class iz extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2248a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, String> f2249b;

    public iz(@NonNull String str, Map<String, String> map) {
        this.f2248a = str;
        this.f2249b = map == null ? new HashMap<>() : map;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        JSONObject a3 = ea.a(this.f2249b);
        a2.put("fl.origin.attribute.name", this.f2248a);
        a2.put("fl.origin.attribute.parameters", a3);
        return a2;
    }
}
