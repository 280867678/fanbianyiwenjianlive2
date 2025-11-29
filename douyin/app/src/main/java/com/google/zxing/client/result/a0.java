package com.google.zxing.client.result;

/* compiled from: TextParsedResult.java */
/* loaded from: classes.dex */
public final class a0 extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7310b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7311c;

    public a0(String str, String str2) {
        super(ParsedResultType.TEXT);
        this.f7310b = str;
        this.f7311c = str2;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f7310b;
    }

    public String c() {
        return this.f7311c;
    }

    public String d() {
        return this.f7310b;
    }
}
