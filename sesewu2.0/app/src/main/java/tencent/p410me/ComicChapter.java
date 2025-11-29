package tencent.p410me;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.me.a */
/* loaded from: classes.dex */
public final class ComicChapter {

    /* renamed from: a */
    public final String f13748a;

    /* renamed from: b */
    public final String f13749b;

    public ComicChapter(String str, String str2) {
        C5964j.m2153e(str, "chapterName");
        C5964j.m2153e(str2, "requestContentParam");
        this.f13748a = str;
        this.f13749b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicChapter)) {
            return false;
        }
        ComicChapter aVar = (ComicChapter) obj;
        return C5964j.m2157a(this.f13748a, aVar.f13748a) && C5964j.m2157a(this.f13749b, aVar.f13749b);
    }

    public int hashCode() {
        return this.f13749b.hashCode() + (this.f13748a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ComicChapter(chapterName=");
        T.append(this.f13748a);
        T.append(", requestContentParam=");
        return outline.m3654L(T, this.f13749b, ')');
    }
}
