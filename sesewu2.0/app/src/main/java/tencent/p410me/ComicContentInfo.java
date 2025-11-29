package tencent.p410me;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.me.b */
/* loaded from: classes.dex */
public final class ComicContentInfo {

    /* renamed from: a */
    public final int f13750a;

    /* renamed from: b */
    public final String f13751b;

    /* renamed from: c */
    public final String f13752c;

    /* renamed from: d */
    public final int f13753d;

    public ComicContentInfo(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "imgUrl");
        C5964j.m2153e(str2, "currentChapter");
        this.f13750a = i;
        this.f13751b = str;
        this.f13752c = str2;
        this.f13753d = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicContentInfo)) {
            return false;
        }
        ComicContentInfo bVar = (ComicContentInfo) obj;
        return this.f13750a == bVar.f13750a && C5964j.m2157a(this.f13751b, bVar.f13751b) && C5964j.m2157a(this.f13752c, bVar.f13752c) && this.f13753d == bVar.f13753d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f13753d) + outline.m3647S(this.f13752c, outline.m3647S(this.f13751b, Integer.hashCode(this.f13750a) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ComicContentInfo(index=");
        T.append(this.f13750a);
        T.append(", imgUrl=");
        T.append(this.f13751b);
        T.append(", currentChapter=");
        T.append(this.f13752c);
        T.append(", chapterPicSize=");
        return outline.m3658H(T, this.f13753d, ')');
    }
}
