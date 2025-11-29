package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.m */
/* loaded from: classes2.dex */
public final class GeoParsedResult extends ParsedResult {

    /* renamed from: a */
    private final double f25856a;

    /* renamed from: b */
    private final double f25857b;

    /* renamed from: c */
    private final double f25858c;

    /* renamed from: d */
    private final String f25859d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GeoParsedResult(double d, double d2, double d3, String str) {
        super(ParsedResultType.GEO);
        this.f25856a = d;
        this.f25857b = d2;
        this.f25858c = d3;
        this.f25859d = str;
    }

    /* renamed from: a */
    public String m15766a() {
        StringBuilder sb = new StringBuilder();
        sb.append("geo:");
        sb.append(this.f25856a);
        sb.append(',');
        sb.append(this.f25857b);
        if (this.f25858c > 0.0d) {
            sb.append(',');
            sb.append(this.f25858c);
        }
        if (this.f25859d != null) {
            sb.append('?');
            sb.append(this.f25859d);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public double m15765b() {
        return this.f25856a;
    }

    /* renamed from: c */
    public double m15764c() {
        return this.f25857b;
    }

    /* renamed from: d */
    public double m15763d() {
        return this.f25858c;
    }

    /* renamed from: e */
    public String m15762e() {
        return this.f25859d;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f25856a);
        sb.append(", ");
        sb.append(this.f25857b);
        if (this.f25858c > 0.0d) {
            sb.append(", ");
            sb.append(this.f25858c);
            sb.append('m');
        }
        if (this.f25859d != null) {
            sb.append(" (");
            sb.append(this.f25859d);
            sb.append(')');
        }
        return sb.toString();
    }
}
