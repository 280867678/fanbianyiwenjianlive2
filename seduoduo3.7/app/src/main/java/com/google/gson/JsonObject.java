package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class JsonObject extends JsonElement {

    /* renamed from: a */
    public final LinkedTreeMap<String, JsonElement> f27673a = new LinkedTreeMap<>();

    /* renamed from: a */
    public void m15406a(String str, JsonElement jsonElement) {
        LinkedTreeMap<String, JsonElement> linkedTreeMap = this.f27673a;
        if (jsonElement == null) {
            jsonElement = JsonNull.f27672a;
        }
        linkedTreeMap.put(str, jsonElement);
    }

    public Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.f27673a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonObject) && ((JsonObject) obj).f27673a.equals(this.f27673a));
    }

    public int hashCode() {
        return this.f27673a.hashCode();
    }

    /* renamed from: a */
    public void m15404a(String str, String str2) {
        m15406a(str, str2 == null ? JsonNull.f27672a : new JsonPrimitive(str2));
    }

    /* renamed from: a */
    public void m15405a(String str, Number number) {
        m15406a(str, number == null ? JsonNull.f27672a : new JsonPrimitive(number));
    }
}
