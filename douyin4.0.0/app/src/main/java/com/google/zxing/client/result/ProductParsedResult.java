package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.r */
/* loaded from: classes2.dex */
public final class ProductParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25863a;

    /* renamed from: b */
    private final String f25864b;

    ProductParsedResult(String str) {
        this(str, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductParsedResult(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f25863a = str;
        this.f25864b = str2;
    }

    /* renamed from: a */
    public String m15755a() {
        return this.f25863a;
    }

    /* renamed from: b */
    public String m15754b() {
        return this.f25864b;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        return this.f25863a;
    }
}
