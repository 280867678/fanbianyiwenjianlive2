package tencent.p324jl;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jl.d */
/* loaded from: classes.dex */
public final class SGVideo {

    /* renamed from: a */
    public final int f11953a;

    /* renamed from: b */
    public final String f11954b;

    /* renamed from: c */
    public final int f11955c;

    /* renamed from: d */
    public final String f11956d;

    public SGVideo(int i, String str, int i2, String str2) {
        C5964j.m2153e(str, "videoName");
        C5964j.m2153e(str2, "cover");
        this.f11953a = i;
        this.f11954b = str;
        this.f11955c = i2;
        this.f11956d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideo)) {
            return false;
        }
        SGVideo dVar = (SGVideo) obj;
        return this.f11953a == dVar.f11953a && C5964j.m2157a(this.f11954b, dVar.f11954b) && this.f11955c == dVar.f11955c && C5964j.m2157a(this.f11956d, dVar.f11956d);
    }

    public int hashCode() {
        return this.f11956d.hashCode() + outline.m3637b(this.f11955c, outline.m3647S(this.f11954b, Integer.hashCode(this.f11953a) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGVideo(id=");
        T.append(this.f11953a);
        T.append(", videoName=");
        T.append(this.f11954b);
        T.append(", sortId=");
        T.append(this.f11955c);
        T.append(", cover=");
        return outline.m3654L(T, this.f11956d, ')');
    }
}
