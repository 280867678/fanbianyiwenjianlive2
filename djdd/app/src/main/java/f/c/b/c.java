package f.c.b;

/* compiled from: ApiLockHelper.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private String f11479a;

    /* renamed from: b  reason: collision with root package name */
    public long f11480b;

    /* renamed from: c  reason: collision with root package name */
    public long f11481c;

    public c(String str, long j2, long j3) {
        this.f11479a = str;
        this.f11480b = j2;
        this.f11481c = j3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LockedEntity [key=");
        sb.append(this.f11479a);
        sb.append(", lockStartTime=");
        sb.append(this.f11480b);
        sb.append(", lockInterval=");
        sb.append(this.f11481c);
        sb.append("]");
        return sb.toString();
    }
}
