package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class AddressBookParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String[] f28065a;

    /* renamed from: b */
    public final String[] f28066b;

    /* renamed from: c */
    public final String f28067c;

    /* renamed from: d */
    public final String[] f28068d;

    /* renamed from: e */
    public final String[] f28069e;

    /* renamed from: f */
    public final String f28070f;

    /* renamed from: g */
    public final String f28071g;

    /* renamed from: h */
    public final String[] f28072h;

    /* renamed from: i */
    public final String f28073i;

    /* renamed from: j */
    public final String f28074j;

    /* renamed from: k */
    public final String f28075k;

    /* renamed from: l */
    public final String[] f28076l;

    /* renamed from: m */
    public final String[] f28077m;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(100);
        ParsedResult.m15139a(this.f28065a, sb);
        ParsedResult.m15139a(this.f28066b, sb);
        ParsedResult.m15140a(this.f28067c, sb);
        ParsedResult.m15140a(this.f28075k, sb);
        ParsedResult.m15140a(this.f28073i, sb);
        ParsedResult.m15139a(this.f28072h, sb);
        ParsedResult.m15139a(this.f28068d, sb);
        ParsedResult.m15139a(this.f28069e, sb);
        ParsedResult.m15140a(this.f28070f, sb);
        ParsedResult.m15139a(this.f28076l, sb);
        ParsedResult.m15140a(this.f28074j, sb);
        ParsedResult.m15139a(this.f28077m, sb);
        ParsedResult.m15140a(this.f28071g, sb);
        return sb.toString();
    }
}
