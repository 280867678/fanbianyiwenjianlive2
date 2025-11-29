package tencent.p468oa;

import tencent.p530qa.LinkedTreeMap;

/* renamed from: tencent.oa.r */
/* loaded from: classes.dex */
public final class JsonObject extends JsonElement {

    /* renamed from: a */
    public final LinkedTreeMap<String, JsonElement> f16362a = new LinkedTreeMap<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonObject) && ((JsonObject) obj).f16362a.equals(this.f16362a));
    }

    /* renamed from: g */
    public void m5357g(String str, String str2) {
        this.f16362a.put(str, str2 == null ? JsonNull.f16361a : new JsonPrimitive(str2));
    }

    public int hashCode() {
        return this.f16362a.hashCode();
    }
}
