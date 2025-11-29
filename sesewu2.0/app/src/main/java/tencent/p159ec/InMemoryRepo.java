package tencent.p159ec;

/* renamed from: tencent.ec.a */
/* loaded from: classes.dex */
public class InMemoryRepo {

    /* renamed from: j */
    public static InMemoryRepo f8448j;

    /* renamed from: a */
    public String f8449a = "";

    /* renamed from: b */
    public String f8450b = "";

    /* renamed from: c */
    public int f8451c = 8;

    /* renamed from: d */
    public String f8452d = "";

    /* renamed from: e */
    public String f8453e = "";

    /* renamed from: f */
    public String f8454f = "";

    /* renamed from: g */
    public byte[] f8455g = new byte[0];

    /* renamed from: h */
    public String f8456h = "";

    /* renamed from: i */
    public int f8457i = -1;

    /* renamed from: a */
    public static InMemoryRepo m8890a() {
        if (f8448j == null) {
            synchronized (InMemoryRepo.class) {
                if (f8448j == null) {
                    f8448j = new InMemoryRepo();
                }
            }
        }
        return f8448j;
    }
}
