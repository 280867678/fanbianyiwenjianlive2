package com.google.zxing.client.result;

/* compiled from: WifiParsedResult.java */
/* loaded from: classes.dex */
public final class i0 extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7327b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7328c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7329d;
    private final boolean e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;

    public i0(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(80);
        q.a(this.f7327b, sb);
        q.a(this.f7328c, sb);
        q.a(this.f7329d, sb);
        q.a(Boolean.toString(this.e), sb);
        return sb.toString();
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.f7328c;
    }

    public String g() {
        return this.f7329d;
    }

    public String h() {
        return this.i;
    }

    public String i() {
        return this.f7327b;
    }

    public boolean j() {
        return this.e;
    }

    public i0(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, z, null, null, null, null);
    }

    public i0(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f7327b = str2;
        this.f7328c = str;
        this.f7329d = str3;
        this.e = z;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }
}
