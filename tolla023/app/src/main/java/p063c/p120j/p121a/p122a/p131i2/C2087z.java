package p063c.p120j.p121a.p122a.p131i2;

/* renamed from: c.j.a.a.i2.z */
/* loaded from: classes.dex */
public final class C2087z {

    /* renamed from: a */
    public static final C2087z f9060a = new C2087z(0, 0);

    /* renamed from: b */
    public final long f9061b;

    /* renamed from: c */
    public final long f9062c;

    public C2087z(long j, long j2) {
        this.f9061b = j;
        this.f9062c = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2087z.class != obj.getClass()) {
            return false;
        }
        C2087z c2087z = (C2087z) obj;
        return this.f9061b == c2087z.f9061b && this.f9062c == c2087z.f9062c;
    }

    public int hashCode() {
        return (((int) this.f9061b) * 31) + ((int) this.f9062c);
    }

    public String toString() {
        long j = this.f9061b;
        long j2 = this.f9062c;
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(j);
        sb.append(", position=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
