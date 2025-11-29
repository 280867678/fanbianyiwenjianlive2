package com.flurry.sdk;

/* loaded from: classes.dex */
public final class iq extends jn {
    public iq(jp jpVar) {
        super(jpVar);
    }

    public static iq b() {
        long b2 = fe.b("frame.counter", 0L) + 1;
        fe.a("frame.counter", b2);
        return new iq(new ir(b2));
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.FRAME_COUNTER;
    }
}
