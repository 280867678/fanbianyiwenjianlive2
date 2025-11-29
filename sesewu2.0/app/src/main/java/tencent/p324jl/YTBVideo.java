package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.h */
/* loaded from: classes.dex */
public final class YTBVideo {

    /* renamed from: a */
    public final int f11965a;

    /* renamed from: b */
    public final String f11966b;

    /* renamed from: c */
    public final int f11967c;

    /* renamed from: d */
    public final String f11968d;

    /* renamed from: e */
    public final String f11969e;

    public YTBVideo(int i, String str, int i2, String str2, String str3) {
        outline.m3612n0(str, "videoName", str2, "cover", str3, "videoUrl");
        this.f11965a = i;
        this.f11966b = str;
        this.f11967c = i2;
        this.f11968d = str2;
        this.f11969e = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTBVideo)) {
            return false;
        }
        YTBVideo hVar = (YTBVideo) obj;
        return this.f11965a == hVar.f11965a && C5964j.m2157a(this.f11966b, hVar.f11966b) && this.f11967c == hVar.f11967c && C5964j.m2157a(this.f11968d, hVar.f11968d) && C5964j.m2157a(this.f11969e, hVar.f11969e);
    }

    public int hashCode() {
        return this.f11969e.hashCode() + outline.m3647S(this.f11968d, outline.m3637b(this.f11967c, outline.m3647S(this.f11966b, Integer.hashCode(this.f11965a) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YTBVideo(id=");
        T.append(this.f11965a);
        T.append(", videoName=");
        T.append(this.f11966b);
        T.append(", sortId=");
        T.append(this.f11967c);
        T.append(", cover=");
        T.append(this.f11968d);
        T.append(", videoUrl=");
        return outline.m3654L(T, this.f11969e, ')');
    }
}
