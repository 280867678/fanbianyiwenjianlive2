package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class EmailAddressParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String[] f28090a;

    /* renamed from: b */
    public final String[] f28091b;

    /* renamed from: c */
    public final String[] f28092c;

    /* renamed from: d */
    public final String f28093d;

    /* renamed from: e */
    public final String f28094e;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(30);
        ParsedResult.m15139a(this.f28090a, sb);
        ParsedResult.m15139a(this.f28091b, sb);
        ParsedResult.m15139a(this.f28092c, sb);
        ParsedResult.m15140a(this.f28093d, sb);
        ParsedResult.m15140a(this.f28094e, sb);
        return sb.toString();
    }
}
