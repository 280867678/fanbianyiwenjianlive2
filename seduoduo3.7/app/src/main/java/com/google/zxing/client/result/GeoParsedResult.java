package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public final class GeoParsedResult extends ParsedResult {

    /* renamed from: a */
    public final double f28111a;

    /* renamed from: b */
    public final double f28112b;

    /* renamed from: c */
    public final double f28113c;

    /* renamed from: d */
    public final String f28114d;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f28111a);
        sb.append(", ");
        sb.append(this.f28112b);
        if (this.f28113c > 0.0d) {
            sb.append(", ");
            sb.append(this.f28113c);
            sb.append('m');
        }
        if (this.f28114d != null) {
            sb.append(" (");
            sb.append(this.f28114d);
            sb.append(')');
        }
        return sb.toString();
    }
}
