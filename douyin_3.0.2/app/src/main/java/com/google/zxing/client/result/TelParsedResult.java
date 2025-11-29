package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.y */
/* loaded from: classes.dex */
public final class TelParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23848a;

    /* renamed from: b */
    private final String f23849b;

    /* renamed from: c */
    private final String f23850c;

    public TelParsedResult(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f23848a = str;
        this.f23849b = str2;
        this.f23850c = str3;
    }

    /* renamed from: a */
    public String m13143a() {
        return this.f23848a;
    }

    /* renamed from: b */
    public String m13142b() {
        return this.f23849b;
    }

    /* renamed from: c */
    public String m13141c() {
        return this.f23850c;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(20);
        m13173a(this.f23848a, sb);
        m13173a(this.f23850c, sb);
        return sb.toString();
    }
}
