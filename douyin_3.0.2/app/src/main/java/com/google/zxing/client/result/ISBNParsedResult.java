package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.o */
/* loaded from: classes.dex */
public final class ISBNParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f23835a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISBNParsedResult(String str) {
        super(ParsedResultType.ISBN);
        this.f23835a = str;
    }

    /* renamed from: a */
    public String m13175a() {
        return this.f23835a;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        return this.f23835a;
    }
}
