package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.o */
/* loaded from: classes2.dex */
public final class ISBNParsedResult extends ParsedResult {

    /* renamed from: a */
    private final String f25861a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISBNParsedResult(String str) {
        super(ParsedResultType.ISBN);
        this.f25861a = str;
    }

    /* renamed from: a */
    public String m15760a() {
        return this.f25861a;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        return this.f25861a;
    }
}
