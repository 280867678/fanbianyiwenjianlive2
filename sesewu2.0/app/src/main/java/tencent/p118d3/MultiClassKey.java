package tencent.p118d3;

import tencent.p583s1.outline;

/* renamed from: tencent.d3.i */
/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a */
    public Class<?> f7209a;

    /* renamed from: b */
    public Class<?> f7210b;

    /* renamed from: c */
    public Class<?> f7211c;

    public MultiClassKey() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MultiClassKey.class != obj.getClass()) {
            return false;
        }
        MultiClassKey iVar = (MultiClassKey) obj;
        return this.f7209a.equals(iVar.f7209a) && this.f7210b.equals(iVar.f7210b) && C1479j.m9255b(this.f7211c, iVar.f7211c);
    }

    public int hashCode() {
        int hashCode = (this.f7210b.hashCode() + (this.f7209a.hashCode() * 31)) * 31;
        Class<?> cls = this.f7211c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MultiClassKey{first=");
        T.append(this.f7209a);
        T.append(", second=");
        T.append(this.f7210b);
        T.append('}');
        return T.toString();
    }

    public MultiClassKey(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f7209a = cls;
        this.f7210b = cls2;
        this.f7211c = cls3;
    }
}
