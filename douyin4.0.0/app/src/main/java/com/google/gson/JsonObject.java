package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.gson.m */
/* loaded from: classes2.dex */
public final class JsonObject extends JsonElement {

    /* renamed from: a */
    private final LinkedTreeMap<String, JsonElement> f25585a = new LinkedTreeMap<>();

    /* renamed from: a */
    public JsonObject mo16087o() {
        JsonObject mVar = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : this.f25585a.entrySet()) {
            mVar.m16120a(entry.getKey(), entry.getValue().mo16087o());
        }
        return mVar;
    }

    /* renamed from: a */
    public void m16120a(String str, JsonElement kVar) {
        if (kVar == null) {
            kVar = JsonNull.f25584a;
        }
        this.f25585a.put(str, kVar);
    }

    /* renamed from: a */
    public JsonElement m16121a(String str) {
        return this.f25585a.remove(str);
    }

    /* renamed from: a */
    public void m16116a(String str, String str2) {
        m16120a(str, m16122a((Object) str2));
    }

    /* renamed from: a */
    public void m16117a(String str, Number number) {
        m16120a(str, m16122a(number));
    }

    /* renamed from: a */
    public void m16119a(String str, Boolean bool) {
        m16120a(str, m16122a(bool));
    }

    /* renamed from: a */
    public void m16118a(String str, Character ch) {
        m16120a(str, m16122a(ch));
    }

    /* renamed from: a */
    private JsonElement m16122a(Object obj) {
        return obj == null ? JsonNull.f25584a : new JsonPrimitive(obj);
    }

    /* renamed from: b */
    public Set<Map.Entry<String, JsonElement>> m16115b() {
        return this.f25585a.entrySet();
    }

    /* renamed from: y */
    public Set<String> m16109y() {
        return this.f25585a.keySet();
    }

    /* renamed from: z */
    public int m16108z() {
        return this.f25585a.size();
    }

    /* renamed from: b */
    public boolean m16114b(String str) {
        return this.f25585a.containsKey(str);
    }

    /* renamed from: c */
    public JsonElement m16113c(String str) {
        return this.f25585a.get(str);
    }

    /* renamed from: d */
    public JsonPrimitive m16112d(String str) {
        return (JsonPrimitive) this.f25585a.get(str);
    }

    /* renamed from: e */
    public JsonArray m16111e(String str) {
        return (JsonArray) this.f25585a.get(str);
    }

    /* renamed from: f */
    public JsonObject m16110f(String str) {
        return (JsonObject) this.f25585a.get(str);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonObject) && ((JsonObject) obj).f25585a.equals(this.f25585a));
    }

    public int hashCode() {
        return this.f25585a.hashCode();
    }
}
