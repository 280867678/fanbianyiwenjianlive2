package tencent.p190fb;

import tencent.p583s1.outline;

/* renamed from: tencent.fb.b */
/* loaded from: classes.dex */
public final class Pair<A, B> {

    /* renamed from: a */
    public final A f9187a;

    /* renamed from: b */
    public final B f9188b;

    public Pair(A a, B b) {
        this.f9187a = a;
        this.f9188b = b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pair.class != obj.getClass()) {
            return false;
        }
        Pair bVar = (Pair) obj;
        A a = this.f9187a;
        if (a == null) {
            if (bVar.f9187a != null) {
                return false;
            }
        } else if (!a.equals(bVar.f9187a)) {
            return false;
        }
        B b = this.f9188b;
        if (b == null) {
            if (bVar.f9188b != null) {
                return false;
            }
        } else if (!b.equals(bVar.f9188b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a = this.f9187a;
        int i = 0;
        int hashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
        B b = this.f9188b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("first = ");
        T.append(this.f9187a);
        T.append(" , second = ");
        T.append(this.f9188b);
        return T.toString();
    }
}
