package com.google.zxing.client.result;

/* compiled from: VINParsedResult.java */
/* loaded from: classes.dex */
public final class g0 extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7321b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7322c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7323d;
    private final String e;
    private final String f;
    private final String g;
    private final int h;
    private final char i;
    private final String j;

    public g0(String str, String str2, String str3, String str4, String str5, String str6, int i, char c2, String str7) {
        super(ParsedResultType.VIN);
        this.f7321b = str;
        this.f7322c = str2;
        this.f7323d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = i;
        this.i = c2;
        this.j = str7;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f7322c);
        sb.append(' ');
        sb.append(this.f7323d);
        sb.append(' ');
        sb.append(this.e);
        sb.append('\n');
        String str = this.f;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.h);
        sb.append(' ');
        sb.append(this.i);
        sb.append(' ');
        sb.append(this.j);
        sb.append('\n');
        return sb.toString();
    }

    public String c() {
        return this.f;
    }

    public int d() {
        return this.h;
    }

    public char e() {
        return this.i;
    }

    public String f() {
        return this.j;
    }

    public String g() {
        return this.f7321b;
    }

    public String h() {
        return this.g;
    }

    public String i() {
        return this.f7323d;
    }

    public String j() {
        return this.e;
    }

    public String k() {
        return this.f7322c;
    }
}
