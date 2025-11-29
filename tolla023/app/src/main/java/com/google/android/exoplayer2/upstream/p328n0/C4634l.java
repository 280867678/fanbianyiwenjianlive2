package com.google.android.exoplayer2.upstream.p328n0;

import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.n0.l */
/* loaded from: classes.dex */
public class C4634l implements Comparable<C4634l> {

    /* renamed from: a */
    public final String f17651a;

    /* renamed from: b */
    public final long f17652b;

    /* renamed from: c */
    public final long f17653c;

    /* renamed from: d */
    public final boolean f17654d;

    /* renamed from: e */
    public final File f17655e;

    /* renamed from: f */
    public final long f17656f;

    public C4634l(String str, long j, long j2, long j3, File file) {
        this.f17651a = str;
        this.f17652b = j;
        this.f17653c = j2;
        this.f17654d = file != null;
        this.f17655e = file;
        this.f17656f = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(C4634l c4634l) {
        if (!this.f17651a.equals(c4634l.f17651a)) {
            return this.f17651a.compareTo(c4634l.f17651a);
        }
        int i = ((this.f17652b - c4634l.f17652b) > 0L ? 1 : ((this.f17652b - c4634l.f17652b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }

    /* renamed from: b */
    public boolean m12062b() {
        return !this.f17654d;
    }

    /* renamed from: c */
    public boolean m12061c() {
        return this.f17653c == -1;
    }

    public String toString() {
        long j = this.f17652b;
        long j2 = this.f17653c;
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
