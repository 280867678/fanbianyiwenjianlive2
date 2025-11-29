package com.google.android.exoplayer2.upstream.p324n0;

import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.n0.l */
/* loaded from: classes.dex */
public class C4539l implements Comparable<C4539l> {

    /* renamed from: a */
    public final String f17465a;

    /* renamed from: b */
    public final long f17466b;

    /* renamed from: c */
    public final long f17467c;

    /* renamed from: d */
    public final boolean f17468d;

    /* renamed from: e */
    public final File f17469e;

    /* renamed from: f */
    public final long f17470f;

    public C4539l(String str, long j, long j2, long j3, File file) {
        this.f17465a = str;
        this.f17466b = j;
        this.f17467c = j2;
        this.f17468d = file != null;
        this.f17469e = file;
        this.f17470f = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(C4539l c4539l) {
        if (!this.f17465a.equals(c4539l.f17465a)) {
            return this.f17465a.compareTo(c4539l.f17465a);
        }
        int i = ((this.f17466b - c4539l.f17466b) > 0L ? 1 : ((this.f17466b - c4539l.f17466b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }

    /* renamed from: b */
    public boolean mo15800b() {
        return !this.f17468d;
    }

    /* renamed from: c */
    public boolean mo15801c() {
        return this.f17467c == -1;
    }

    public String toString() {
        long j = this.f17466b;
        long j2 = this.f17467c;
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
