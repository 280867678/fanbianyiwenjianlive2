package com.flurry.sdk;

/* renamed from: com.flurry.sdk.iq */
/* loaded from: classes.dex */
public final class C1369iq extends AbstractC1394jn {
    public C1369iq(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    /* renamed from: b */
    public static C1369iq m19341b() {
        long b = C1241fe.m19450b("frame.counter", 0L) + 1;
        C1241fe.m19453a("frame.counter", b);
        return new C1369iq(new C1370ir(b));
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.FRAME_COUNTER;
    }
}
