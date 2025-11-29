package tencent.p306j3;

import tencent.p583s1.outline;

/* renamed from: tencent.j3.q */
/* loaded from: classes.dex */
public class SourceInfo {

    /* renamed from: a */
    public final String f11418a;

    /* renamed from: b */
    public final long f11419b;

    /* renamed from: c */
    public final String f11420c;

    public SourceInfo(String str, long j, String str2) {
        this.f11418a = str;
        this.f11419b = j;
        this.f11420c = str2;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SourceInfo{url='");
        outline.m3604r0(T, this.f11418a, '\'', ", length=");
        T.append(this.f11419b);
        T.append(", mime='");
        T.append(this.f11420c);
        T.append('\'');
        T.append('}');
        return T.toString();
    }
}
