package p063c.p118i.p119a.p120a.p129i2;

/* renamed from: c.i.a.a.i2.z */
/* loaded from: classes.dex */
public final class C2045z {

    /* renamed from: a */
    public static final C2045z f9026a = new C2045z(0, 0);

    /* renamed from: b */
    public final long f9027b;

    /* renamed from: c */
    public final long f9028c;

    public C2045z(long j, long j2) {
        this.f9027b = j;
        this.f9028c = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2045z.class != obj.getClass()) {
            return false;
        }
        C2045z c2045z = (C2045z) obj;
        return this.f9027b == c2045z.f9027b && this.f9028c == c2045z.f9028c;
    }

    public int hashCode() {
        return (((int) this.f9027b) * 31) + ((int) this.f9028c);
    }

    public String toString() {
        long j = this.f9027b;
        long j2 = this.f9028c;
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(j);
        sb.append(", position=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
