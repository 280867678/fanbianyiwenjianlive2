package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.m */
/* loaded from: classes4.dex */
public final class C7043m extends AbstractC7047q {

    /* renamed from: a */
    private final double f23183a;

    /* renamed from: b */
    private final double f23184b;

    /* renamed from: c */
    private final double f23185c;

    /* renamed from: d */
    private final String f23186d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7043m(double d, double d2, double d3, String str) {
        super(ParsedResultType.GEO);
        this.f23183a = d;
        this.f23184b = d2;
        this.f23185c = d3;
        this.f23186d = str;
    }

    /* renamed from: a */
    public String m46870a() {
        StringBuilder sb = new StringBuilder();
        sb.append("geo:");
        sb.append(this.f23183a);
        sb.append(',');
        sb.append(this.f23184b);
        if (this.f23185c > 0.0d) {
            sb.append(',');
            sb.append(this.f23185c);
        }
        if (this.f23186d != null) {
            sb.append('?');
            sb.append(this.f23186d);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public double m46869b() {
        return this.f23183a;
    }

    /* renamed from: c */
    public double m46868c() {
        return this.f23184b;
    }

    /* renamed from: d */
    public double m46867d() {
        return this.f23185c;
    }

    /* renamed from: e */
    public String m46866e() {
        return this.f23186d;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f23183a);
        sb.append(", ");
        sb.append(this.f23184b);
        if (this.f23185c > 0.0d) {
            sb.append(", ");
            sb.append(this.f23185c);
            sb.append('m');
        }
        if (this.f23186d != null) {
            sb.append(" (");
            sb.append(this.f23186d);
            sb.append(')');
        }
        return sb.toString();
    }
}
