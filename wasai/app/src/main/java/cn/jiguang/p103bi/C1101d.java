package cn.jiguang.p103bi;

/* renamed from: cn.jiguang.bi.d */
/* loaded from: classes.dex */
public class C1101d {

    /* renamed from: a */
    int f5808a = 0;

    /* renamed from: b */
    public long f5809b;

    /* renamed from: c */
    public String f5810c;

    /* renamed from: d */
    int f5811d;

    /* renamed from: e */
    int f5812e;

    /* renamed from: f */
    long f5813f;

    /* renamed from: g */
    byte[] f5814g;

    /* renamed from: h */
    long f5815h;

    /* renamed from: i */
    long f5816i;

    /* renamed from: j */
    boolean f5817j;

    public C1101d(long j, String str, int i, int i2, long j2, long j3, byte[] bArr) {
        this.f5809b = j;
        this.f5810c = str;
        this.f5811d = i;
        this.f5812e = i2;
        this.f5813f = j2;
        this.f5816i = j3;
        this.f5814g = bArr;
        if (j3 > 0) {
            this.f5817j = true;
        }
    }

    /* renamed from: a */
    public void m19973a() {
        this.f5808a++;
    }

    public String toString() {
        return "InnerRequest{times=" + this.f5808a + ", requestId=" + this.f5809b + ", sdkType='" + this.f5810c + "', command=" + this.f5811d + ", ver=" + this.f5812e + ", rid=" + this.f5813f + ", reqeustTime=" + this.f5815h + ", timeout=" + this.f5816i + '}';
    }
}
