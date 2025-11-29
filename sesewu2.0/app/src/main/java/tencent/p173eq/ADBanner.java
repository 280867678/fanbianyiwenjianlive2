package tencent.p173eq;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.eq.c */
/* loaded from: classes.dex */
public final class ADBanner {

    /* renamed from: a */
    public final String f8576a;

    /* renamed from: b */
    public final String f8577b;

    public ADBanner(String str, String str2) {
        C5964j.m2153e(str, "imgUrl");
        C5964j.m2153e(str2, "href");
        this.f8576a = str;
        this.f8577b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ADBanner)) {
            return false;
        }
        ADBanner cVar = (ADBanner) obj;
        return C5964j.m2157a(this.f8576a, cVar.f8576a) && C5964j.m2157a(this.f8577b, cVar.f8577b);
    }

    public int hashCode() {
        return this.f8577b.hashCode() + (this.f8576a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ADBanner(imgUrl=");
        T.append(this.f8576a);
        T.append(", href=");
        return outline.m3654L(T, this.f8577b, ')');
    }
}
