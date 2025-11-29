package com.google.zxing.client.result;

/* compiled from: GeoParsedResult.java */
/* loaded from: classes.dex */
public final class m extends q {

    /* renamed from: b  reason: collision with root package name */
    private final double f7333b;

    /* renamed from: c  reason: collision with root package name */
    private final double f7334c;

    /* renamed from: d  reason: collision with root package name */
    private final double f7335d;
    private final String e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(double d2, double d3, double d4, String str) {
        super(ParsedResultType.GEO);
        this.f7333b = d2;
        this.f7334c = d3;
        this.f7335d = d4;
        this.e = str;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(20);
        sb.append(this.f7333b);
        sb.append(", ");
        sb.append(this.f7334c);
        if (this.f7335d > 0.0d) {
            sb.append(", ");
            sb.append(this.f7335d);
            sb.append('m');
        }
        if (this.e != null) {
            sb.append(" (");
            sb.append(this.e);
            sb.append(')');
        }
        return sb.toString();
    }

    public double c() {
        return this.f7335d;
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("geo:");
        sb.append(this.f7333b);
        sb.append(',');
        sb.append(this.f7334c);
        if (this.f7335d > 0.0d) {
            sb.append(',');
            sb.append(this.f7335d);
        }
        if (this.e != null) {
            sb.append('?');
            sb.append(this.e);
        }
        return sb.toString();
    }

    public double e() {
        return this.f7333b;
    }

    public double f() {
        return this.f7334c;
    }

    public String g() {
        return this.e;
    }
}
