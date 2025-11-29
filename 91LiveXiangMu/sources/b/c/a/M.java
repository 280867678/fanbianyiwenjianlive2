package b.c.a;

/* loaded from: classes2.dex */
public class M {

    /* renamed from: a  reason: collision with root package name */
    public String f144a;

    /* renamed from: b  reason: collision with root package name */
    public String f145b;
    public int c;
    public String d;
    public int e;
    public String f;
    public String g;
    public boolean h = true;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public long l = 0;

    public M(String str, String str2, int i, String str3, int i2, String str4, String str5) {
        this.f144a = str;
        this.f145b = str2;
        this.c = i;
        this.d = str3;
        this.e = i2;
        this.g = str4;
        this.f = str5;
    }

    public String toString() {
        return String.format("P2PId:%s localAddr:%s:%d natAddr:%s:%d", this.f144a, this.f145b, Integer.valueOf(this.c), this.d, Integer.valueOf(this.e));
    }
}
