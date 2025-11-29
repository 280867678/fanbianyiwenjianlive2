package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.h */
/* loaded from: classes.dex */
public final class EmailAddressParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f23806a;

    /* renamed from: b */
    private final String[] f23807b;

    /* renamed from: c */
    private final String[] f23808c;

    /* renamed from: d */
    private final String f23809d;

    /* renamed from: e */
    private final String f23810e;

    @Deprecated
    /* renamed from: g */
    public String m13205g() {
        return "mailto:";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EmailAddressParsedResult(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EmailAddressParsedResult(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f23806a = strArr;
        this.f23807b = strArr2;
        this.f23808c = strArr3;
        this.f23809d = str;
        this.f23810e = str2;
    }

    @Deprecated
    /* renamed from: a */
    public String m13211a() {
        String[] strArr = this.f23806a;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    /* renamed from: b */
    public String[] m13210b() {
        return this.f23806a;
    }

    /* renamed from: c */
    public String[] m13209c() {
        return this.f23807b;
    }

    /* renamed from: d */
    public String[] m13208d() {
        return this.f23808c;
    }

    /* renamed from: e */
    public String m13207e() {
        return this.f23809d;
    }

    /* renamed from: f */
    public String m13206f() {
        return this.f23810e;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(30);
        m13172a(this.f23806a, sb);
        m13172a(this.f23807b, sb);
        m13172a(this.f23808c, sb);
        m13173a(this.f23809d, sb);
        m13173a(this.f23810e, sb);
        return sb.toString();
    }
}
