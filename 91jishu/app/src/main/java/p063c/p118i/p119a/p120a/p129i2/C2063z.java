package p063c.p118i.p119a.p120a.p129i2;

/* renamed from: c.i.a.a.i2.z */
/* loaded from: classes.dex */
public final class C2063z {

    /* renamed from: a */
    public static final C2063z f9032a = new C2063z(0, 0);

    /* renamed from: b */
    public final long f9033b;

    /* renamed from: c */
    public final long f9034c;

    public C2063z(long j, long j2) {
        this.f9033b = j;
        this.f9034c = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2063z.class != obj.getClass()) {
            return false;
        }
        C2063z c2063z = (C2063z) obj;
        return this.f9033b == c2063z.f9033b && this.f9034c == c2063z.f9034c;
    }

    public int hashCode() {
        return (((int) this.f9033b) * 31) + ((int) this.f9034c);
    }

    public String toString() {
        long j = this.f9033b;
        long j2 = this.f9034c;
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(j);
        sb.append(", position=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
