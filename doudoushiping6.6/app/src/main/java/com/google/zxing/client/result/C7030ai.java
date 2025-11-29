package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ai */
/* loaded from: classes4.dex */
public final class C7030ai extends AbstractC7047q {

    /* renamed from: a */
    private final String f23121a;

    /* renamed from: b */
    private final String f23122b;

    /* renamed from: c */
    private final String f23123c;

    /* renamed from: d */
    private final boolean f23124d;

    /* renamed from: e */
    private final String f23125e;

    /* renamed from: f */
    private final String f23126f;

    /* renamed from: g */
    private final String f23127g;

    /* renamed from: h */
    private final String f23128h;

    public C7030ai(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public C7030ai(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, z, null, null, null, null);
    }

    public C7030ai(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f23121a = str2;
        this.f23122b = str;
        this.f23123c = str3;
        this.f23124d = z;
        this.f23125e = str4;
        this.f23126f = str5;
        this.f23127g = str6;
        this.f23128h = str7;
    }

    /* renamed from: a */
    public String m46948a() {
        return this.f23121a;
    }

    /* renamed from: b */
    public String m46947b() {
        return this.f23122b;
    }

    /* renamed from: c */
    public String m46946c() {
        return this.f23123c;
    }

    /* renamed from: d */
    public boolean m46945d() {
        return this.f23124d;
    }

    /* renamed from: e */
    public String m46944e() {
        return this.f23125e;
    }

    /* renamed from: f */
    public String m46943f() {
        return this.f23126f;
    }

    /* renamed from: g */
    public String m46942g() {
        return this.f23127g;
    }

    /* renamed from: h */
    public String m46941h() {
        return this.f23128h;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(80);
        m46862a(this.f23121a, sb);
        m46862a(this.f23122b, sb);
        m46862a(this.f23123c, sb);
        m46862a(Boolean.toString(this.f23124d), sb);
        return sb.toString();
    }
}
