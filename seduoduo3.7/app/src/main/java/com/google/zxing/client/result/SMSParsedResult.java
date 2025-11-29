package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class SMSParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String[] f28135a;

    /* renamed from: b */
    public final String f28136b;

    /* renamed from: c */
    public final String f28137c;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(100);
        ParsedResult.m15139a(this.f28135a, sb);
        ParsedResult.m15140a(this.f28136b, sb);
        ParsedResult.m15140a(this.f28137c, sb);
        return sb.toString();
    }
}
