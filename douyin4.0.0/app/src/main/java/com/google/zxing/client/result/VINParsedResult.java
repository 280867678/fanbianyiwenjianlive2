package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ag */
/* loaded from: classes2.dex */
public final class VINParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25783a;

    /* renamed from: b */
    private final String f25784b;

    /* renamed from: c */
    private final String f25785c;

    /* renamed from: d */
    private final String f25786d;

    /* renamed from: e */
    private final String f25787e;

    /* renamed from: f */
    private final String f25788f;

    /* renamed from: g */
    private final int f25789g;

    /* renamed from: h */
    private final char f25790h;

    /* renamed from: i */
    private final String f25791i;

    public VINParsedResult(String str, String str2, String str3, String str4, String str5, String str6, int i, char c, String str7) {
        super(ParsedResultType.VIN);
        this.f25783a = str;
        this.f25784b = str2;
        this.f25785c = str3;
        this.f25786d = str4;
        this.f25787e = str5;
        this.f25788f = str6;
        this.f25789g = i;
        this.f25790h = c;
        this.f25791i = str7;
    }

    /* renamed from: a */
    public String m15862a() {
        return this.f25783a;
    }

    /* renamed from: b */
    public String m15861b() {
        return this.f25784b;
    }

    /* renamed from: c */
    public String m15860c() {
        return this.f25785c;
    }

    /* renamed from: d */
    public String m15859d() {
        return this.f25786d;
    }

    /* renamed from: e */
    public String m15858e() {
        return this.f25787e;
    }

    /* renamed from: f */
    public String m15857f() {
        return this.f25788f;
    }

    /* renamed from: g */
    public int m15856g() {
        return this.f25789g;
    }

    /* renamed from: h */
    public char m15855h() {
        return this.f25790h;
    }

    /* renamed from: i */
    public String m15854i() {
        return this.f25791i;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f25784b);
        sb.append(' ');
        sb.append(this.f25785c);
        sb.append(' ');
        sb.append(this.f25786d);
        sb.append('\n');
        String str = this.f25787e;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.f25789g);
        sb.append(' ');
        sb.append(this.f25790h);
        sb.append(' ');
        sb.append(this.f25791i);
        sb.append('\n');
        return sb.toString();
    }
}
