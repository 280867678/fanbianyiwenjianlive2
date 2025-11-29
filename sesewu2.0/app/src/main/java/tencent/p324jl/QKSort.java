package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.a */
/* loaded from: classes.dex */
public final class QKSort {

    /* renamed from: a */
    public final int f11944a;

    /* renamed from: b */
    public final String f11945b;

    public QKSort(int i, String str) {
        C5964j.m2153e(str, "sortName");
        this.f11944a = i;
        this.f11945b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QKSort)) {
            return false;
        }
        QKSort aVar = (QKSort) obj;
        return this.f11944a == aVar.f11944a && C5964j.m2157a(this.f11945b, aVar.f11945b);
    }

    public int hashCode() {
        return this.f11945b.hashCode() + (Integer.hashCode(this.f11944a) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QKSort(id=");
        T.append(this.f11944a);
        T.append(", sortName=");
        return outline.m3654L(T, this.f11945b, ')');
    }
}
