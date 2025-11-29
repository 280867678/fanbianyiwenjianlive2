package tencent.p743x6;

import java.io.File;
import tencent.p583s1.outline;

/* renamed from: tencent.x6.j */
/* loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* renamed from: a */
    public final String f25266a;

    /* renamed from: b */
    public final long f25267b;

    /* renamed from: c */
    public final long f25268c;

    /* renamed from: d */
    public final boolean f25269d;

    /* renamed from: e */
    public final File f25270e;

    /* renamed from: f */
    public final long f25271f;

    public CacheSpan(String str, long j, long j2, long j3, File file) {
        this.f25266a = str;
        this.f25267b = j;
        this.f25268c = j2;
        this.f25269d = file != null;
        this.f25270e = file;
        this.f25271f = j3;
    }

    /* renamed from: a */
    public int compareTo(CacheSpan jVar) {
        if (!this.f25266a.equals(jVar.f25266a)) {
            return this.f25266a.compareTo(jVar.f25266a);
        }
        int i = ((this.f25267b - jVar.f25267b) > 0L ? 1 : ((this.f25267b - jVar.f25267b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }

    public String toString() {
        long j = this.f25267b;
        long j2 = this.f25268c;
        StringBuilder Q = outline.m3649Q(44, "[", j, ", ");
        Q.append(j2);
        Q.append("]");
        return Q.toString();
    }
}
