package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class TelParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String f28138a;

    /* renamed from: b */
    public final String f28139b;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(20);
        ParsedResult.m15140a(this.f28138a, sb);
        ParsedResult.m15140a(this.f28139b, sb);
        return sb.toString();
    }
}
