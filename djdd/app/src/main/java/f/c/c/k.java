package f.c.c;

/* compiled from: MtopProgressEvent.java */
@Deprecated
/* loaded from: classes.dex */
public class k extends f {

    /* renamed from: a  reason: collision with root package name */
    String f11504a;

    /* renamed from: b  reason: collision with root package name */
    int f11505b;

    /* renamed from: c  reason: collision with root package name */
    int f11506c;

    /* renamed from: d  reason: collision with root package name */
    public String f11507d;

    public k(String str, int i2, int i3) {
        this.f11504a = str;
        this.f11505b = i2;
        this.f11506c = i3;
    }

    public String a() {
        return this.f11504a;
    }

    public int b() {
        return this.f11505b;
    }

    public int c() {
        return this.f11506c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("MtopProgressEvent [seqNo=");
        sb.append(this.f11507d);
        sb.append(", desc=");
        sb.append(this.f11504a);
        sb.append(", size=");
        sb.append(this.f11505b);
        sb.append(", total=");
        sb.append(this.f11506c);
        sb.append("]");
        return sb.toString();
    }
}
