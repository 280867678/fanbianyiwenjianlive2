package tencent.p223gd;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.gd.a */
/* loaded from: classes.dex */
public final class InviteResultContent {

    /* renamed from: a */
    public final String f9875a;

    /* renamed from: b */
    public final String f9876b;

    /* renamed from: c */
    public final String f9877c;

    public InviteResultContent(String str, String str2, String str3) {
        outline.m3612n0(str, "topData", str2, "topTypeDesc", str3, "bottomData");
        this.f9875a = str;
        this.f9876b = str2;
        this.f9877c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InviteResultContent)) {
            return false;
        }
        InviteResultContent aVar = (InviteResultContent) obj;
        return C5964j.m2157a(this.f9875a, aVar.f9875a) && C5964j.m2157a(this.f9876b, aVar.f9876b) && C5964j.m2157a(this.f9877c, aVar.f9877c);
    }

    public int hashCode() {
        return this.f9877c.hashCode() + outline.m3647S(this.f9876b, this.f9875a.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("InviteResultContent(topData=");
        T.append(this.f9875a);
        T.append(", topTypeDesc=");
        T.append(this.f9876b);
        T.append(", bottomData=");
        return outline.m3654L(T, this.f9877c, ')');
    }
}
