package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.gson.m */
/* loaded from: classes.dex */
public final class JsonObject extends JsonElement {

    /* renamed from: a */
    private final LinkedTreeMap<String, JsonElement> f23559a = new LinkedTreeMap<>();

    /* renamed from: a */
    public JsonObject mo13502o() {
        JsonObject mVar = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : this.f23559a.entrySet()) {
            mVar.m13535a(entry.getKey(), entry.getValue().mo13502o());
        }
        return mVar;
    }

    /* renamed from: a */
    public void m13535a(String str, JsonElement kVar) {
        if (kVar == null) {
            kVar = JsonNull.f23558a;
        }
        this.f23559a.put(str, kVar);
    }

    /* renamed from: a */
    public JsonElement m13536a(String str) {
        return this.f23559a.remove(str);
    }

    /* renamed from: a */
    public void m13531a(String str, String str2) {
        m13535a(str, m13537a((Object) str2));
    }

    /* renamed from: a */
    public void m13532a(String str, Number number) {
        m13535a(str, m13537a(number));
    }

    /* renamed from: a */
    public void m13534a(String str, Boolean bool) {
        m13535a(str, m13537a(bool));
    }

    /* renamed from: a */
    public void m13533a(String str, Character ch) {
        m13535a(str, m13537a(ch));
    }

    /* renamed from: a */
    private JsonElement m13537a(Object obj) {
        return obj == null ? JsonNull.f23558a : new JsonPrimitive(obj);
    }

    /* renamed from: b */
    public Set<Map.Entry<String, JsonElement>> m13530b() {
        return this.f23559a.entrySet();
    }

    /* renamed from: y */
    public Set<String> m13524y() {
        return this.f23559a.keySet();
    }

    /* renamed from: z */
    public int m13523z() {
        return this.f23559a.size();
    }

    /* renamed from: b */
    public boolean m13529b(String str) {
        return this.f23559a.containsKey(str);
    }

    /* renamed from: c */
    public JsonElement m13528c(String str) {
        return this.f23559a.get(str);
    }

    /* renamed from: d */
    public JsonPrimitive m13527d(String str) {
        return (JsonPrimitive) this.f23559a.get(str);
    }

    /* renamed from: e */
    public JsonArray m13526e(String str) {
        return (JsonArray) this.f23559a.get(str);
    }

    /* renamed from: f */
    public JsonObject m13525f(String str) {
        return (JsonObject) this.f23559a.get(str);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonObject) && ((JsonObject) obj).f23559a.equals(this.f23559a));
    }

    public int hashCode() {
        return this.f23559a.hashCode();
    }
}
