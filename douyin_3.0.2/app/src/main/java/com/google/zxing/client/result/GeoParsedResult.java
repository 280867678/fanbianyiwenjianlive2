package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.m */
/* loaded from: classes.dex */
public final class GeoParsedResult extends ParsedResult {

    /* renamed from: a */
    private final double f23830a;

    /* renamed from: b */
    private final double f23831b;

    /* renamed from: c */
    private final double f23832c;

    /* renamed from: d */
    private final String f23833d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GeoParsedResult(double d, double d2, double d3, String str) {
        super(ParsedResultType.GEO);
        this.f23830a = d;
        this.f23831b = d2;
        this.f23832c = d3;
        this.f23833d = str;
    }

    /* renamed from: a */
    public String m13181a() {
        StringBuilder sb = new StringBuilder();
        sb.append("geo:");
        sb.append(this.f23830a);
        sb.append(',');
        sb.append(this.f23831b);
        if (this.f23832c > 0.0d) {
            sb.append(',');
            sb.append(this.f23832c);
        }
        if (this.f23833d != null) {
            sb.append('?');
            sb.append(this.f23833d);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public double m13180b() {
        return this.f23830a;
    }

    /* renamed from: c */
    public double m13179c() {
        return this.f23831b;
    }

    /* renamed from: d */
    public double m13178d() {
        return this.f23832c;
    }

    /* renamed from: e */
    public String m13177e() {
        return this.f23833d;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f23830a);
        sb.append(", ");
        sb.append(this.f23831b);
        if (this.f23832c > 0.0d) {
            sb.append(", ");
            sb.append(this.f23832c);
            sb.append('m');
        }
        if (this.f23833d != null) {
            sb.append(" (");
            sb.append(this.f23833d);
            sb.append(')');
        }
        return sb.toString();
    }
}
