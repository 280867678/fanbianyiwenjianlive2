package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.d */
/* loaded from: classes.dex */
public final class AddressBookParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f23776a;

    /* renamed from: b */
    private final String[] f23777b;

    /* renamed from: c */
    private final String f23778c;

    /* renamed from: d */
    private final String[] f23779d;

    /* renamed from: e */
    private final String[] f23780e;

    /* renamed from: f */
    private final String[] f23781f;

    /* renamed from: g */
    private final String[] f23782g;

    /* renamed from: h */
    private final String f23783h;

    /* renamed from: i */
    private final String f23784i;

    /* renamed from: j */
    private final String[] f23785j;

    /* renamed from: k */
    private final String[] f23786k;

    /* renamed from: l */
    private final String f23787l;

    /* renamed from: m */
    private final String f23788m;

    /* renamed from: n */
    private final String f23789n;

    /* renamed from: o */
    private final String[] f23790o;

    /* renamed from: p */
    private final String[] f23791p;

    public AddressBookParsedResult(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    public AddressBookParsedResult(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        } else if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        } else if (strArr7 == null || strArr8 == null || strArr7.length == strArr8.length) {
            this.f23776a = strArr;
            this.f23777b = strArr2;
            this.f23778c = str;
            this.f23779d = strArr3;
            this.f23780e = strArr4;
            this.f23781f = strArr5;
            this.f23782g = strArr6;
            this.f23783h = str2;
            this.f23784i = str3;
            this.f23785j = strArr7;
            this.f23786k = strArr8;
            this.f23787l = str4;
            this.f23788m = str5;
            this.f23789n = str6;
            this.f23790o = strArr9;
            this.f23791p = strArr10;
        } else {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
    }

    /* renamed from: a */
    public String[] m13248a() {
        return this.f23776a;
    }

    /* renamed from: b */
    public String[] m13247b() {
        return this.f23777b;
    }

    /* renamed from: c */
    public String m13246c() {
        return this.f23778c;
    }

    /* renamed from: d */
    public String[] m13245d() {
        return this.f23779d;
    }

    /* renamed from: e */
    public String[] m13244e() {
        return this.f23780e;
    }

    /* renamed from: f */
    public String[] m13243f() {
        return this.f23781f;
    }

    /* renamed from: g */
    public String[] m13242g() {
        return this.f23782g;
    }

    /* renamed from: h */
    public String m13241h() {
        return this.f23783h;
    }

    /* renamed from: i */
    public String m13240i() {
        return this.f23784i;
    }

    /* renamed from: j */
    public String[] m13239j() {
        return this.f23785j;
    }

    /* renamed from: k */
    public String[] m13238k() {
        return this.f23786k;
    }

    /* renamed from: l */
    public String m13237l() {
        return this.f23789n;
    }

    /* renamed from: m */
    public String m13236m() {
        return this.f23787l;
    }

    /* renamed from: n */
    public String[] m13235n() {
        return this.f23790o;
    }

    /* renamed from: o */
    public String m13234o() {
        return this.f23788m;
    }

    /* renamed from: p */
    public String[] m13233p() {
        return this.f23791p;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(100);
        m13172a(this.f23776a, sb);
        m13172a(this.f23777b, sb);
        m13173a(this.f23778c, sb);
        m13173a(this.f23789n, sb);
        m13173a(this.f23787l, sb);
        m13172a(this.f23785j, sb);
        m13172a(this.f23779d, sb);
        m13172a(this.f23781f, sb);
        m13173a(this.f23783h, sb);
        m13172a(this.f23790o, sb);
        m13173a(this.f23788m, sb);
        m13172a(this.f23791p, sb);
        m13173a(this.f23784i, sb);
        return sb.toString();
    }
}
