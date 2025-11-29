package tencent.p740x3;

/* renamed from: tencent.x3.v */
/* loaded from: classes.dex */
public final class C6615v {

    /* renamed from: a */
    public final boolean f24681a;

    /* renamed from: b */
    public final EnumC6616a f24682b;

    /* renamed from: c */
    public final String f24683c;

    /* renamed from: d */
    public final String f24684d;

    /* renamed from: e */
    public final String f24685e;

    /* renamed from: f */
    public final String f24686f;

    /* renamed from: g */
    public final String f24687g;

    /* renamed from: h */
    public final String f24688h;

    /* renamed from: i */
    public final int f24689i;

    /* renamed from: tencent.x3.v$a */
    /* loaded from: classes.dex */
    public enum EnumC6616a {
        NONE_OR_UNKNOWN(0),
        NETWORK_AVAILABLE(1),
        WIFI(2),
        CELL(3);
        

        /* renamed from: e */
        public int f24695e;

        EnumC6616a(int i) {
            this.f24695e = i;
        }
    }

    public C6615v(EnumC6616a aVar, boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f24681a = z;
        this.f24682b = aVar;
        this.f24683c = str;
        this.f24684d = str2;
        this.f24685e = str3;
        this.f24686f = str4;
        this.f24687g = str5;
        this.f24688h = str6;
        this.f24689i = i;
    }
}
