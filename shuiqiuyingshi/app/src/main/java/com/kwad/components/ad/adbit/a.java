package com.kwad.components.ad.adbit;

import com.kwad.sdk.utils.r;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f1377a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, String> f1378b;

    public a(JSONObject jSONObject, Map<String, String> map) {
        this.f1377a = jSONObject;
        this.f1378b = map;
    }

    public final String a() {
        for (String str : this.f1378b.keySet()) {
            r.a(this.f1377a, str, this.f1378b.get(str));
        }
        return this.f1377a.toString();
    }
}
