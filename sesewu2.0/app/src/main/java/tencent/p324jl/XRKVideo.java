package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.f */
/* loaded from: classes.dex */
public final class XRKVideo {

    /* renamed from: a */
    public final int f11959a;

    /* renamed from: b */
    public final String f11960b;

    /* renamed from: c */
    public final int f11961c;

    /* renamed from: d */
    public final String f11962d;

    public XRKVideo(int i, String str, int i2, String str2) {
        C5964j.m2153e(str, "videoName");
        C5964j.m2153e(str2, "cover");
        this.f11959a = i;
        this.f11960b = str;
        this.f11961c = i2;
        this.f11962d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XRKVideo)) {
            return false;
        }
        XRKVideo fVar = (XRKVideo) obj;
        return this.f11959a == fVar.f11959a && C5964j.m2157a(this.f11960b, fVar.f11960b) && this.f11961c == fVar.f11961c && C5964j.m2157a(this.f11962d, fVar.f11962d);
    }

    public int hashCode() {
        return this.f11962d.hashCode() + outline.m3637b(this.f11961c, outline.m3647S(this.f11960b, Integer.hashCode(this.f11959a) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XRKVideo(id=");
        T.append(this.f11959a);
        T.append(", videoName=");
        T.append(this.f11960b);
        T.append(", sortId=");
        T.append(this.f11961c);
        T.append(", cover=");
        return outline.m3654L(T, this.f11962d, ')');
    }
}
