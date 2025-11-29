package tencent.p389lo;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.lo.g */
/* loaded from: classes.dex */
public final class XiongMaoAVTabType {

    /* renamed from: a */
    public final EnumC3179h f13524a;

    /* renamed from: b */
    public final String f13525b;

    /* renamed from: c */
    public final String f13526c;

    public XiongMaoAVTabType(EnumC3179h hVar, String str, String str2) {
        C5964j.m2153e(hVar, "type");
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "params");
        this.f13524a = hVar;
        this.f13525b = str;
        this.f13526c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoAVTabType)) {
            return false;
        }
        XiongMaoAVTabType gVar = (XiongMaoAVTabType) obj;
        return this.f13524a == gVar.f13524a && C5964j.m2157a(this.f13525b, gVar.f13525b) && C5964j.m2157a(this.f13526c, gVar.f13526c);
    }

    public int hashCode() {
        return this.f13526c.hashCode() + outline.m3647S(this.f13525b, this.f13524a.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoAVTabModel(type=");
        T.append(this.f13524a);
        T.append(", name=");
        T.append(this.f13525b);
        T.append(", params=");
        return outline.m3654L(T, this.f13526c, ')');
    }
}
