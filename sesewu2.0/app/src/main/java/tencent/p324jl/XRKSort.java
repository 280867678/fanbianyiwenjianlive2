package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.e */
/* loaded from: classes.dex */
public final class XRKSort {

    /* renamed from: a */
    public final int f11957a;

    /* renamed from: b */
    public final String f11958b;

    public XRKSort(int i, String str) {
        C5964j.m2153e(str, "sortName");
        this.f11957a = i;
        this.f11958b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XRKSort)) {
            return false;
        }
        XRKSort eVar = (XRKSort) obj;
        return this.f11957a == eVar.f11957a && C5964j.m2157a(this.f11958b, eVar.f11958b);
    }

    public int hashCode() {
        return this.f11958b.hashCode() + (Integer.hashCode(this.f11957a) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XRKSort(id=");
        T.append(this.f11957a);
        T.append(", sortName=");
        return outline.m3654L(T, this.f11958b, ')');
    }
}
