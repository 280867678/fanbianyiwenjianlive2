package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class VINParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String f28156a;

    /* renamed from: b */
    public final String f28157b;

    /* renamed from: c */
    public final String f28158c;

    /* renamed from: d */
    public final String f28159d;

    /* renamed from: e */
    public final int f28160e;

    /* renamed from: f */
    public final char f28161f;

    /* renamed from: g */
    public final String f28162g;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f28156a);
        sb.append(' ');
        sb.append(this.f28157b);
        sb.append(' ');
        sb.append(this.f28158c);
        sb.append('\n');
        String str = this.f28159d;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.f28160e);
        sb.append(' ');
        sb.append(this.f28161f);
        sb.append(' ');
        sb.append(this.f28162g);
        sb.append('\n');
        return sb.toString();
    }
}
