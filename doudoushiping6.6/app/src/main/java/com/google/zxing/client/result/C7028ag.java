package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.ag */
/* loaded from: classes4.dex */
public final class C7028ag extends AbstractC7047q {

    /* renamed from: a */
    private final String f23110a;

    /* renamed from: b */
    private final String f23111b;

    /* renamed from: c */
    private final String f23112c;

    /* renamed from: d */
    private final String f23113d;

    /* renamed from: e */
    private final String f23114e;

    /* renamed from: f */
    private final String f23115f;

    /* renamed from: g */
    private final int f23116g;

    /* renamed from: h */
    private final char f23117h;

    /* renamed from: i */
    private final String f23118i;

    public C7028ag(String str, String str2, String str3, String str4, String str5, String str6, int i, char c, String str7) {
        super(ParsedResultType.VIN);
        this.f23110a = str;
        this.f23111b = str2;
        this.f23112c = str3;
        this.f23113d = str4;
        this.f23114e = str5;
        this.f23115f = str6;
        this.f23116g = i;
        this.f23117h = c;
        this.f23118i = str7;
    }

    /* renamed from: a */
    public String m46964a() {
        return this.f23110a;
    }

    /* renamed from: b */
    public String m46963b() {
        return this.f23111b;
    }

    /* renamed from: c */
    public String m46962c() {
        return this.f23112c;
    }

    /* renamed from: d */
    public String m46961d() {
        return this.f23113d;
    }

    /* renamed from: e */
    public String m46960e() {
        return this.f23114e;
    }

    /* renamed from: f */
    public String m46959f() {
        return this.f23115f;
    }

    /* renamed from: g */
    public int m46958g() {
        return this.f23116g;
    }

    /* renamed from: h */
    public char m46957h() {
        return this.f23117h;
    }

    /* renamed from: i */
    public String m46956i() {
        return this.f23118i;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f23111b);
        sb.append(' ');
        sb.append(this.f23112c);
        sb.append(' ');
        sb.append(this.f23113d);
        sb.append('\n');
        String str = this.f23114e;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.f23116g);
        sb.append(' ');
        sb.append(this.f23117h);
        sb.append(' ');
        sb.append(this.f23118i);
        sb.append('\n');
        return sb.toString();
    }
}
