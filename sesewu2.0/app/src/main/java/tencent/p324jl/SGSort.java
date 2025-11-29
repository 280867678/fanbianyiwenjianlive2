package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.c */
/* loaded from: classes.dex */
public final class SGSort {

    /* renamed from: a */
    public final int f11951a;

    /* renamed from: b */
    public final String f11952b;

    public SGSort(int i, String str) {
        C5964j.m2153e(str, "sortName");
        this.f11951a = i;
        this.f11952b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGSort)) {
            return false;
        }
        SGSort cVar = (SGSort) obj;
        return this.f11951a == cVar.f11951a && C5964j.m2157a(this.f11952b, cVar.f11952b);
    }

    public int hashCode() {
        return this.f11952b.hashCode() + (Integer.hashCode(this.f11951a) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGSort(id=");
        T.append(this.f11951a);
        T.append(", sortName=");
        return outline.m3654L(T, this.f11952b, ')');
    }
}
