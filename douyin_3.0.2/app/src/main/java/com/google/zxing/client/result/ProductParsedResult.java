package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.r */
/* loaded from: classes.dex */
public final class ProductParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23837a;

    /* renamed from: b */
    private final String f23838b;

    ProductParsedResult(String str) {
        this(str, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductParsedResult(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f23837a = str;
        this.f23838b = str2;
    }

    /* renamed from: a */
    public String m13170a() {
        return this.f23837a;
    }

    /* renamed from: b */
    public String m13169b() {
        return this.f23838b;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        return this.f23837a;
    }
}
