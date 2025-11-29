package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.d */
/* loaded from: classes4.dex */
public final class C7034d extends AbstractC7047q {

    /* renamed from: a */
    private final String[] f23129a;

    /* renamed from: b */
    private final String[] f23130b;

    /* renamed from: c */
    private final String f23131c;

    /* renamed from: d */
    private final String[] f23132d;

    /* renamed from: e */
    private final String[] f23133e;

    /* renamed from: f */
    private final String[] f23134f;

    /* renamed from: g */
    private final String[] f23135g;

    /* renamed from: h */
    private final String f23136h;

    /* renamed from: i */
    private final String f23137i;

    /* renamed from: j */
    private final String[] f23138j;

    /* renamed from: k */
    private final String[] f23139k;

    /* renamed from: l */
    private final String f23140l;

    /* renamed from: m */
    private final String f23141m;

    /* renamed from: n */
    private final String f23142n;

    /* renamed from: o */
    private final String[] f23143o;

    /* renamed from: p */
    private final String[] f23144p;

    public C7034d(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    public C7034d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        } else if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        } else if (strArr7 == null || strArr8 == null || strArr7.length == strArr8.length) {
            this.f23129a = strArr;
            this.f23130b = strArr2;
            this.f23131c = str;
            this.f23132d = strArr3;
            this.f23133e = strArr4;
            this.f23134f = strArr5;
            this.f23135g = strArr6;
            this.f23136h = str2;
            this.f23137i = str3;
            this.f23138j = strArr7;
            this.f23139k = strArr8;
            this.f23140l = str4;
            this.f23141m = str5;
            this.f23142n = str6;
            this.f23143o = strArr9;
            this.f23144p = strArr10;
        } else {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
    }

    /* renamed from: a */
    public String[] m46935a() {
        return this.f23129a;
    }

    /* renamed from: b */
    public String[] m46934b() {
        return this.f23130b;
    }

    /* renamed from: c */
    public String m46933c() {
        return this.f23131c;
    }

    /* renamed from: d */
    public String[] m46932d() {
        return this.f23132d;
    }

    /* renamed from: e */
    public String[] m46931e() {
        return this.f23133e;
    }

    /* renamed from: f */
    public String[] m46930f() {
        return this.f23134f;
    }

    /* renamed from: g */
    public String[] m46929g() {
        return this.f23135g;
    }

    /* renamed from: h */
    public String m46928h() {
        return this.f23136h;
    }

    /* renamed from: i */
    public String m46927i() {
        return this.f23137i;
    }

    /* renamed from: j */
    public String[] m46926j() {
        return this.f23138j;
    }

    /* renamed from: k */
    public String[] m46925k() {
        return this.f23139k;
    }

    /* renamed from: l */
    public String m46924l() {
        return this.f23142n;
    }

    /* renamed from: m */
    public String m46923m() {
        return this.f23140l;
    }

    /* renamed from: n */
    public String[] m46922n() {
        return this.f23143o;
    }

    /* renamed from: o */
    public String m46921o() {
        return this.f23141m;
    }

    /* renamed from: p */
    public String[] m46920p() {
        return this.f23144p;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(100);
        m46861a(this.f23129a, sb);
        m46861a(this.f23130b, sb);
        m46862a(this.f23131c, sb);
        m46862a(this.f23142n, sb);
        m46862a(this.f23140l, sb);
        m46861a(this.f23138j, sb);
        m46861a(this.f23132d, sb);
        m46861a(this.f23134f, sb);
        m46862a(this.f23136h, sb);
        m46861a(this.f23143o, sb);
        m46862a(this.f23141m, sb);
        m46861a(this.f23144p, sb);
        m46862a(this.f23137i, sb);
        return sb.toString();
    }
}
