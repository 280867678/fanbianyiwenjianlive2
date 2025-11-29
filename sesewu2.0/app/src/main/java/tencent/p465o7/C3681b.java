package tencent.p465o7;

import java.util.HashMap;
import java.util.Map;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.b */
/* loaded from: classes.dex */
public final class C3681b {

    /* renamed from: a */
    public String f15516a;

    /* renamed from: b */
    public final long f15517b;

    /* renamed from: c */
    public final Map f15518c;

    public C3681b(String str, long j, Map map) {
        this.f15516a = str;
        this.f15517b = j;
        HashMap hashMap = new HashMap();
        this.f15518c = hashMap;
        if (map != null) {
            hashMap.putAll(map);
        }
    }

    /* renamed from: a */
    public final C3681b clone() {
        return new C3681b(this.f15516a, this.f15517b, new HashMap(this.f15518c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3681b)) {
            return false;
        }
        C3681b bVar = (C3681b) obj;
        if (this.f15517b == bVar.f15517b && this.f15516a.equals(bVar.f15516a)) {
            return this.f15518c.equals(bVar.f15518c);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f15516a.hashCode();
        long j = this.f15517b;
        return this.f15518c.hashCode() + (((hashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f15516a;
        long j = this.f15517b;
        String obj = this.f15518c.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        return outline.m3652N(sb, ", params=", obj, "}");
    }
}
