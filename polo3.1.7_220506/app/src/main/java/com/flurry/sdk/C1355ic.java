package com.flurry.sdk;

/* renamed from: com.flurry.sdk.ic */
/* loaded from: classes.dex */
public final class C1355ic extends AbstractC1394jn {

    /* renamed from: a */
    public static int f3053a;

    public C1355ic(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.APP_ORIENTATION;
    }

    /* renamed from: a */
    public static void m19345a(int i) {
        if (i != 0 && f3053a != i) {
            f3053a = i;
            C1237fb.m19463a().m19462a(new C1355ic(new C1356id(i)));
        }
    }
}
