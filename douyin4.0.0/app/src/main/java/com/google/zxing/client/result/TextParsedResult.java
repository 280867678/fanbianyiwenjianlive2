package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.aa */
/* loaded from: classes2.dex */
public final class TextParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25766a;

    /* renamed from: b */
    private final String f25767b;

    public TextParsedResult(String str, String str2) {
        super(ParsedResultType.TEXT);
        this.f25766a = str;
        this.f25767b = str2;
    }

    /* renamed from: a */
    public String m15887a() {
        return this.f25766a;
    }

    /* renamed from: b */
    public String m15886b() {
        return this.f25767b;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        return this.f25766a;
    }
}
