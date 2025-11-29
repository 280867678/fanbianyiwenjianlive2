package tencent.p229gj;

import tencent.p213g3.SectionEntity;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.gj.a */
/* loaded from: classes.dex */
public final class CommonIndexSectionModel implements SectionEntity {

    /* renamed from: a */
    public final boolean f9905a;

    /* renamed from: b */
    public final Object f9906b;

    public CommonIndexSectionModel(boolean z, Object obj) {
        C5964j.m2153e(obj, "data");
        this.f9905a = z;
        this.f9906b = obj;
    }

    @Override // tencent.p213g3.SectionEntity
    /* renamed from: a */
    public boolean mo8405a() {
        return this.f9905a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonIndexSectionModel)) {
            return false;
        }
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        return this.f9905a == aVar.f9905a && C5964j.m2157a(this.f9906b, aVar.f9906b);
    }

    @Override // tencent.p213g3.MultiItemEntity
    public int getItemType() {
        return mo8405a() ? -99 : -100;
    }

    public int hashCode() {
        boolean z = this.f9905a;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.f9906b.hashCode() + (i * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("CommonIndexSectionModel(isHeader=");
        T.append(this.f9905a);
        T.append(", data=");
        return outline.m3655K(T, this.f9906b, ')');
    }
}
