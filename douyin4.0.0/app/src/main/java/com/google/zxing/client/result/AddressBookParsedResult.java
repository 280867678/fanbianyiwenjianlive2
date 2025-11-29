package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.d */
/* loaded from: classes2.dex */
public final class AddressBookParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f25802a;

    /* renamed from: b */
    private final String[] f25803b;

    /* renamed from: c */
    private final String f25804c;

    /* renamed from: d */
    private final String[] f25805d;

    /* renamed from: e */
    private final String[] f25806e;

    /* renamed from: f */
    private final String[] f25807f;

    /* renamed from: g */
    private final String[] f25808g;

    /* renamed from: h */
    private final String f25809h;

    /* renamed from: i */
    private final String f25810i;

    /* renamed from: j */
    private final String[] f25811j;

    /* renamed from: k */
    private final String[] f25812k;

    /* renamed from: l */
    private final String f25813l;

    /* renamed from: m */
    private final String f25814m;

    /* renamed from: n */
    private final String f25815n;

    /* renamed from: o */
    private final String[] f25816o;

    /* renamed from: p */
    private final String[] f25817p;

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
            this.f25802a = strArr;
            this.f25803b = strArr2;
            this.f25804c = str;
            this.f25805d = strArr3;
            this.f25806e = strArr4;
            this.f25807f = strArr5;
            this.f25808g = strArr6;
            this.f25809h = str2;
            this.f25810i = str3;
            this.f25811j = strArr7;
            this.f25812k = strArr8;
            this.f25813l = str4;
            this.f25814m = str5;
            this.f25815n = str6;
            this.f25816o = strArr9;
            this.f25817p = strArr10;
        } else {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
    }

    /* renamed from: a */
    public String[] m15833a() {
        return this.f25802a;
    }

    /* renamed from: b */
    public String[] m15832b() {
        return this.f25803b;
    }

    /* renamed from: c */
    public String m15831c() {
        return this.f25804c;
    }

    /* renamed from: d */
    public String[] m15830d() {
        return this.f25805d;
    }

    /* renamed from: e */
    public String[] m15829e() {
        return this.f25806e;
    }

    /* renamed from: f */
    public String[] m15828f() {
        return this.f25807f;
    }

    /* renamed from: g */
    public String[] m15827g() {
        return this.f25808g;
    }

    /* renamed from: h */
    public String m15826h() {
        return this.f25809h;
    }

    /* renamed from: i */
    public String m15825i() {
        return this.f25810i;
    }

    /* renamed from: j */
    public String[] m15824j() {
        return this.f25811j;
    }

    /* renamed from: k */
    public String[] m15823k() {
        return this.f25812k;
    }

    /* renamed from: l */
    public String m15822l() {
        return this.f25815n;
    }

    /* renamed from: m */
    public String m15821m() {
        return this.f25813l;
    }

    /* renamed from: n */
    public String[] m15820n() {
        return this.f25816o;
    }

    /* renamed from: o */
    public String m15819o() {
        return this.f25814m;
    }

    /* renamed from: p */
    public String[] m15818p() {
        return this.f25817p;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(100);
        m15757a(this.f25802a, sb);
        m15757a(this.f25803b, sb);
        m15758a(this.f25804c, sb);
        m15758a(this.f25815n, sb);
        m15758a(this.f25813l, sb);
        m15757a(this.f25811j, sb);
        m15757a(this.f25805d, sb);
        m15757a(this.f25807f, sb);
        m15758a(this.f25809h, sb);
        m15757a(this.f25816o, sb);
        m15758a(this.f25814m, sb);
        m15757a(this.f25817p, sb);
        m15758a(this.f25810i, sb);
        return sb.toString();
    }
}
