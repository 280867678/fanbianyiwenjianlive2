package tencent.p468oa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: tencent.oa.l */
/* loaded from: classes.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {

    /* renamed from: a */
    public final List<JsonElement> f16360a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JsonArray) && ((JsonArray) obj).f16360a.equals(this.f16360a));
    }

    public int hashCode() {
        return this.f16360a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f16360a.iterator();
    }
}
