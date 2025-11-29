package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ai */
/* loaded from: classes.dex */
public final class WifiParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23768a;

    /* renamed from: b */
    private final String f23769b;

    /* renamed from: c */
    private final String f23770c;

    /* renamed from: d */
    private final boolean f23771d;

    /* renamed from: e */
    private final String f23772e;

    /* renamed from: f */
    private final String f23773f;

    /* renamed from: g */
    private final String f23774g;

    /* renamed from: h */
    private final String f23775h;

    public WifiParsedResult(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public WifiParsedResult(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, z, null, null, null, null);
    }

    public WifiParsedResult(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f23768a = str2;
        this.f23769b = str;
        this.f23770c = str3;
        this.f23771d = z;
        this.f23772e = str4;
        this.f23773f = str5;
        this.f23774g = str6;
        this.f23775h = str7;
    }

    /* renamed from: a */
    public String m13261a() {
        return this.f23768a;
    }

    /* renamed from: b */
    public String m13260b() {
        return this.f23769b;
    }

    /* renamed from: c */
    public String m13259c() {
        return this.f23770c;
    }

    /* renamed from: d */
    public boolean m13258d() {
        return this.f23771d;
    }

    /* renamed from: e */
    public String m13257e() {
        return this.f23772e;
    }

    /* renamed from: f */
    public String m13256f() {
        return this.f23773f;
    }

    /* renamed from: g */
    public String m13255g() {
        return this.f23774g;
    }

    /* renamed from: h */
    public String m13254h() {
        return this.f23775h;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(80);
        m13173a(this.f23768a, sb);
        m13173a(this.f23769b, sb);
        m13173a(this.f23770c, sb);
        m13173a(Boolean.toString(this.f23771d), sb);
        return sb.toString();
    }
}
