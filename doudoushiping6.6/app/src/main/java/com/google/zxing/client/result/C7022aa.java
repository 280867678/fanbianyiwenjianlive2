package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.aa */
/* loaded from: classes4.dex */
public final class C7022aa extends AbstractC7047q {

    /* renamed from: a */
    private final String f23092a;

    /* renamed from: b */
    private final String f23093b;

    public C7022aa(String str, String str2) {
        super(ParsedResultType.TEXT);
        this.f23092a = str;
        this.f23093b = str2;
    }

    /* renamed from: a */
    public String m46990a() {
        return this.f23092a;
    }

    /* renamed from: b */
    public String m46989b() {
        return this.f23093b;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        return this.f23092a;
    }
}
