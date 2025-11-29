package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.y */
/* loaded from: classes4.dex */
public final class C7055y extends AbstractC7047q {

    /* renamed from: a */
    private final String f23202a;

    /* renamed from: b */
    private final String f23203b;

    /* renamed from: c */
    private final String f23204c;

    public C7055y(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f23202a = str;
        this.f23203b = str2;
        this.f23204c = str3;
    }

    /* renamed from: a */
    public String m46832a() {
        return this.f23202a;
    }

    /* renamed from: b */
    public String m46831b() {
        return this.f23203b;
    }

    /* renamed from: c */
    public String m46830c() {
        return this.f23204c;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(20);
        m46862a(this.f23202a, sb);
        m46862a(this.f23204c, sb);
        return sb.toString();
    }
}
