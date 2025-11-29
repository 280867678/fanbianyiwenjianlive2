package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.y */
/* loaded from: classes2.dex */
public final class TelParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25874a;

    /* renamed from: b */
    private final String f25875b;

    /* renamed from: c */
    private final String f25876c;

    public TelParsedResult(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f25874a = str;
        this.f25875b = str2;
        this.f25876c = str3;
    }

    /* renamed from: a */
    public String m15728a() {
        return this.f25874a;
    }

    /* renamed from: b */
    public String m15727b() {
        return this.f25875b;
    }

    /* renamed from: c */
    public String m15726c() {
        return this.f25876c;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(20);
        m15758a(this.f25874a, sb);
        m15758a(this.f25876c, sb);
        return sb.toString();
    }
}
