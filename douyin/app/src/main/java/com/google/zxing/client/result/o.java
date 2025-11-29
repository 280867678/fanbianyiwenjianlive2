package com.google.zxing.client.result;

/* compiled from: ISBNParsedResult.java */
/* loaded from: classes.dex */
public final class o extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7336b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(String str) {
        super(ParsedResultType.ISBN);
        this.f7336b = str;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f7336b;
    }

    public String c() {
        return this.f7336b;
    }
}
