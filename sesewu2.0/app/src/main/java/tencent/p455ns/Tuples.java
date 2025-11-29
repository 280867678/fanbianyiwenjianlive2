package tencent.p455ns;

import java.io.Serializable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ns.f */
/* loaded from: classes.dex */
public final class Tuples<A, B> implements Serializable {
    private final A first;
    private final B second;

    public Tuples(A a, B b) {
        this.first = a;
        this.second = b;
    }

    /* renamed from: a */
    public final A m6702a() {
        return this.first;
    }

    /* renamed from: b */
    public final B m6701b() {
        return this.second;
    }

    /* renamed from: c */
    public final A m6700c() {
        return this.first;
    }

    /* renamed from: d */
    public final B m6699d() {
        return this.second;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tuples)) {
            return false;
        }
        Tuples fVar = (Tuples) obj;
        return C5964j.m2157a(this.first, fVar.first) && C5964j.m2157a(this.second, fVar.second);
    }

    public int hashCode() {
        A a = this.first;
        int i = 0;
        int hashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.second;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder P = outline.m3650P('(');
        P.append(this.first);
        P.append(", ");
        return outline.m3655K(P, this.second, ')');
    }
}
