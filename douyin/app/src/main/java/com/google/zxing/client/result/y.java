package com.google.zxing.client.result;

/* compiled from: TelParsedResult.java */
/* loaded from: classes.dex */
public final class y extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7347b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7348c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7349d;

    public y(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f7347b = str;
        this.f7348c = str2;
        this.f7349d = str3;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(20);
        q.a(this.f7347b, sb);
        q.a(this.f7349d, sb);
        return sb.toString();
    }

    public String c() {
        return this.f7347b;
    }

    public String d() {
        return this.f7348c;
    }

    public String e() {
        return this.f7349d;
    }
}
