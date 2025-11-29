package kotlin.text;

import kotlin.jvm.internal.h;

/* compiled from: Regex.kt */
/* loaded from: classes2.dex */
public final class e {
    private final String a;
    private final gu b;

    public e(String str, gu guVar) {
        h.b(str, "value");
        h.b(guVar, "range");
        this.a = str;
        this.b = guVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.a((Object) this.a, (Object) eVar.a) && h.a(this.b, eVar.b);
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        gu guVar = this.b;
        if (guVar != null) {
            i = guVar.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ")";
    }
}
