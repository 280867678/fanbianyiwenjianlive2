package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ag */
/* loaded from: classes.dex */
public final class VINParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23757a;

    /* renamed from: b */
    private final String f23758b;

    /* renamed from: c */
    private final String f23759c;

    /* renamed from: d */
    private final String f23760d;

    /* renamed from: e */
    private final String f23761e;

    /* renamed from: f */
    private final String f23762f;

    /* renamed from: g */
    private final int f23763g;

    /* renamed from: h */
    private final char f23764h;

    /* renamed from: i */
    private final String f23765i;

    public VINParsedResult(String str, String str2, String str3, String str4, String str5, String str6, int i, char c, String str7) {
        super(ParsedResultType.VIN);
        this.f23757a = str;
        this.f23758b = str2;
        this.f23759c = str3;
        this.f23760d = str4;
        this.f23761e = str5;
        this.f23762f = str6;
        this.f23763g = i;
        this.f23764h = c;
        this.f23765i = str7;
    }

    /* renamed from: a */
    public String m13277a() {
        return this.f23757a;
    }

    /* renamed from: b */
    public String m13276b() {
        return this.f23758b;
    }

    /* renamed from: c */
    public String m13275c() {
        return this.f23759c;
    }

    /* renamed from: d */
    public String m13274d() {
        return this.f23760d;
    }

    /* renamed from: e */
    public String m13273e() {
        return this.f23761e;
    }

    /* renamed from: f */
    public String m13272f() {
        return this.f23762f;
    }

    /* renamed from: g */
    public int m13271g() {
        return this.f23763g;
    }

    /* renamed from: h */
    public char m13270h() {
        return this.f23764h;
    }

    /* renamed from: i */
    public String m13269i() {
        return this.f23765i;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f23758b);
        sb.append(' ');
        sb.append(this.f23759c);
        sb.append(' ');
        sb.append(this.f23760d);
        sb.append('\n');
        String str = this.f23761e;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.f23763g);
        sb.append(' ');
        sb.append(this.f23764h);
        sb.append(' ');
        sb.append(this.f23765i);
        sb.append('\n');
        return sb.toString();
    }
}
