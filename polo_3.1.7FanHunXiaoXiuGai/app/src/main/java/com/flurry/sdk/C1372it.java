package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.it */
/* loaded from: classes.dex */
public final class C1372it extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3067a;

    /* renamed from: b */
    public final List<String> f3068b;

    public C1372it(@NonNull String str, List<String> list) {
        this.f3067a = str;
        this.f3068b = list;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f3068b) {
            jSONArray.put(str);
        }
        a.put("fl.launch.options.key", this.f3067a);
        a.put("fl.launch.options.values", jSONArray);
        return a;
    }
}
