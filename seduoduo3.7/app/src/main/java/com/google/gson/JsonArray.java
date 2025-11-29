package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {

    /* renamed from: a */
    public final List<JsonElement> f27671a = new ArrayList();

    /* renamed from: a */
    public void m15414a(JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = JsonNull.f27672a;
        }
        this.f27671a.add(jsonElement);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonArray) && ((JsonArray) obj).f27671a.equals(this.f27671a));
    }

    public int hashCode() {
        return this.f27671a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f27671a.iterator();
    }
}
