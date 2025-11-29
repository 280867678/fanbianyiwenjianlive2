package com.kwad.sdk.core.network.idc.kwai;

import android.text.TextUtils;
import com.kwad.sdk.core.b;
import com.kwad.sdk.utils.r;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List<String>> f3345a = new ConcurrentHashMap();

    public static a b(String str) {
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.b(e);
        }
        return aVar;
    }

    private Map<String, List<String>> c() {
        return this.f3345a;
    }

    public final List<String> a(String str) {
        List<String> list = this.f3345a.get(str);
        return list == null ? Collections.emptyList() : list;
    }

    public final void a(a aVar) {
        this.f3345a.clear();
        if (aVar != null) {
            this.f3345a.putAll(aVar.c());
        }
    }

    public final boolean a() {
        return this.f3345a.isEmpty();
    }

    public final Set<String> b() {
        return this.f3345a.keySet();
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, r.a(jSONObject.optJSONArray(next)));
            }
        }
        this.f3345a.clear();
        this.f3345a.putAll(hashMap);
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        Map<String, List<String>> map = this.f3345a;
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            r.a(jSONObject, str, r.b(map.get(str)));
        }
        return jSONObject;
    }
}
