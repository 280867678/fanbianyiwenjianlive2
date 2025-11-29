package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.g */
/* loaded from: classes.dex */
public final class YTBSort {

    /* renamed from: a */
    public final int f11963a;

    /* renamed from: b */
    public final String f11964b;

    public YTBSort(int i, String str) {
        C5964j.m2153e(str, "sortName");
        this.f11963a = i;
        this.f11964b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTBSort)) {
            return false;
        }
        YTBSort gVar = (YTBSort) obj;
        return this.f11963a == gVar.f11963a && C5964j.m2157a(this.f11964b, gVar.f11964b);
    }

    public int hashCode() {
        return this.f11964b.hashCode() + (Integer.hashCode(this.f11963a) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YTBSort(id=");
        T.append(this.f11963a);
        T.append(", sortName=");
        return outline.m3654L(T, this.f11964b, ')');
    }
}
