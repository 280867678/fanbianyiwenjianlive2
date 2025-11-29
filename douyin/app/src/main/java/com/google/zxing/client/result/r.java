package com.google.zxing.client.result;

/* compiled from: ProductParsedResult.java */
/* loaded from: classes.dex */
public final class r extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7338b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7339c;

    r(String str) {
        this(str, str);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f7338b;
    }

    public String c() {
        return this.f7339c;
    }

    public String d() {
        return this.f7338b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f7338b = str;
        this.f7339c = str2;
    }
}
