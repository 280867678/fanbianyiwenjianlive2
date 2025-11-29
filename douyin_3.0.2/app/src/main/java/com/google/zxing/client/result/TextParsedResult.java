package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.aa */
/* loaded from: classes.dex */
public final class TextParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23740a;

    /* renamed from: b */
    private final String f23741b;

    public TextParsedResult(String str, String str2) {
        super(ParsedResultType.TEXT);
        this.f23740a = str;
        this.f23741b = str2;
    }

    /* renamed from: a */
    public String m13302a() {
        return this.f23740a;
    }

    /* renamed from: b */
    public String m13301b() {
        return this.f23741b;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        return this.f23740a;
    }
}
