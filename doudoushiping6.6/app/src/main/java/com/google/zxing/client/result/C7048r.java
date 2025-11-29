package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.r */
/* loaded from: classes4.dex */
public final class C7048r extends AbstractC7047q {

    /* renamed from: a */
    private final String f23190a;

    /* renamed from: b */
    private final String f23191b;

    C7048r(String str) {
        this(str, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7048r(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f23190a = str;
        this.f23191b = str2;
    }

    /* renamed from: a */
    public String m46859a() {
        return this.f23190a;
    }

    /* renamed from: b */
    public String m46858b() {
        return this.f23191b;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        return this.f23190a;
    }
}
