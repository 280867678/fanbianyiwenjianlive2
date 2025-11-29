package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ai */
/* loaded from: classes2.dex */
public final class WifiParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25794a;

    /* renamed from: b */
    private final String f25795b;

    /* renamed from: c */
    private final String f25796c;

    /* renamed from: d */
    private final boolean f25797d;

    /* renamed from: e */
    private final String f25798e;

    /* renamed from: f */
    private final String f25799f;

    /* renamed from: g */
    private final String f25800g;

    /* renamed from: h */
    private final String f25801h;

    public WifiParsedResult(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public WifiParsedResult(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, z, null, null, null, null);
    }

    public WifiParsedResult(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f25794a = str2;
        this.f25795b = str;
        this.f25796c = str3;
        this.f25797d = z;
        this.f25798e = str4;
        this.f25799f = str5;
        this.f25800g = str6;
        this.f25801h = str7;
    }

    /* renamed from: a */
    public String m15846a() {
        return this.f25794a;
    }

    /* renamed from: b */
    public String m15845b() {
        return this.f25795b;
    }

    /* renamed from: c */
    public String m15844c() {
        return this.f25796c;
    }

    /* renamed from: d */
    public boolean m15843d() {
        return this.f25797d;
    }

    /* renamed from: e */
    public String m15842e() {
        return this.f25798e;
    }

    /* renamed from: f */
    public String m15841f() {
        return this.f25799f;
    }

    /* renamed from: g */
    public String m15840g() {
        return this.f25800g;
    }

    /* renamed from: h */
    public String m15839h() {
        return this.f25801h;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(80);
        m15758a(this.f25794a, sb);
        m15758a(this.f25795b, sb);
        m15758a(this.f25796c, sb);
        m15758a(Boolean.toString(this.f25797d), sb);
        return sb.toString();
    }
}
