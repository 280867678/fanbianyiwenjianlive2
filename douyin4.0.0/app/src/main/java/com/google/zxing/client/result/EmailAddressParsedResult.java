package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.h */
/* loaded from: classes2.dex */
public final class EmailAddressParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String[] f25832a;

    /* renamed from: b */
    private final String[] f25833b;

    /* renamed from: c */
    private final String[] f25834c;

    /* renamed from: d */
    private final String f25835d;

    /* renamed from: e */
    private final String f25836e;

    @Deprecated
    /* renamed from: g */
    public String m15790g() {
        return "mailto:";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EmailAddressParsedResult(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EmailAddressParsedResult(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f25832a = strArr;
        this.f25833b = strArr2;
        this.f25834c = strArr3;
        this.f25835d = str;
        this.f25836e = str2;
    }

    @Deprecated
    /* renamed from: a */
    public String m15796a() {
        String[] strArr = this.f25832a;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    /* renamed from: b */
    public String[] m15795b() {
        return this.f25832a;
    }

    /* renamed from: c */
    public String[] m15794c() {
        return this.f25833b;
    }

    /* renamed from: d */
    public String[] m15793d() {
        return this.f25834c;
    }

    /* renamed from: e */
    public String m15792e() {
        return this.f25835d;
    }

    /* renamed from: f */
    public String m15791f() {
        return this.f25836e;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(30);
        m15757a(this.f25832a, sb);
        m15757a(this.f25833b, sb);
        m15757a(this.f25834c, sb);
        m15758a(this.f25835d, sb);
        m15758a(this.f25836e, sb);
        return sb.toString();
    }
}
