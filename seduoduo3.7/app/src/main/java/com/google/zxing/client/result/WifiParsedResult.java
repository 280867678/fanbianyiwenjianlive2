package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class WifiParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String f28165a;

    /* renamed from: b */
    public final String f28166b;

    /* renamed from: c */
    public final String f28167c;

    /* renamed from: d */
    public final boolean f28168d;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(80);
        ParsedResult.m15140a(this.f28165a, sb);
        ParsedResult.m15140a(this.f28166b, sb);
        ParsedResult.m15140a(this.f28167c, sb);
        ParsedResult.m15140a(Boolean.toString(this.f28168d), sb);
        return sb.toString();
    }
}
