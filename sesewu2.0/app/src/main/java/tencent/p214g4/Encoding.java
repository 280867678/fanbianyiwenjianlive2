package tencent.p214g4;

import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.g4.a */
/* loaded from: classes.dex */
public final class Encoding {

    /* renamed from: a */
    public final String f9611a;

    public Encoding(String str) {
        Objects.requireNonNull(str, "name is null");
        this.f9611a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Encoding)) {
            return false;
        }
        return this.f9611a.equals(((Encoding) obj).f9611a);
    }

    public int hashCode() {
        return this.f9611a.hashCode() ^ 1000003;
    }

    public String toString() {
        return outline.m3653M(outline.m3646T("Encoding{name=\""), this.f9611a, "\"}");
    }
}
