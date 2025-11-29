package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class it extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2240a;

    /* renamed from: b  reason: collision with root package name */
    public final List<String> f2241b;

    public it(@NonNull String str, List<String> list) {
        this.f2240a = str;
        this.f2241b = list;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f2241b) {
            jSONArray.put(str);
        }
        a2.put("fl.launch.options.key", this.f2240a);
        a2.put("fl.launch.options.values", jSONArray);
        return a2;
    }
}
