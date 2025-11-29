package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.b */
/* loaded from: classes.dex */
public final class QKVideo {

    /* renamed from: a */
    public final int f11946a;

    /* renamed from: b */
    public final String f11947b;

    /* renamed from: c */
    public final int f11948c;

    /* renamed from: d */
    public final String f11949d;

    /* renamed from: e */
    public final String f11950e;

    public QKVideo(int i, String str, int i2, String str2, String str3) {
        outline.m3612n0(str, "videoName", str2, "cover", str3, "videoUrl");
        this.f11946a = i;
        this.f11947b = str;
        this.f11948c = i2;
        this.f11949d = str2;
        this.f11950e = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QKVideo)) {
            return false;
        }
        QKVideo bVar = (QKVideo) obj;
        return this.f11946a == bVar.f11946a && C5964j.m2157a(this.f11947b, bVar.f11947b) && this.f11948c == bVar.f11948c && C5964j.m2157a(this.f11949d, bVar.f11949d) && C5964j.m2157a(this.f11950e, bVar.f11950e);
    }

    public int hashCode() {
        return this.f11950e.hashCode() + outline.m3647S(this.f11949d, outline.m3637b(this.f11948c, outline.m3647S(this.f11947b, Integer.hashCode(this.f11946a) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QKVideo(id=");
        T.append(this.f11946a);
        T.append(", videoName=");
        T.append(this.f11947b);
        T.append(", sortId=");
        T.append(this.f11948c);
        T.append(", cover=");
        T.append(this.f11949d);
        T.append(", videoUrl=");
        return outline.m3654L(T, this.f11950e, ')');
    }
}
