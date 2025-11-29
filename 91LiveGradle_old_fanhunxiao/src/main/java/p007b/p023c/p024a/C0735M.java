package p007b.p023c.p024a;

/* renamed from: b.c.a.M */
public class C0735M {

    /* renamed from: a */
    public String f400a;

    /* renamed from: b */
    public String f401b;

    /* renamed from: c */
    public int f402c;

    /* renamed from: d */
    public String f403d;

    /* renamed from: e */
    public int f404e;

    /* renamed from: f */
    public String f405f;

    /* renamed from: g */
    public String f406g;

    /* renamed from: h */
    public boolean f407h = true;

    /* renamed from: i */
    public int f408i = 0;

    /* renamed from: j */
    public int f409j = 0;

    /* renamed from: k */
    public int f410k = 0;

    /* renamed from: l */
    public long f411l = 0;

    public C0735M(String str, String str2, int i, String str3, int i2, String str4, String str5) {
        this.f400a = str;
        this.f401b = str2;
        this.f402c = i;
        this.f403d = str3;
        this.f404e = i2;
        this.f406g = str4;
        this.f405f = str5;
    }

    public String toString() {
        return String.format("P2PId:%s localAddr:%s:%d natAddr:%s:%d", this.f400a, this.f401b, Integer.valueOf(this.f402c), this.f403d, Integer.valueOf(this.f404e));
    }
}
