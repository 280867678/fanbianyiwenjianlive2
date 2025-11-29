package com.google.android.exoplayer2.upstream.p323n0;

import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.n0.l */
/* loaded from: classes.dex */
public class C4561l implements Comparable<C4561l> {

    /* renamed from: a */
    public final String f17478a;

    /* renamed from: b */
    public final long f17479b;

    /* renamed from: c */
    public final long f17480c;

    /* renamed from: d */
    public final boolean f17481d;

    /* renamed from: e */
    public final File f17482e;

    /* renamed from: f */
    public final long f17483f;

    public C4561l(String str, long j, long j2, long j3, File file) {
        this.f17478a = str;
        this.f17479b = j;
        this.f17480c = j2;
        this.f17481d = file != null;
        this.f17482e = file;
        this.f17483f = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(C4561l c4561l) {
        if (!this.f17478a.equals(c4561l.f17478a)) {
            return this.f17478a.compareTo(c4561l.f17478a);
        }
        int i = ((this.f17479b - c4561l.f17479b) > 0L ? 1 : ((this.f17479b - c4561l.f17479b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }

    /* renamed from: b */
    public boolean m11152b() {
        return !this.f17481d;
    }

    /* renamed from: c */
    public boolean m11151c() {
        return this.f17480c == -1;
    }

    public String toString() {
        long j = this.f17479b;
        long j2 = this.f17480c;
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
