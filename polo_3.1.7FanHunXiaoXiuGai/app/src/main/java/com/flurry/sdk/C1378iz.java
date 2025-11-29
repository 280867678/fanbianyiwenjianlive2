package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.iz */
/* loaded from: classes.dex */
public final class C1378iz extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3075a;

    /* renamed from: b */
    public final Map<String, String> f3076b;

    public C1378iz(@NonNull String str, Map<String, String> map) {
        this.f3075a = str;
        this.f3076b = map == null ? new HashMap<>() : map;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        JSONObject a2 = C1203ea.m19500a(this.f3076b);
        a.put("fl.origin.attribute.name", this.f3075a);
        a.put("fl.origin.attribute.parameters", a2);
        return a;
    }
}
