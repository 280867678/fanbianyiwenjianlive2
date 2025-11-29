package tencent.p120d5;

import tencent.p583s1.outline;

/* renamed from: tencent.d5.s */
/* loaded from: classes.dex */
public final class SeekPoint {

    /* renamed from: c */
    public static final SeekPoint f7294c = new SeekPoint(0, 0);

    /* renamed from: a */
    public final long f7295a;

    /* renamed from: b */
    public final long f7296b;

    public SeekPoint(long j, long j2) {
        this.f7295a = j;
        this.f7296b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekPoint.class != obj.getClass()) {
            return false;
        }
        SeekPoint sVar = (SeekPoint) obj;
        return this.f7295a == sVar.f7295a && this.f7296b == sVar.f7296b;
    }

    public int hashCode() {
        return (((int) this.f7295a) * 31) + ((int) this.f7296b);
    }

    public String toString() {
        long j = this.f7295a;
        long j2 = this.f7296b;
        StringBuilder Q = outline.m3649Q(60, "[timeUs=", j, ", position=");
        Q.append(j2);
        Q.append("]");
        return Q.toString();
    }
}
